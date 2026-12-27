(ns learner.view
  "The document has a viewer for each exchange, and separately synced inputs, output and derivation for each lab."
  (:require [clojure.walk :as walk]
            [nextjournal.clerk :as clerk]
            [learner.book :as book]
            [learner.client :as client]
            [learner.lab :as lab]))
(def index book/sections)
(def by-slug (into {} (map (juxt :slug identity) index)))
(defn- url [s] (clerk/doc-url (book/section-path (:slug s))))
(defn- render [form data]
  (clerk/with-viewer {:transform-fn clerk/mark-presented :render-fn form} data))
(defn setup []
  (render client/setup {:source client/script :revision (hash client/script)
                        :css (str (book/resource "lab.css") (book/resource "reader.css"))}))
(defn nav [slug]
  (let [s (by-slug slug) i (.indexOf index s) prev (get index (dec i)) nxt (get index (inc i))]
    (clerk/html
     [:nav.ha-nav.pr-nav
      [:a {:href (clerk/doc-url book/index)} "↖ 全书目录"]
      (when prev [:a {:href (url prev) :title (:name prev)} (str "← " (:key prev))])
      [:b (:key s)]
      (when nxt [:a {:href (url nxt) :title (:name nxt)} (str (:key nxt) " →")])])))
(def mount
  '(fn [{:keys [kind payload]}]
     [:div {:class (str "pr-" kind)
            :ref (fn [node]
                   (when node
                     (js/requestAnimationFrame
                      (fn []
                        (when (.-isConnected node)
                          (.showCell (aget js/window "LittleLab") node kind (clj->js payload))))))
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
                       (.inputs (aget js/window "LittleLab") node (clj->js data)
                                             (clj->js values) (fn [a] (reset! state (js->clj a))))))))
                nil)}])))

(defn- cell [kind payload] (render mount {:kind kind :payload payload}))
(defn home []
  (cell "home" {:cover (book/embed "<img alt=\"The Little Learner\" src=\"images/9780262546379_FC.jpg\">")
                :sections (mapv (fn [s] (assoc (dissoc s :original) :href (url s))) index)}))
(defn overview [slug]
  (let [s (by-slug slug)]
    (cell "overview" (assoc s :siblings (mapv #(assoc (select-keys % [:key :name :slug]) :href (url %))
                                            (filter #(= (:unit %) (:unit s)) index))))))
(defn material [slug] (book/material slug))
(defn fragment [material n]
  (if-let [p (get material n)] (cell (:type p) p)
    (if (zero? n) (clerk/md "未载入本地译稿, 本节的 Clojure 计算仍可使用.") (clerk/html [:span]))))
(defn- portable [x]
  (walk/postwalk (fn [v] (cond (number? v) (double v) (seq? v) (vec v) :else v)) x))
(defn initial [model] (lab/initial model))
(defn parameters [state-var id model]
  (render (client/attach state-var input-view)
          (portable (assoc (select-keys model [:title :hint :params]) :id id))))
(defn solve [{:keys [run params]} values]
  (let [args (lab/args params values)]
    (portable (assoc (run args) :arguments args))))
(defn graph [id result]
  (cell "graph" (assoc (dissoc result :steps :arguments) :id id)))
(defn calculation [id owner unit idx model result]
  (cell "steps" (merge (select-keys result [:steps :arguments]) (select-keys model [:file :line :source])
                       {:id id :owner owner :unit unit :idx idx})))
(defn note [slug]
  (render client/notebook {:id (str "sec-" slug) :note (str (:key (by-slug slug)) " · 我的推导与疑问")}))
(defn export-notes []
  (render client/backup (mapv (fn [{:keys [slug title]}] {:id (str "sec-" slug) :title title}) index)))
