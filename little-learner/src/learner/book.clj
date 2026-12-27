(ns learner.book
  (:require [clojure.edn :as edn] [clojure.java.io :as io] [clojure.string :as str])
  (:import [java.util Base64]))
(defn resource [filename] (slurp (io/resource (str "learner/" filename)) :encoding "UTF-8"))
(def index "notebooks/index.clj")
(def sections (edn/read-string (resource "index.edn")))
(defn section-path [slug] (str "notebooks/reader/" slug ".clj"))
(def paths (into [index] (map (comp section-path :slug) sections)))
(defn embed [html]
  (str/replace html #"src=\"(images/[-a-zA-Z0-9_.]+)\""
    (fn [[_ path]]
      (let [f (io/file "local-books" "source" path)]
        (if (.isFile f)
          (str "src=\"data:image/" (if (.endsWith path ".png") "png" "jpeg") ";base64,"
               (.encodeToString (Base64/getEncoder) (java.nio.file.Files/readAllBytes (.toPath f))) "\"")
          "alt=\"本地书稿缺少这张插图\"")))))
(defn material [slug]
  (let [f (io/file "local-books" (str slug ".edn"))]
    (when (.isFile f)
      (mapv (fn [p] (reduce #(if (%2 %1) (update %1 %2 embed) %1) p [:html :left :right]))
            (edn/read-string (slurp f :encoding "UTF-8"))))))
