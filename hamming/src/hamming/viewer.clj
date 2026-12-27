(ns hamming.viewer
  (:require [nextjournal.clerk :as clerk]
            [hamming.client :as client]
            [hamming.book :as book]))

(defn- render [form data]
  (clerk/with-viewer {:transform-fn clerk/mark-presented :render-fn form} data))

(defn setup []
  (render client/setup {:source client/script :revision (hash client/script)
                        :css (book/resource "lab.css")}))

(defn controls [v id]
  (render (client/attach v client/controls)
          (select-keys (book/by-id id) [:id :params :compare])))

(defn plot [v id]
  (render (client/attach v client/display) {:id id :part "plot"}))

(defn metrics [v id]
  (render (client/attach v client/display) {:id id :part "metrics"}))

(defn reading [id]
  (if-let [s (book/sections id)]
    (render client/reading {:id id :content s})
    (clerk/md "本地书稿未加载. 实验、公式和练习可独立运行.")))

(defn journal [id]
  (render client/notebook (select-keys (book/by-id id) [:id :note])))

(defn export-notes []
  (render client/backup (mapv #(select-keys % [:id :title]) book/chapters)))

(defn exercise [id]
  (let [{:keys [q a]} (book/by-id id)]
    (clerk/html [:details.ha-question [:summary q] [:p a]])))

(defn- jump [id label] [:a {:href (clerk/doc-url (book/path id))} label])

(defn nav [id]
  (let [{:keys [prev next]} (book/by-id id)]
    (clerk/html
     [:nav.ha-nav
      [:a {:href (clerk/doc-url book/index)} "↖ 两册目录"]
      (when prev (jump prev (str "← " prev)))
      [:b id]
      (when next (jump next (str next " →")))])))

(defn toc [kind]
  (clerk/html
   (into [:div.ha-toc]
         (for [{:keys [id title lab]} book/chapters :when (= kind (subs id 0 1))]
           [:a {:href (clerk/doc-url (book/path id))}
            [:b id] [:span title] [:small lab " ↗"]]))))

(defn pair [id]
  (let [{:keys [pair link]} (book/by-id id)]
    (clerk/html [:div.ha-pair (jump pair (str "交叉阅读 · " pair "  " (:title (book/by-id pair)) " ↗"))
                 [:p link]])))
