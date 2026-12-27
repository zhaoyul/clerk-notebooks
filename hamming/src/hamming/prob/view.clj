(ns hamming.prob.view
  "One Clerk value per source fragment, formula, parameter set, plot and numerical derivation."
  (:require [clojure.edn :as edn]
            [clojure.java.io :as io]
            [clojure.walk :as walk]
            [nextjournal.clerk :as clerk]
            [hamming.book :as book]
            [hamming.client :as client]))

(def index book/sections-index)
(def by-key (into {} (map (juxt :key identity) index)))
(defn- url [s] (clerk/doc-url (book/section-path (:slug s))))
(defn- topic [key] (or (by-key key) (throw (ex-info "Unknown section" {:key key}))))
(defn- render [form data]
  (clerk/with-viewer {:transform-fn clerk/mark-presented :render-fn form} data))

(defn nav [key]
  (let [{:keys [chapter] :as s} (topic key)
        i (.indexOf index s)
        before (get index (dec i)) after (get index (inc i))]
    (clerk/html
     [:nav.ha-nav.pr-nav
      [:a {:href (clerk/doc-url book/index)} "↖ 两册"]
      [:a {:href (clerk/doc-url (book/path chapter))} (str "第 " (parse-long (subs chapter 1)) " 章目录")]
      (when before [:a {:href (url before) :title (:title before)} (str "← " (:key before))])
      [:b key]
      (when after [:a {:href (url after) :title (:title after)} (str (:key after) " →")])])))

(defn- entries [id]
  (into [:div.ha-toc.pr-list]
        (for [{:keys [key title models equations] :as s} index :when (= id (:chapter s))]
          [:a {:href (url s)}
           [:b key] [:span (if (.startsWith title key) (subs title (count key)) (.replace title key ""))]
           [:small (str (count models) " 个实验" (when (pos? equations) (str " · " equations " 式")) " ↗")]])))
(defn contents [id]
  (clerk/html [:section.pr-chapter [:h3 "分节阅读与实验"] (entries id)]))
(defn library []
  (clerk/html
   (into [:div.pr-library]
         (for [{:keys [id title]} book/chapters :when (= \P (first id))]
           [:details {:open (= id "P01")}
            [:summary [:b id] "  " title
             [:small (str (count (filter #(= id (:chapter %)) index)) " 节")]]
            (entries id)
            [:a {:href (clerk/doc-url (book/path id))} "章末综合实验与练习 ↗"]]))))
(defn quick-start []
  (clerk/html
   [:div.pr-shortcut
    [:b "概率的艺术 · 逐节阅读"]
    [:a {:href (url (topic "1.1"))} "从头读"]
    [:a {:href (url (topic "1.8"))} "条件概率"]
    [:a {:href (url (topic "7.5"))} "最大熵"]
    [:a {:href (url (topic "9.3"))} "二项近似"]]))

(def mount
  '(fn [{:keys [kind payload]}]
     [:div {:class (str "pr-" kind)
            :ref (fn [node]
                   (when node
                     (js/requestAnimationFrame
                      (fn []
                        (when (.-isConnected node)
                          (.probability (aget js/window "HammingLab") node kind (clj->js payload))))))
                   nil)}]))

(def input-view
  '(fn [state data]
     (let [values @state]
       [:div.ha-controls.pr-input
        {:ref (fn [node]
                (when node
                  (js/requestAnimationFrame
                   (fn []
                     (when (and (.-isConnected node) (= values @state))
                       (.probabilityControls (aget js/window "HammingLab") node (clj->js data)
                                             (clj->js values) (fn [a] (reset! state (js->clj a))))))))
                nil)}])))

(defn- cell [kind payload] (render mount {:kind kind :payload payload}))
(defn search-book []
  (cell "search" (mapv (fn [s] (assoc (select-keys s [:models :key]) :href (url s))) index)))
(defn overview [key]
  (cell "overview" (select-keys (topic key) [:key :models :equations])))

(defn material [key]
  (let [file (io/file "local-books" "sections" (str (:slug (topic key)) ".edn"))]
    (when (.isFile file)
      (let [parts (edn/read-string (slurp file :encoding "UTF-8"))
            counts (frequencies (keep :scope parts))]
        (mapv #(if (:scope %) (assoc % :total (counts (:scope %))) %) parts)))))

(defn- fragment [material n kind]
  (if-let [part (get material n)]
    (do (assert (= (:type part) kind))
        (cell kind part))
    (if (zero? n)
      (clerk/md "未载入本地书稿. 章节实验仍可独立运行.")
      (clerk/html [:span]))))
(defn prose [material n] (fragment material n "text"))
(defn equation [material n] (fragment material n "eq"))

;; Convert ratios and big integers to portable numeric values at the display boundary only.
(defn- portable [x]
  (walk/postwalk (fn [v] (cond (number? v) (double v) (seq? v) (vec v) :else v)) x))
(defn initial [model]
  (assert (:params model) "An experiment needs a parameter specification")
  (mapv #(nth % 4) (:params model)))
(defn parameters [state-var id model]
  (render (client/attach state-var input-view)
          (portable (assoc (select-keys model [:title :hint :params]) :id id))))
(defn solve [{:keys [params run]} values]
  (let [args (mapv (fn [[_ lo hi step origin] raw]
                     (let [x (min hi (max lo raw))]
                       (if (every? integer? [lo hi step origin]) (Math/round (double x)) (double x))))
                   params values)]
    (portable (assoc (run args) :arguments args))))
(defn graph [id result]
  (cell "graph" (assoc (dissoc result :steps :arguments) :id id)))
(defn calculation [id result]
  (cell "steps" (assoc (select-keys result [:steps :arguments]) :id id)))

(defn note [key]
  (render client/notebook {:id (str "sec-" key) :note (str "第 " key " 节笔记 · 哪个条件改变了你的判断?")}))
(defn export-notes []
  (render client/backup (into (mapv #(select-keys % [:id :title]) book/chapters)
                              (map (fn [{:keys [key title]}] {:id (str "sec-" key) :title title}) index))))
