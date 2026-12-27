(ns emmy.showcase
  "显式开启的巡演和只读源码面板."
  (:require [clojure.string :as str]
            [emmy.geometry :as g]
            [emmy.ui :as ui :refer [el on!]]))

(def source-file
  {:coupled "double_ellipsoid" :ellipsoid "ellipsoid" :torus "toroid"
   :double "double_pendulum" :pendulum "phase_portrait" :well "quartic_well"
   :oscillator "oscillator" :knot "pq_knot" :frenet "frenet_serret"
   :mobius "klein" :bagel "klein" :klein "klein" :conoid "klein"
   :dual "differential" :taylor "taylor_series" :algebra "function_algebra"
   :views "multiviewer" :compiler "compiler" :rule "rule_30" :playground "playground"})

(def source-kernel
  {:coupled :spring :torus :torus :double :double :pendulum :pendulum :well :well
   :knot :frame :frenet :frame :compiler :slope :algebra :third})

(defn- listing! [text]
  (ui/text! "listing" "")
  (doseq [token (re-seq #"(?s)\"(?:\\.|[^\"\\])*\"|[^\"]+" text)]
    (let [span (ui/make "span" (el "listing") (if (str/starts-with? token "\"") "string" ""))]
      (set! (.-textContent span) token)))
  (set! (.-scrollTop (el "listing")) 0))

(defn- inspect! [{:keys [id item]}]
  (let [files js/globalThis.emmySources
        file (source-file id)
        kernel (source-kernel id)
        model (cond (#{:klein :bagel :conoid :mobius} id) "geometry.cljs"
                    (#{:playground :rule :taylor :dual} id) "formulas.cljs"
                    (#{:views :compiler} id) "readout.cljs"
                    (#{:ellipsoid :coupled :double :pendulum :torus :oscillator :well} id) "dynamics.cljs"
                    :else "geometry.cljs")
        tabs (cond-> [[(str file ".clj") (aget files file)] [model (aget files model)]]
               (not (#{:klein :bagel :conoid :mobius :dual :rule :views :taylor :playground} id))
               (conj ["models.clj" (aget files "models")])
               kernel (conj ["生成的 JS" (.toString (g/kernel kernel))]))]
    (ui/text! "code-title" (:title item))
    (ui/text! "code-tabs" "")
    (doseq [[label value] tabs
            :let [button (ui/make "button" (el "code-tabs") "")]]
      (set! (.-textContent button) label)
      (on! button "click"
           (fn []
             (doseq [b (array-seq (.-children (el "code-tabs")))]
               (ui/attr! b "aria-pressed" (identical? b button)))
             (listing! value))))
    (.click (.-firstElementChild (el "code-tabs")))
    (.showModal (el "code-panel"))))

(defonce elapsed (volatile! nil))

(defn touring? [] (some? @elapsed))

(defn- set-tour! [enabled]
  (vreset! elapsed (when enabled 0))
  (set! (.. (el "progress") -style -transform) "scaleX(0)")
  (ui/attr! (el "tour") "aria-pressed" enabled)
  (doseq [attr ["title" "aria-label"]]
    (ui/attr! (el "tour") attr (if enabled "退出巡演" "自动巡演")))
  (ui/text! "tour-title" (if enabled "退出巡演" "自动巡演"))
  (ui/show! "progress" enabled))

(defn stop! [] (when (touring?) (set-tour! false)))

(defn choreograph
  "巡演时缓慢移动取样点和视角. 手动接管后保留最后一帧的参数."
  [{:keys [id spin params] :as scene} seconds]
  (let [key (cond
              (#{:dual :views :compiler} id) :x
              (and (= id :algebra) (= 1 (:mode params))) :phase)]
    (cond
      key (let [t (if (= key :phase) (* 2 @elapsed) @elapsed)
                x (* -2.65 (g/cos (/ (* g/pi t) 12)))]
            (assoc-in scene [:params key] (/ (js/Math.round (* 100 x)) 100)))
      (and (not spin) (#{:coupled :ellipsoid :torus :oscillator :frenet :mobius :algebra} id))
      (update scene :yaw + (* 0.105 seconds))
      :else scene)))

(defn tick! [seconds scene next! change!]
  (when (touring?)
    (let [before @elapsed
          now (+ before seconds)
          duration (if (= (:id scene) :double) 18 12)
          crossed? (fn [t] (and (< before t) (>= now t)))]
      (vreset! elapsed now)
      (set! (.. (el "progress") -style -transform) (str "scaleX(" (/ now duration) ")"))
      (case (:id scene)
        :algebra (when (crossed? 6) (change! {:mode 1}))
        :views (when (crossed? (* 3 (inc (int (/ before 3)))))
                 (change! {:view (mod (+ 2 (int (/ now 3))) 4)
                           :choice (if (>= now 6) 1 0)}))
        :compiler (cond (crossed? 4) (change! {:view 1}) (crossed? 8) (change! {:view 2}))
        :taylor (when (not= (int before) (int now)) (change! {:order (min 12 (inc (int now)))}))
        :rule (cond (crossed? 4) (change! {:rule 90}) (crossed? 8) (change! {:rule 110}))
        nil)
      (when (>= now duration)
        (vreset! elapsed 0)
        (next! 1)))))

(defn bind! [current playback!]
  (on! (el "inspect") "click" #(do (stop!) (inspect! @current)))
  (on! (el "code-close") "click" #(.close (el "code-panel")))
  (on! (el "tour") "click"
       (fn []
         (set-tour! (not (touring?)))
         (when (touring?) (playback! true))))
  (doseq [event ["pointerdown" "input" "keydown" "wheel"]]
    (.addEventListener ui/root event
                       (fn [e]
                         (when (and (touring?)
                                    (not (some-> (.-target e) (.closest "#tour,#full,#rate"))))
                           (stop!)))
                       true)))
