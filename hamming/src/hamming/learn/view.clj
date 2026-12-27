(ns hamming.learn.view
  "One original fragment or one independently evaluated result per Clerk cell."
  (:require [clojure.edn :as edn]
            [clojure.java.io :as io]
            [clojure.walk :as walk]
            [nextjournal.clerk :as clerk]
            [hamming.book :as book]
            [hamming.client :as client]
            [hamming.prob.view :as p]))

(def index book/learning-index)
(def by-key (into {} (map (juxt :key identity) index)))
(defn- url [s] (clerk/doc-url (book/learning-path (:slug s))))
(defn- topic [key] (or (by-key key) (throw (ex-info "Unknown section" {:key key}))))
(defn- render [form data]
  (clerk/with-viewer {:transform-fn clerk/mark-presented :render-fn form} data))
(defn- cell [kind payload] (render p/mount {:kind kind :payload payload}))
(defn- topics [id] (filter #(= id (:chapter %)) index))
(defn- entries [id]
  (into [:div.ha-toc.pr-list]
        (for [{:keys [title models equations] :as s} (topics id)]
          [:a {:href (url s)}
           [:b (first (.split title " " 2))] [:span (second (.split title " " 2))]
           [:small (str (count models) " 个实验" (when (pos? equations) (str " · " equations " 式")) " ↗")]])))
(defn contents [id]
  (clerk/html [:section.pr-chapter [:h3 "分节阅读与实验"]
               [:p "中文正文取自汉明的《学习的艺术》译稿. 小节按论题划分, 可在节首打开中英对照."]
               (entries id)]))
(defn library []
  (clerk/html
   (into [:div.pr-library]
         (for [{:keys [id title]} book/chapters :when (= \L (first id))
               :let [ss (topics id)]]
           [:details {:open (= id "L01")}
            [:summary [:b id] "  " title
             [:small (str (count ss) " 节 · " (count (mapcat :models ss)) " 个实验")]]
            (entries id)
            [:a {:href (clerk/doc-url (book/path id))} "本章导读与综合实验 ↗"]]))))
(defn quick-start []
  (clerk/html
   [:div.pr-shortcut
    [:b "学会学习 · 中文版"]
    [:a {:href (url (topic "L01.01"))} "第一节"]
    [:a {:href (url (topic "L09.05"))} "高维球"]
    [:a {:href (url (topic "L11.03"))} "Huffman 编码"]
    [:a {:href (url (topic "L30.03"))} "研究选题"]]))
(defn nav [key]
  (let [{:keys [chapter] :as s} (topic key)
        i (.indexOf index s)
        before (get index (dec i)) after (get index (inc i))]
    (clerk/html
     [:nav.ha-nav.pr-nav
      [:a {:href (clerk/doc-url book/index)} "↖ 两册"]
      [:a {:href (clerk/doc-url (book/path chapter))} (str "第 " (parse-long (subs chapter 1)) " 章目录")]
      (if before [:a {:href (url before) :title (:title before)} (str "← " (:key before))]
          [:a {:href (clerk/doc-url (book/learning-aux-path "intro"))} "← 导论"])
      [:b key]
      [:a {:href (clerk/doc-url (book/learning-aux-path "terms"))} "索引"]
      (when after [:a {:href (url after) :title (:title after)} (str (:key after) " →")])])))
(defn search-book []
  (cell "learning-search"
        (mapv (fn [{:keys [models key title] :as s}]
                {:key key :href (url s)
                 :models (into [{:key key :title (str title " · 小节")}]
                               (map (fn [m] {:key (:key m)
                                             :title (str (first (.split title " " 2)) " · " (:title m))}) models))})
              index)))
(defn overview [key]
  (cell "learning-overview" (select-keys (topic key) [:key :models :equations])))
(defn material [key]
  (let [file (io/file "local-books" "learning" (str (:slug (topic key)) ".edn"))]
    (when (.isFile file)
      (let [sections (edn/read-string (slurp file :encoding "UTF-8"))]
        (mapv #(assoc % :slug (:slug (topic key))) sections)))))
(defn source [parts i]
  (if-let [part (get parts i)]
    (cell (:type part) part)
    (if (zero? i) (clerk/md "未载入本地书稿. 实验仍可单独运行.") (clerk/html [:span]))))
(defn parameters [state-var id {:keys [choices kind] :as m}]
  (render (client/attach state-var p/input-view)
          (walk/postwalk #(if (number? %) (double %) %)
                         (cond-> (assoc (select-keys m [:title :hint :prompt :params]) :id id :kind (name kind))
                           choices (assoc :choices (mapv first choices))))))
(defn graph [id result]
  (if (:alternatives result)
    (cell "decision" (assoc (dissoc result :steps :arguments) :id id))
    (p/graph id result)))
(defn calculation [id index result]
  (cell "steps" (assoc (select-keys result [:steps :arguments])
                       :id id :index index :scenario (contains? result :alternatives))))
(defn note [key]
  (render client/notebook {:id (str "sec-" key) :note (str (:title (topic key)) " · 你会怎样把这个方法用到自己的问题上?")}))
(defn export-notes []
  (render client/backup (into (mapv #(select-keys % [:id :title]) book/chapters)
                              (map (fn [{:keys [key title]}] {:id (str "sec-" key) :title title})
                                   (concat index book/sections-index)))))

(defn aux-url [slug] (clerk/doc-url (book/learning-aux-path slug)))
(defn extra-links []
  (clerk/html
   (into [:nav.pr-row.le-aux [:b "学习的艺术"]]
         (for [[slug title] book/learning-aux] [:a {:href (aux-url slug)} title]))))

(defn front-nav [slug]
  (let [front (mapv first book/learning-aux)
        position (.indexOf front slug)
        [back next] (case slug
                      "foreword" [nil ["preface" "前言 →"]]
                      "preface" [["foreword" "← 序言"] ["intro" "导论 →"]]
                      "intro" [["preface" "← 前言"] nil]
                      "terms" [nil nil])]
    (clerk/html
     [:nav.ha-nav.pr-nav
      [:a {:href (clerk/doc-url book/index)} "↖ 两册目录"]
      (when back [:a {:href (aux-url (first back))} (second back)])
      [:b (second (nth book/learning-aux position))]
      (if next
        [:a {:href (aux-url (first next))} (second next)]
        [:a {:href (url (first index))} "进入正文 →"])])))

(defn auxiliary [slug]
  (assert (some #(= slug (first %)) book/learning-aux))
  (let [file (io/file "local-books" "learning_aux" (str slug ".edn"))]
    (when (.isFile file) (edn/read-string (slurp file :encoding "UTF-8")))))

(defn term-index []
  (if-let [terms (auxiliary "terms")]
    (let [paths (into (into {} (for [s index] [(:slug s) (url s)]))
                      (for [[slug _] book/learning-aux] [slug (aux-url slug)]))]
      (cell "terms" {:terms terms :paths paths}))
    (clerk/md "请在本地书稿目录载入中文索引.")))
