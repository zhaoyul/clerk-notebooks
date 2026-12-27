(ns emmy.ui
  "生成可通过键盘和触摸操作的控件."
  (:require [clojure.string :as str]
            [emmy.catalog :as cat]
            [emmy.formulas :as f]
            [emmy.paint :as paint]
            [emmy.readout :as readout]))

(def root (when (exists? js/document)
            (or (some-> js/document .-currentScript .-parentNode .-shadowRoot) js/document)))
(def host (when root (.-host root)))
(defn el [id] (.getElementById root id))
(defn text! [id value]
  (let [node (el id) value (str value)]
    (when (not= (.-textContent node) value) (set! (.-textContent node) value))))
(defn show! [id value] (set! (.-hidden (el id)) (not value)))
(defn attr! [element prop value] (.setAttribute element prop (str value)))
(defn on! [element event handler] (.addEventListener element event handler))
(defn make [tag parent class-name]
  (let [element (.createElement js/document tag)]
    (set! (.-className element) class-name)
    (.appendChild parent element)
    element))
(defn- btn [parent label click]
  (let [node (make "button" parent "")]
    (set! (.-textContent node) label)
    (on! node "click" click)
    node))
(defn- two [i] (.padStart (str i) 2 "0"))

(defn directory! [select!]
  (let [groups (distinct (map :group cat/exhibits))]
    (doseq [group groups
            :let [section (make "section" (el "directory") "")]]
      (set! (.-textContent (make "h3" section "")) group)
      (doseq [[i item] (map-indexed vector cat/exhibits)
              :when (= group (:group item))
              :let [id (:id item)
                    b (btn section "" #(select! id))]]
        (set! (.-id b) (str "open-" (name id)))
        (set! (.-textContent (make "small" b "")) (two (inc i)))
        (set! (.-textContent (make "span" b "")) (:title item))))))

(defn- precision [step]
  (count (second (str/split (str step) #"\."))))

(defn slider! [parent [k label low high step] change!]
  (let [container (make "label" parent "field")
        row (make "span" container "row")
        title (make "span" row "")
        output (make "output" row "")
        input (make "input" container "")]
    (set! (.-textContent title) label)
    (set! (.-id output) (str "output-" (name k)))
    (set! (.-type input) "range")
    (set! (.-id input) (str "param-" (name k)))
    (attr! input "aria-label" label)
    (set! (.-min input) low)
    (set! (.-max input) high)
    (set! (.-step input) step)
    (on! input "input" #(change! {k (js/Number (.-value input)) :preview true}))
    (on! input "change" #(change! {k (js/Number (.-value input))}))))

(defn- choices! [parent [k label choices] change!]
  (let [container (make "div" parent "field")
        title (make "span" container "row")
        buttons (make "div" container "choice")]
    (set! (.-textContent title) label)
    (doseq [[index option] (map-indexed vector choices)]
      (set! (.-id (btn buttons option #(change! {k index}))) (str (name k) index)))))

(def quick
  {:knot [["三叶结" {:p 3 :q 2}] ["五叶结" {:p 5 :q 2}] ["八绕" {:p 3 :q 8}]]
   :rule [["30" {:rule 30}] ["90" {:rule 90}] ["110" {:rule 110}]]
   :ellipsoid [["球面大圆" {:gravity 0 :a 1.8 :b 1.8 :c 1.8}]]
   :coupled [["解除耦合" {:stiffness 0}] ["强耦合" {:stiffness 9}]]
   :oscillator [["2 ∶ 3 ∶ 5" {:wx 2 :wy 3 :wz 5}] ["失谐" {:wx 2 :wy 3.1 :wz 5}]]
   :pendulum [["振荡" {:theta 1.2 :omega 0}] ["连续旋转" {:theta 0 :omega 8 :gravity 9.8 :length 1}]]
   :torus [["外缘圆" {:latitude 0 :latitude-speed 0}] ["穿越内缘" {:longitude-speed 0.15 :latitude-speed 2.5}]]})

(defn controls! [{:keys [id item params]} change!]
  (text! "controls" "")
  (text! "shortcuts" "")
  (text! "feedback" "")
  (show! "editor" (= id :playground))
  (when (= id :playground)
    (text! "presets" "")
    (set! (.-value (el "expression")) (:expression params))
    (doseq [[label expr] f/presets]
      (btn (el "presets") label #(do (set! (.-value (el "expression")) expr)
                                      (.click (el "run"))))))
  (doseq [spec (:controls item)]
    ((if (vector? (nth spec 2)) choices! slider!) (el "controls") spec change!))
  (doseq [[label values] (get quick id)]
    (btn (el "shortcuts") label #(change! values))))

(defn- math [tag & children]
  (let [node (.createElementNS js/document "http://www.w3.org/1998/Math/MathML" tag)]
    (doseq [child children] (.append node child))
    node))

(defn- polynomial! [target {:keys [choice order]} fallback]
  (let [base (math "mrow"
                   (math "msub" (math "mi" "P") (math "mn" (str order)))
                   (math "mo" "(") (math "mi" "x") (math "mo" ")") (math "mo" "="))
        terms (remove #(zero? (second %)) (map-indexed vector (f/coefficients choice order)))
        formula (math "math" base)]
    (attr! formula "aria-label" fallback)
    (when (empty? terms) (.append base (math "mn" "0")))
    (doseq [[i [power coef]] (map-indexed vector terms)
            :let [denominator (if (= choice 2) power (f/factorial power))
                  top (case power 0 (math "mn" "1") 1 (math "mi" "x")
                            (math "msup" (math "mi" "x") (math "mn" (str power))))]]
      (when (pos? i) (.append base (math "mo" (if (neg? coef) "−" "+"))))
      (.append base (if (= denominator 1) top
                        (math "mfrac" top (math "mn" (str denominator))))))
    (.replaceChildren target formula)))

(defn- show-formula! [{:keys [id params] :as scene}]
  (let [formula (readout/formula scene)]
    (text! "formula-label" (if (= id :views)
                             (nth ["化简后的公式" "化简后的结构" "原始公式" "原始结构"] (:view params))
                             "核心公式"))
    (if (and (= id :taylor) (exists? js/MathMLElement))
      (polynomial! (el "formula") params formula)
      (text! "formula" formula))))

(defn sync! [{:keys [id params item] :as scene}]
  (let [space? (cat/space? id params)
        source (readout/source scene)]
    (show! "tools" space?)
    (attr! (el "screen") "data-space" (boolean space?))
    (attr! (el "stage") "data-rule" (= id :rule))
    (attr! (el "stage") "data-split" (boolean (#{:well :playground :pendulum} id)))
    (text! "hint" (cond space? "拖动旋转 · 滚轮缩放"
                        (#{:dual :algebra :compiler :taylor :views} id) "拖动取样"
                        (= id :rule) "点按切换状态"
                        :else "空格键暂停"))
    (show-formula! scene)
    (show! "source" (some? source))
    (text! "source" source)
    (doseq [[k _ low high step] (:controls item)
            :let [v (get params k)]]
      (if (vector? low)
        (doseq [i (range (count low))]
          (attr! (el (str (name k) i)) "aria-pressed" (= i v)))
        (let [input (el (str "param-" (name k)))
              log? (and (= id :taylor) (= k :x) (= 2 (:choice params)))
              lo (if log? -0.91 low) hi (if log? 1.8 high)
              amount (* 100 (/ (- v lo) (- hi lo)))]
          (set! (.-min input) lo)
          (set! (.-max input) hi)
          (set! (.-value input) v)
          (.setProperty (.-style input) "--amount" (str amount "%"))
          (text! (str "output-" (name k)) (paint/fmt v (precision step))))))))

(defn header! [{:keys [id item] :as scene}]
  (text! "title" (:title item))
  (when-not host (set! (.-title js/document) (str (:title item) " · Emmy 数学实验室")))
  (text! "kicker" (str (:group item) "  /  " (:en item)))
  (text! "method" (readout/method scene))
  (text! "note" (:note item))
  (attr! (el "screen") "aria-label" (:title item))
  (doseq [[i exhibit] (map-indexed vector cat/exhibits)
          :let [selected (= (:id exhibit) id)]]
    (attr! (el (str "open-" (name (:id exhibit)))) "aria-current" selected)
    (when selected (text! "counter" (str (two (inc i)) " / " (count cat/exhibits))))))

(defn playback! [{:keys [playing spin]}]
  (attr! (el "play") "data-playing" playing)
  (attr! (el "play") "aria-label" (if playing "暂停" "播放"))
  (attr! (el "rotate") "aria-pressed" spin))

(defn readings! [{:keys [time] :as scene}]
  (text! "time" (str (paint/fmt time) " s"))
  (doseq [[i [label value]] (map-indexed vector (readout/metrics scene))]
    (text! (str "key" i) label)
    (text! (str "val" i) value)))
