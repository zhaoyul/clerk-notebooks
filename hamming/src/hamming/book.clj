(ns hamming.book
  (:require [clojure.edn :as edn]
            [clojure.java.io :as io]
            [clojure.string :as str]))

(defn resource [filename]
  (slurp (io/resource (str "hamming/" filename)) :encoding "UTF-8"))

(def chapters (edn/read-string (resource "chapters.edn")))
(def by-id (into {} (map (juxt :id identity) chapters)))
(defn path [id] (str "notebooks/" (str/lower-case id) ".clj"))
(def index "notebooks/index.clj")
(def sections-index (edn/read-string (resource "sections.edn")))
(defn section-path [slug] (str "notebooks/probability/" slug ".clj"))
(def learning-index (edn/read-string (resource "learning.edn")))
(defn learning-path [slug] (str "notebooks/learning/" slug ".clj"))
(def learning-aux [["foreword" "序言"] ["preface" "前言"] ["intro" "导论"] ["terms" "索引"]])
(defn learning-aux-path [slug] (str "notebooks/learning_aux/" slug ".clj"))
(def paths
  (vec (concat [index] (map (comp path :id) chapters)
               (map (comp section-path :slug) sections-index)
               (map (comp learning-path :slug) learning-index)
               (map (comp learning-aux-path first) learning-aux))))
(defn sections [id]
  (when (contains? by-id id)
    (let [f (io/file "local-books" (str id ".json"))]
      (when (.isFile f) (slurp f :encoding "UTF-8")))))
