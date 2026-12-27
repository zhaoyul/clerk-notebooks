(ns emmy.mesh
  "一个 WebGL2 上下文复用相机和缓冲区. 无 GPU 时按深度排序绘制相同网格."
  (:require [emmy.geometry :as g]
            [emmy.paint :as paint]))

(def vertex "#version 300 es
layout(location=0) in vec3 position;
layout(location=1) in vec3 normal;
layout(location=2) in vec2 uv;
uniform vec4 angles;
uniform vec2 scale;
out vec3 n;
out vec2 cell;
out float height;
vec3 camera(vec3 p) {
  float x = dot(p.xy,vec2(angles.x,-angles.y));
  float y = dot(p.xy,angles.yx);
  return vec3(x, y*angles.w+p.z*angles.z, p.z*angles.w-y*angles.z);
}
void main(){
  vec3 p=camera(position);
  gl_Position=vec4(p.xy*scale, -p.z*0.125, 1.);
  n=camera(normal);
  height=position.z;
  cell=uv;
}")

(def fragment "#version 300 es
precision highp float;
in vec3 n;
in vec2 cell;
in float height;
uniform float shell;
uniform float opacity;
uniform float tube;
out vec4 outputColor;
void main(){
  vec3 N=normalize(n+vec3(0.,0.,1.e-7));
  if(N.z<0.) N=-N;
  vec3 L=normalize(vec3(-0.51,0.86,0.56));
  float diffuse=0.3+0.7*max(0.,dot(N,L));
  float spec=pow(max(0.,dot(normalize(L+vec3(0.,0.,1.)),N)),40.);
  float fresnel=pow(1.-N.z,2.6);
  vec2 r=abs(fract(cell-0.5)-0.5)/max(fwidth(cell),vec2(0.0001));
  float wire=1.-smoothstep(0.1,1.05,min(r.x,r.y));
  vec3 cold=vec3(.24,.38,.96);
  vec3 warm=vec3(.16,.97,.80);
  vec3 base=mix(cold,warm,smoothstep(-1.5,1.35,height));
  vec3 c=base*diffuse+vec3(.49,.84,.98)*fresnel*.67+vec3(.85)*spec*.69;
  float a=opacity;
  if(shell>0.5){
    c=base*.60+vec3(.18,.52,.57)*(wire+.52*fresnel)+vec3(.40)*spec;
    a=0.06+0.16*fresnel+wire*.35+spec*.08;
  }else{
    c=mix(c,vec3(.82,.99,1.),wire*mix(.21,.06,tube));
  }
  outputColor=vec4(c,a);
}")

(defn- program! [gl]
  (let [program (.createProgram gl)]
    (doseq [[kind src] [[(.-VERTEX_SHADER gl) vertex] [(.-FRAGMENT_SHADER gl) fragment]]]
      (let [shader (.createShader gl kind)]
        (.shaderSource gl shader src)
        (.compileShader gl shader)
        (when-not (.getShaderParameter gl shader (.-COMPILE_STATUS gl))
          (throw (js/Error. (.getShaderInfoLog gl shader))))
        (.attachShader gl program shader)
        (.deleteShader gl shader)))
    (.linkProgram gl program)
    (when-not (.getProgramParameter gl program (.-LINK_STATUS gl))
      (throw (js/Error. (.getProgramInfoLog gl program))))
    (.useProgram gl program)
    program))

(defn gpu []
  (try
    (let [canvas (.createElement js/document "canvas")]
      (when-let [gl (.getContext canvas "webgl2" #js {:alpha true :antialias true})]
        (let [program (program! gl)]
          (.bindBuffer gl (.-ARRAY_BUFFER gl) (.createBuffer gl))
          (.bindBuffer gl (.-ELEMENT_ARRAY_BUFFER gl) (.createBuffer gl))
          (doseq [[i size offset] [[0 3 0] [1 3 12] [2 2 24]]]
            (.enableVertexAttribArray gl i)
            (.vertexAttribPointer gl i size (.-FLOAT gl) false 32 offset))
          (.enable gl (.-BLEND gl))
          (.blendFuncSeparate gl (.-SRC_ALPHA gl) (.-ONE_MINUS_SRC_ALPHA gl)
                              (.-ONE gl) (.-ONE_MINUS_SRC_ALPHA gl))
          {:gl gl :canvas canvas :loc #(.getUniformLocation gl program %)
           :last-mesh (volatile! nil)})))
    (catch :default e (js/console.warn "WebGL2 不可用, 切换至画布" e) nil)))

(defn sample [[surface nu nv radius] id]
  (let [cols (inc nv)
        idx (fn [u v] (+ (* cols u) v))
        samples (vec (for [i (range (inc nu)) j (range cols)]
                       (surface (/ i nu) (/ j nv))))
        normal (fn [i j]
                 (let [du (g/sub (samples (idx (min nu (inc i)) j))
                                 (samples (idx (max 0 (dec i)) j)))
                       dv (g/sub (samples (idx i (min nv (inc j))))
                                 (samples (idx i (max 0 (dec j)))))]
                   (g/unit (g/cross du dv))))
        data (js/Float32Array. (* 8 (count samples)))
        indices (js/Uint16Array. (* 6 nu nv))]
    (doseq [i (range (inc nu)) j (range cols)
            :let [a (idx i j) b (+ a cols)]]
      (.set data (to-array (concat (samples a) (normal i j) [i j])) (* a 8))
      (when (and (< i nu) (< j nv))
        (.set indices #js [a b (inc b) a (inc b) (inc a)] (* 6 (+ (* i nv) j)))))
    {:id id :shell? (boolean (#{:coupled :ellipsoid :torus} id))
     :samples samples :nu nu :nv nv :radius radius :data data :indices indices}))

(defn- webgl! [ctx {:keys [gl canvas loc last-mesh]} {:keys [id shell? data indices] :as mesh}
               {:keys [w h yaw tilt size dpr opacity]}]
  (let [pw (js/Math.round (* dpr w)) ph (js/Math.round (* dpr h))]
    (when (or (not= pw (.-width canvas)) (not= ph (.-height canvas)))
      (set! (.-width canvas) pw)
      (set! (.-height canvas) ph))
    (.viewport gl 0 0 pw ph)
    (when-not (identical? mesh @last-mesh)
      (.bufferData gl (.-ARRAY_BUFFER gl) data (.-STATIC_DRAW gl))
      (.bufferData gl (.-ELEMENT_ARRAY_BUFFER gl) indices (.-STATIC_DRAW gl))
      (vreset! last-mesh mesh))
    (.clear gl (bit-or (.-COLOR_BUFFER_BIT gl) (.-DEPTH_BUFFER_BIT gl)))
    (if shell? (.disable gl (.-DEPTH_TEST gl)) (.enable gl (.-DEPTH_TEST gl)))
    (.uniform4f gl (loc "angles") (g/cos yaw) (g/sin yaw) (g/cos tilt) (g/sin tilt))
    (.uniform2f gl (loc "scale") (/ (* 2 size) w) (/ (* 2 size) h))
    (.uniform1f gl (loc "shell") (if shell? 1 0))
    (.uniform1f gl (loc "tube") (if (= id :knot) 1 0))
    (.uniform1f gl (loc "opacity") opacity)
    (.drawElements gl (.-TRIANGLES gl) (.-length indices) (.-UNSIGNED_SHORT gl) 0)
    (.drawImage ctx canvas 0 0 w h)))

(defn- shade [points z size]
  (let [[a b _ d] points
        xyz (fn [[x y depth]] [x y (* size depth)])
        normal (g/unit (g/cross (g/sub (xyz b) (xyz a)) (g/sub (xyz d) (xyz a))))
        light (+ 0.35 (* 0.64 (g/abs (g/dot normal [-0.42 -0.72 0.54]))))
        t (g/clamp (+ 0.5 (* 0.3 z)) 0 1)]
    (str "rgb(" (int (* 75 light)) "," (int (* (+ 99 (* t 146)) light)) ","
         (int (* (- 255 (* t 45)) light)) ")")))

(defn- canvas! [ctx {:keys [samples nu nv shell?]} {:keys [project opacity size]}]
  (let [ps (mapv project samples)
        stride (inc nv)
        quads (for [i (range nu) j (range nv)
                    :let [a (+ (* stride i) j) b (+ a stride)
                          pts [(ps a) (ps b) (ps (inc b)) (ps (inc a))]]]
                [(+ (nth (ps a) 2) (nth (ps (inc b)) 2)) pts (nth (samples a) 2)])]
    (set! (.-globalAlpha ctx) opacity)
    (doseq [[depth pts z] (sort-by first quads)]
      (if shell?
        (paint/path! ctx pts (if (pos? depth) "#64d7e357" "#688bba23") 0.58
                     (if (pos? depth) "#39c8cb12" "#426ac00c"))
        (let [color (shade pts z size)]
          (paint/path! ctx pts color 0.8 color)
          (paint/path! ctx (take 3 pts) "#b6fff831" 0.55))))
    (set! (.-globalAlpha ctx) 1)))

(defn draw! [ctx gpu mesh camera]
  (if (and gpu (not (.isContextLost (:gl gpu))))
    (webgl! ctx gpu mesh camera)
    (canvas! ctx mesh camera)))
