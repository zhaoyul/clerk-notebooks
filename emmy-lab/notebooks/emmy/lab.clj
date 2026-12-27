(ns emmy.lab
  "构建独立 HTML, 或将同一份实验室嵌入 Clerk."
  (:require [clojure.data.json :as json]
            [clojure.java.io :as io]
            [clojure.pprint :as pp]
            [clojure.string :as str]
            [emmy.models :as m]
            [hiccup2.core :as h]
            [nextjournal.clerk :as clerk]))

(def ^:private icons
  {:menu "M3 5h18M3 12h18M3 19h18"
   :next "M9 5l7 7-7 7" :prev "M15 5l-7 7 7 7"
   :pause "M8 5v14M16 5v14" :play "M7 4l12 8-12 8z"
   :step "M5 5l10 7-10 7zM19 5v14"
   :reset "M3 11a9 9 0 1 1 3 8M3 4v7h7"
   :full "M3 9V3h6M15 3h6v6M21 15v6h-6M9 21H3v-6"
   :close "M5 5l14 14M19 5L5 19"
   :save "M12 3v12M7 10l5 5 5-5M4 16v5h16v-5"
   :minus "M5 12h14" :plus "M5 12h14M12 5v14"})

(defn- icon [k]
  [:svg {:viewBox "0 0 24 24" :width 18 :height 18 :fill "none" :stroke "currentColor"
         :stroke-width 1.75 :stroke-linecap "round" :stroke-linejoin "round" :aria-hidden "true"}
   [:path {:d (icons k)}]])

(defn- button [id label k]
  [:button.icon {:id id :title label :aria-label label :type "button"} (icon k)])

(defn- mark []
  [:svg.mark {:viewBox "0 0 44 44" :width 42 :height 42 :aria-hidden "true"}
   (for [i (range 0 180 18)]
     [:ellipse {:cx 22 :cy 22 :rx 19 :ry 8 :fill "none" :stroke "currentColor"
                :stroke-width 1.1 :transform (str "rotate(" i " 22 22)")}])])

(defn- header []
  [:header
   [:div.brand (mark) [:strong "Emmy"] [:span "数学实验室"]]
   [:nav
    [:button#tour {:aria-pressed "false" :aria-label "自动巡演" :title "自动巡演"} (icon :play) [:span#tour-title "自动巡演"]]
    [:button#menu (icon :menu) "全部实验"]
    [:div.pager (button "prev" "上一项 (←)" :prev) [:span#counter]
     (button "next" "下一项 (→)" :next)]
    (button "full" "全屏" :full)]])

(defn- screen []
  [:section.instrument
   [:div#stage
    [:canvas#screen {:tabindex 0 :aria-label "交互画布"}]
    [:div#tools
     (button "zoom-out" "缩小" :minus)
     (button "zoom-in" "放大" :plus)
     [:button#rotate {:type "button" :aria-pressed "false"} "自转"]]
    [:div#warning {:hidden true :role "alert"}]
    [:div#progress {:hidden true}]]
   [:div.transport
    [:button#play {:aria-label "暂停"} (icon :pause) (icon :play)]
    (button "step" "单步前进" :step)
    (button "reset" "回到起点" :reset)
    [:time#time "0.00 s"]
    [:select#rate {:aria-label "播放速度"}
     (for [rate [0.25 0.5 1 1.5 2]] [:option (cond-> {:value rate} (= rate 1) (assoc :selected true)) (str rate "×")])]
    [:span#hint]
    (button "save" "保存画布 PNG" :save)]
   [:div#metrics (for [i (range 3)] [:div [:small {:id (str "key" i)}] [:output {:id (str "val" i)}]])]])

(defn- inspector []
  [:aside
   [:div.caption [:h2 "实验参数"] [:button#defaults "恢复默认"]]
   [:div#controls]
   [:section#editor {:hidden true}
    [:div#presets]
    [:label {:for "expression"} "势能 V(x)"]
    [:textarea#expression {:rows 4 :maxlength 300 :spellcheck "false" :autocapitalize "off"} ""]
    [:button#run "运行表达式"] [:small#feedback {:role "status"}]]
   [:div#shortcuts]
   [:p#note]])

(defn- layout []
  [:div#app
   (header)
   [:main
    [:div.heading
     [:div [:div#kicker] [:h1#title]]
     [:span#method]]
    [:div.workspace
     [:div.view (screen)
      [:div.equation
       [:div.formula-head [:span#formula-label "核心公式"] [:button#inspect "查看源码 ↗"]]
       [:div#formula] [:pre#source {:hidden true}]]]
     (inspector)]]
   [:dialog#catalog
    [:div.caption [:h2 "全部实验"] (button "close" "关闭" :close)]
    [:div#directory]]
   [:dialog#code-panel
    [:div.caption [:h2#code-title "实验源码"] (button "code-close" "关闭" :close)]
    [:div#code-tabs]
    [:pre#listing]]
   [:noscript "请在支持 JavaScript 的浏览器中打开本页."]])

(defn- build-client []
  (let [build (requiring-resolve 'cljs.build.api/build)
        tmp (java.nio.file.Files/createTempDirectory
             "emmy-lab-" (make-array java.nio.file.attribute.FileAttribute 0))
        target (io/file (str tmp) "studio.js")]
    (try
      (build nil {:main 'emmy.studio
                  :output-dir (str tmp) :output-to (.getPath target)
                  :optimizations :simple :parallel-build true :pretty-print false
                  :language-in :ecmascript-next :language-out :ecmascript-next
                  :process-shim false :target :browser})
      (slurp target)
      (finally (doseq [f (reverse (file-seq (.toFile tmp)))] (io/delete-file f true))))))

(defonce ^:private client-cache (atom nil))

(defn- client []
  (locking client-cache
    (let [inputs (for [file (file-seq (io/file "notebooks/emmy"))
                       :when (str/ends-with? (str file) ".cljs")]
                   [(str file) (.lastModified file)])
          key (into {} inputs)]
      (when-not (= key (:key @client-cache))
        (reset! client-cache {:key key :js (build-client)}))
      (:js @client-cache))))

(defn- script [s]
  [:script (h/raw (str/replace s #"(?i)</script" (constantly "<\\/script")))])

(defn- listings []
  (into {}
        (for [file ["multiviewer" "compiler" "differential" "double_ellipsoid"
                    "double_pendulum" "ellipsoid" "frenet_serret" "function_algebra"
                    "klein" "oscillator" "phase_portrait" "playground" "pq_knot"
                    "quartic_well" "rule_30" "taylor_series" "toroid" "models" "dynamics.cljs" "geometry.cljs" "formulas.cljs" "readout.cljs"]
              :let [path (if (str/ends-with? file ".cljs") file (str file ".clj"))]]
          [file (slurp (io/resource (str "emmy/" path)))])))

(defn- bootstrap []
  (let [compiled (m/compile-kernel "slope" :clj)
        slope (with-out-str (pp/pprint compiled))]
    (str (m/javascript) "\nglobalThis.slopeSource=" (json/write-str slope)
         ";\nglobalThis.emmyViews=" (json/write-str (m/expression-views) :escape-unicode false)
         ";\nglobalThis.emmySources=" (json/write-str (listings) :escape-unicode false) ";")))

(defn page
  "返回可直接打开的离线页面, 指定起始实验."
  [start]
  (str "<!doctype html>"
       (h/html
        [:html {:lang "zh-CN"}
         [:head
          [:meta {:charset "utf-8"}]
          [:meta {:name "viewport" :content "width=device-width,initial-scale=1"}]
          [:title "Emmy 数学实验室"]
          [:style (h/raw (slurp (io/resource "emmy/studio.css")))]]
         [:body {:data-experiment (name start)}
          (layout) (script (bootstrap)) (script (client))]])))

(defonce ^:private viewer-cache (atom nil))

(defn- assets []
  (locking viewer-cache
    (let [version (into {} (for [f (file-seq (io/file "notebooks/emmy")) :when (.isFile f)]
                             [(.getName f) (.lastModified f)]))]
      (when-not (= version (:version @viewer-cache))
        (let [css (-> (slurp (io/resource "emmy/studio.css"))
                      (str/replace ":root{" ":host{display:block;line-height:normal;")
                      (str/replace "body{" "#app{")
                      (str/replace "min-height:100svh" "min-height:0"))]
          (reset! viewer-cache
                  {:version version
                   :payload {:revision (hash version)
                             :markup (str (h/html [:style (h/raw css)] (layout)))
                             :script (str "(function(globalThis){\n" (bootstrap) "\n"
                                          (client) "\n}).call({},{});")}})))
      (:payload @viewer-cache))))

(defn viewer
  "将 notebook 的同步 atom 绑定到 Clerk Viewer. 只在首次挂载时初始化画布."
  [state-var]
  {:transform-fn (fn [wrapped]
                   (-> wrapped
                       (update :nextjournal/value #(assoc (assets) :choices %))
                       (assoc :nextjournal/width :full)
                       clerk/mark-presented))
   :render-fn
   (list 'fn '[data]
         (list
          '(fn [state {:keys [choices markup script revision]}]
             (let [scene @state]
               [:div
                (into [:div.flex.flex-wrap.items-center.gap-2.mx-auto.px-5.py-3
                       {:style {:max-width "900px"}}
                       [:span.text-xs.font-mono.mr-2 "CLERK / 场景"]]
                      (for [[label params] choices
                            :let [active (= params (select-keys scene (keys params)))]]
                        [:button.px-3.py-2.rounded-lg.text-sm.font-medium
                         {:class (if active "bg-slate-800 text-white" "bg-slate-100 text-slate-700")
                          :aria-pressed active
                          :on-click #(reset! state params)}
                         label]))
                [:div {:key revision :class "emmy-viewer"
                    :ref (fn [host]
                           (when host
                             (aset host "emmyCommit"
                                   (fn [value]
                                     (let [next-scene (update (js->clj value :keywordize-keys true) :id keyword)]
                                       (when (not= next-scene @state)
                                         (reset! state next-scene)))))
                             (when-not (.-shadowRoot host)
                               (let [root (.attachShadow host (clj->js {:mode "open"}))
                                     module (.createElement js/document "script")]
                                 (set! (.-innerHTML root) markup)
                                 (set! (.-textContent module) script)
                                 (.appendChild host module)
                                 (.remove module)))
                             ((aget host "emmyApply") (clj->js scene))))}]]))
          (symbol state-var) 'data))})

(defn -main [& [file]]
  (let [target (or file "emmy-lab.html")]
    (try (io/make-parents target)
         (spit target (page :coupled))
         (println "已生成" target)
         (finally (shutdown-agents)))))
