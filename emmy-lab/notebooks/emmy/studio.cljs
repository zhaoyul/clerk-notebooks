(ns emmy.studio
  "单一动画循环驱动全部实验, 切换时释放旧轨迹和网格."
  (:require [emmy.catalog :as cat]
            [emmy.charts :as charts]
            [emmy.dynamics :as d]
            [emmy.formulas :as formula]
            [emmy.geometry :as g]
            [emmy.mesh :as mesh]
            [emmy.paint :as paint]
            [emmy.phase :as phase]
            [emmy.space :as space]
            [emmy.showcase :as show]
            [emmy.ui :as ui :refer [el on!]]))

(defonce current (atom nil))
(defonce gpu (delay (mesh/gpu)))
(defonce gesture (volatile! nil))
(defonce previous (volatile! 0))
(defonce dirty (volatile! true))
(defonce reduce-motion (and (.-matchMedia js/window)
                            (.-matches (.matchMedia js/window "(prefers-reduced-motion: reduce)"))))

(defn- rule-rows [{:keys [depth rule seeds]}]
  (let [cells (into [] (repeat (inc (* 2 depth)) 0))]
    (formula/rows rule (reduce #(assoc %1 %2 1) cells (or seeds [depth])) depth)))

(defn setup [{:keys [id] :as scene} params]
  (let [p (cond-> params
            (and (= id :taylor) (= 2 (:choice params))) (update :x g/clamp -0.91 1.8)
            (= id :playground) (assoc :potential (formula/potential (:expression params))))]
    (assoc scene :params (dissoc p :preview) :sim (d/seed id p) :time 0 :carry 0
           :shape (if (and (#{:ellipsoid :coupled :torus} id)
                           (= (select-keys p [:a :b :c :R :r])
                              (select-keys (:params scene) [:a :b :c :R :r])))
                    (:shape scene)
                    (space/prepare id p))
           :rows (when (= id :rule) (rule-rows p)))))

(defn initial [id]
  (let [item (cat/find-item id)]
    (setup {:id id :item item :playing (not reduce-motion)
            :yaw (if (= id :klein) 0.08 0.51)
            :tilt (if (= id :klein) 0.08 0.44)
            :zoom 1 :spin (boolean (and (not reduce-motion) (#{:knot :bagel :klein :conoid} id)))}
           (cond-> (cat/defaults item)
             (= id :playground) (assoc :expression (second (first formula/presets)))))))

(defn evolve [{:keys [sim time carry spin] :as scene} seconds]
  (let [steps (+ carry (/ seconds d/dt)) ticks (int steps)
        next-sim (when sim (d/advance sim ticks))]
    (when (and (= :playground (:id scene))
               (> (g/abs (first (:state next-sim))) 12))
      (throw (js/Error. "质点已离开实验范围 (|x| > 12). 请换一个有界势阱或减小初速度.")))
    (cond-> (assoc scene :sim next-sim :time (+ time seconds) :carry (- steps ticks))
      spin (update :yaw + (* 0.18 seconds)))))

(defn render! [scene canvas w h dpr engine]
  (let [{:keys [id params]} scene
        ctx (paint/configure! canvas w h dpr)]
    (paint/backdrop! ctx w h)
    (cond
      (cat/space? id params) (space/draw! ctx engine scene w h dpr)
      (= id :double) (phase/doubles! ctx scene w h)
      (= id :pendulum) (phase/pendulum! ctx scene w h)
      (#{:well :playground} id) (phase/well! ctx scene w h)
      (= id :rule) (charts/rule! ctx scene w h)
      :else (charts/function! ctx scene w h))))

(defn- redraw! [] (vreset! dirty true))
(defn- playback! [enabled]
  (swap! current assoc :playing enabled)
  (vreset! previous 0)
  (ui/playback! @current)
  (redraw!))

(defn- warn! [e]
  (show/stop!)
  (playback! false)
  (ui/show! "warning" true)
  (ui/text! "warning" (.-message e)))

(declare cycle! change!)

(defonce observer (delay (js/ResizeObserver. redraw!)))
(defonce pending (volatile! nil))

(defn- animate! [timestamp]
  (when (and (not (.-hidden js/document)) (or @dirty (:playing @current))
             (not (.-open (el "catalog"))) (not (.-open (el "code-panel"))))
    (let [canvas (el "screen") w (.-clientWidth canvas) h (.-clientHeight canvas)
          seconds (if (zero? @previous) 0 (min 0.065 (/ (- timestamp @previous) 1000)))]
      (vreset! previous timestamp)
      (vreset! dirty false)
      (try
        (when (and (:playing @current) (pos? seconds))
          (swap! current evolve (* seconds (js/Number (.-value (el "rate")))))
          (when (show/touring?)
            (show/tick! seconds @current cycle! change!)
            (let [params (:params @current)
                  scene (swap! current show/choreograph seconds)]
              (when-not (identical? params (:params scene))
                (ui/sync! scene)))))
        (when (and (pos? w) (pos? h))
          (render! @current canvas w h (min 2 (or (.-devicePixelRatio js/window) 1)) @gpu)
          (ui/readings! @current))
        (catch :default err
          (warn! err)
          (vreset! dirty false)
          (js/console.error err)))))
  (if (and ui/host (not (.-isConnected ui/host)))
    (do (js/clearTimeout @pending)
        (when (realized? observer) (.disconnect @observer)))
    (.requestAnimationFrame js/window animate!)))

(defn- change! [updates]
  (try
    (let [params (cond-> (merge (:params @current) updates)
                   (contains? updates :depth) (dissoc :seeds))]
      (swap! current setup params)
      (ui/show! "warning" false)
      (ui/sync! @current)
      (redraw!))
    (catch :default e (warn! e))))

(defn- open! [id]
  (when (.-open (el "catalog")) (.close (el "catalog")))
  (vreset! gesture nil)
  (reset! current (initial id))
  (ui/header! @current)
  (ui/controls! @current change!)
  (ui/sync! @current)
  (ui/show! "warning" false)
  (playback! (or (show/touring?) (:playing @current)))
  (when (and (not reduce-motion) (.-animate (el "stage")))
    (.animate (el "stage") #js [#js {:opacity 0.4} #js {:opacity 1}] #js {:duration 360}))
  (when (and (not ui/host) (= js/window (.-top js/window)))
    (let [fragment (str "#" (name id))]
      (when-not (= fragment (.-hash js/location))
        (try (.replaceState js/history nil "" fragment)
             (catch :default _ (.replace js/location fragment)))))))

(defn- cycle! [step]
  (let [i (first (keep-indexed #(when (= (:id %2) (:id @current)) %1) cat/exhibits))]
    (open! (:id (cat/exhibits (mod (+ i step) (count cat/exhibits)))))))

(defn- run-code! []
  (try
    (let [params (assoc (:params @current) :expression (.-value (el "expression")))
          scene (setup @current params)]
      (reset! current scene)
      (ui/show! "warning" false)
      (ui/sync! scene)
      (ui/text! "feedback" "已计算势能与梯度.")
      (ui/attr! (el "feedback") "data-error" false)
      (playback! true))
    (catch :default e
      (ui/text! "feedback" (str (.-message e) " 保留上一次结果."))
      (ui/attr! (el "feedback") "data-error" true))))

(defn- position [e]
  (let [box (.getBoundingClientRect (el "screen"))]
    [(- (.-clientX e) (.-left box)) (- (.-clientY e) (.-top box)) (.-width box) (.-height box)]))

(defn- edit-rule! [{:keys [depth rule seeds]} px py w h]
  (let [{:keys [cols size x y bottom stride]} (charts/rule-shape w h depth)
        i (js/Math.floor (/ (- px x) size))
        bit (- 7 (js/Math.floor (/ (- px 13) stride)))
        seeds (or seeds #{depth})]
    (cond
      (and (<= 0 i (dec cols)) (<= (- y 9) py (+ y size 10)))
      (change! {:seeds ((if (contains? seeds i) disj conj) seeds i)})
      (and (<= 0 bit 7) (>= py (- bottom 5))) (change! {:rule (bit-flip rule bit)}))))

(defn- sample! [id params px w h]
  (when (#{:dual :compiler :views :algebra :taylor} id)
    (let [key (if (= id :algebra) :phase :x)
          [_ _ lo hi] (first (filter #(= (first %) key) (:controls (cat/find-item id))))
          x ((:read-x (charts/function-plot id params w h)) px)]
      (change! {key (g/clamp (/ (js/Math.round (* 100 x)) 100) lo hi)}))))

(defn- pointer! [e]
  (let [[x y w h] (position e)
        {:keys [id params yaw tilt]} @current]
    (when (= "pointerdown" (.-type e))
      (.setPointerCapture (el "screen") (.-pointerId e))
      (vreset! gesture [x y yaw tilt])
      (when (= id :rule) (edit-rule! params x y w h)))
    (when-let [[sx sy old-yaw old-tilt] @gesture]
      (if (cat/space? id params)
        (when (= "pointermove" (.-type e))
          (swap! current assoc :yaw (+ old-yaw (* 0.009 (- x sx)))
                 :tilt (g/clamp (+ old-tilt (* 0.008 (- y sy))) -1.56 1.56) :spin false)
          (ui/playback! @current)
          (redraw!))
        (sample! id params x w h)))))

(defn- zoom! [factor] (swap! current update :zoom #(g/clamp (* % factor) 0.45 3.5)) (redraw!))

(defn- save! []
  (let [a (.createElement js/document "a")]
    (set! (.-download a) (str "emmy-" (name (:id @current)) ".png"))
    (set! (.-href a) (.toDataURL (el "screen") "image/png"))
    (.click a)))

(defn- keys! [e]
  (when-not (or (.-altKey e) (.-metaKey e) (.-ctrlKey e) (.-open (el "catalog")) (.-open (el "code-panel"))
                (#{"INPUT" "SELECT" "TEXTAREA"} (.-tagName (.-target e))))
    (case (.-key e)
      "ArrowLeft" (cycle! -1)
      "ArrowRight" (cycle! 1)
      " " (when-not (= "BUTTON" (.-tagName (.-target e)))
            (.preventDefault e) (playback! (not (:playing @current))))
      nil)))

(defn- bind! []
  (ui/directory! open!)
  (show/bind! current playback!)
  (doseq [[id handler]
          {"menu" #(.showModal (el "catalog")) "close" #(.close (el "catalog"))
           "prev" #(cycle! -1) "next" #(cycle! 1)
           "play" #(playback! (not (:playing @current)))
           "step" #(do (playback! false)
                       (try (swap! current evolve (/ 1 30)) (catch :default e (warn! e))))
           "reset" #(change! {}) "defaults" #(open! (:id @current))
           "zoom-in" #(zoom! 1.2) "zoom-out" #(zoom! (/ 1 1.2))
           "rotate" #(do (swap! current update :spin not)
                         (playback! (or (:spin @current) (:playing @current))))
           "run" run-code! "save" save!
           "full" #(if (.-fullscreenElement js/document)
                     (.exitFullscreen js/document)
                     (.requestFullscreen (or ui/host (.-documentElement js/document))))}]
    (on! (el id) "click" handler))
  (ui/show! "full" (.-fullscreenEnabled js/document))
  (on! (if ui/host ui/root js/window) "keydown" keys!)
  (on! (el "expression") "keydown"
       (fn [e]
         (when (and (= "Enter" (.-key e)) (or (.-metaKey e) (.-ctrlKey e)))
           (.preventDefault e)
           (run-code!))))
  (when (and (not ui/host) (= js/window (.-top js/window)))
    (on! js/window "hashchange"
         (fn []
           (let [id (keyword (subs (.-hash js/location) 1))]
             (when (and (cat/find-item id) (not= id (:id @current)))
               (show/stop!)
               (open! id))))))
  (when-not ui/host
    (on! js/window "resize" redraw!)
    (on! js/document "visibilitychange" #(do (vreset! previous 0) (redraw!))))
  (when (exists? js/ResizeObserver)
    (.observe @observer (el "stage")))
  (let [canvas (el "screen")]
    (on! canvas "pointerdown" pointer!)
    (on! canvas "pointermove" pointer!)
    (doseq [event ["pointerup" "pointercancel" "lostpointercapture"]]
      (on! canvas event #(vreset! gesture nil)))
    (.addEventListener canvas "wheel"
                       (fn [e]
                         (when (and (cat/space? (:id @current) (:params @current))
                                    (not (.-ctrlKey e)))
                           (.preventDefault e)
                           (zoom! (js/Math.exp (* -0.001 (.-deltaY e))))))
                       #js {:passive false})))

(defn- snapshot [{:keys [id params]}]
  (assoc (dissoc params :potential) :id id))

(defn- publish! [_ _ old scene]
  (when (or (not= (:id old) (:id scene))
            (not (identical? (:params old) (:params scene))))
    (js/clearTimeout @pending)
    (vreset! pending
             (js/setTimeout
              (fn []
                (when (.-isConnected ui/host)
                  ((aget ui/host "emmyCommit") (clj->js (snapshot @current)))))
              120))))

(defn- apply-scene! [value]
  (let [data (js->clj value :keywordize-keys true)
        id (keyword (:id data))
        params (cond-> (dissoc data :id)
                 (:seeds data) (update :seeds set))]
    (when (cat/find-item id)
      (remove-watch current :clerk)
      (try
        (when (not= id (:id @current)) (open! id))
        (let [target (merge (cat/defaults (cat/find-item id))
                            (when (= id :playground) {:expression (second (first formula/presets))})
                            params)]
          (when (not= target (dissoc (:params @current) :potential))
            (js/clearTimeout @pending)
            (show/stop!)
            (swap! current setup target)
            (when (= id :playground) (set! (.-value (el "expression")) (:expression target)))
            (ui/sync! @current)
            (ui/show! "warning" false)
            (redraw!)))
        (catch :default e (warn! e))
        (finally (add-watch current :clerk publish!))))))

(defn start! []
  (bind!)
  (if ui/host
    (aset ui/host "emmyApply" apply-scene!)
    (let [id (keyword (subs (.-hash js/location) 1))
          default-id (keyword (.getAttribute (.-body js/document) "data-experiment"))]
      (open! (cond (cat/find-item id) id (cat/find-item default-id) default-id :else :coupled))))
  (.requestAnimationFrame js/window animate!))

(when (exists? js/document) (start!))
