(ns hamming.learning-book-test
  "Check the binding from each original block to its Clerk cell. No notebook is evaluated."
  (:require [clojure.java.io :as io]
            [clojure.string :as str]
            [clojure.test :refer [deftest is testing]]
            [hamming.book :as book]))

;; Count the nine original entries of chapter 2 separately instead of one long list.
(def ^:private sizes
  [65 43 53 59 34 39 54 13 112 85 52 54 98 105 83 51 36 40 39 54 33 39 59 32 26 35 45 46 36 39])

(defn- chapter-index [chapter n pages]
  (let [nsym (symbol (str "hamming.learn." (str/lower-case chapter)))
        original @(requiring-resolve (symbol (str nsym) "models"))
        starts @(ns-resolve nsym 'sections)
        groups (mapcat :models pages)]
    (is (= (map first starts) (map :start pages)))
    (is (= (range 1 (inc n)) (mapcat #(range (:start %) (inc (:end %))) pages)))
    (is (= (range (count original)) (map :index groups)))
    (is (= (map #(update (select-keys % [:after :title :kind]) :kind name) original)
           (map #(select-keys % [:after :title :kind]) groups)))
    (doseq [[j {:keys [key slug start end title models]}] (map-indexed vector pages)]
      (testing key
        (is (= key (format "%s.%02d" chapter (inc j))))
        (is (= slug (format "%ss%02d" (str/lower-case chapter) (inc j))))
        (is (not (str/blank? title)))
        (is (seq models))
        (doseq [{:keys [key after]} models]
          (is (<= start after end))
          (is (= key (format "%s-%03d" chapter after))))))))

(deftest learning-inventory
  (let [pages book/learning-index groups (mapcat :models pages)
        chapters (group-by :chapter pages)]
    (is (= 251 (count pages) (count (set (map :slug pages))) (count (set (map :key pages)))))
    (is (= 30 (count chapters)))
    (is (= 1559 (reduce + sizes)))
    (is (= (count groups) (count (set (map :key groups)))))
    (is (= 207 (reduce + (map :equations pages))))
    (doseq [[j n] (map-indexed vector sizes)
            :let [chapter (format "L%02d" (inc j))]]
      (testing chapter (chapter-index chapter n (chapters chapter))))))

(defn- notebook [path]
  (let [source (slurp path :encoding "UTF-8")]
    (binding [*read-eval* false]
      (filterv seq? (read-string (str "[" (str/replace source "::clerk/" ":nextjournal.clerk/") "\n]"))))))

(def ^:private content #{'p/prose 'p/equation 'l/source})
(def ^:private activities #{'l/parameters 'l/graph 'l/calculation})
(defn- expected [{:keys [key index after]}]
  (let [state (symbol (format "!b%03d" after)) value (symbol (format "r%03d" after))]
    [(list 'l/parameters (list 'var state) key (list 'nth 'm/models index))
     (list 'l/graph key value)
     (list 'l/calculation key index value)]))

(defn- check-page [{:keys [slug key start end models equations]}]
  (let [path (book/learning-path slug)
        forms (notebook path)
        relevant (filter #(or (content (first %)) (activities (first %))) forms)
        calls (filter #(content (first %)) relevant)
        states (filter #(= 'defonce (first %)) forms)
        results (filter #(and (= 'def (first %)) (seq? (nth % 2 nil))
                              (= 'p/solve (first (nth % 2)))) forms)]
    (is (some #{path} book/paths))
    (is (some #{(list 'def 'material (list 'l/material key))} forms))
    (is (= (count models) (count states) (count results)))
    (is (every? #(:nextjournal.clerk/sync (meta %)) states))
    (is (= (map #(symbol (format "!b%03d" (:after %))) models) (map second states)))
    (doseq [[m state result] (map vector models states results)]
      (let [lookup (list 'nth 'm/models (:index m))]
        (is (= (list 'atom (list 'p/initial lookup)) (nth state 2)))
        (is (= (symbol (format "r%03d" (:after m))) (second result)))
        (is (= (list 'p/solve lookup (list 'clojure.core/deref (second state))) (nth result 2)))))
    (is (= (range (inc (- end start))) (map #(nth % 2) calls)))
    (is (every? #(= 'material (second %)) calls))
    (is (= equations (count (filter #(= 'p/equation (first %)) calls))))
    ;; Check exact source placement, including the three independent output forms.
    (let [by-block (group-by :after models)]
      (is (= relevant
             (mapcat (fn [call]
                       (cons call (mapcat expected (by-block (+ start (nth call 2))))))
                     calls))))
    (mapv first calls)))

(defn- count-tag [tag s]
  (count (re-seq (re-pattern (str "<" tag "\\b")) s)))

(defn- private-page [material {:keys [key start end models]} calls]
  (let [parts (material key)
        by-type {"text" 'p/prose "eq" 'p/equation "figure" 'l/source "table" 'l/source}]
    (is (vector? parts))
    (is (= (range start (inc end)) (map :block parts)))
    (is (= calls (map (comp by-type :type) parts)))
    (is (every? #(not (str/blank? (:html %))) parts))
    (let [anchors (into {} (map (juxt :key :title) models))]
      (is (every? #(and (contains? anchors (:near %)) (= (:target %) (anchors (:near %))))
                  (remove #(= "text" (:type %)) parts))))
    (is (every? #(and (= 1 (count-tag "math" (:html %))) (:scan %))
                (filter #(= "eq" (:type %)) parts)))
    (let [math-parts (filter #(pos? (count-tag "math" (:html %))) parts)
          eqs (filter #(= "eq" (:type %)) parts)]
      (is (every? #(= (count-tag "img" (:scan %)) (count-tag "math" (:html %))) math-parts))
      (is (= (range 1 (inc (count eqs))) (map :ordinal eqs)))
      (is (every? #(= key (:scope %)) eqs)))
    (merge (frequencies (map :type parts))
           {:images (reduce + (for [p parts :when (= "figure" (:type p))] (count-tag "img" (:html p))))
            :inline (reduce + (for [p parts :when (= "text" (:type p))] (count-tag "math" (:html p))))})))

(deftest learning-notebooks
  (let [installed? (.isDirectory (io/file "local-books" "learning"))
        material (when installed? (requiring-resolve 'hamming.learn.view/material))
        totals (reduce (fn [acc page]
                         (testing (:key page)
                           (let [calls (check-page page)]
                             (if material
                               (merge-with + acc (private-page material page calls))
                               acc)))) {} book/learning-index)]
    (when installed?
      (is (= {"eq" 207 "text" 1264 "figure" 72 "table" 16 :images 73 :inline 5} totals)))))


(deftest chinese-edition
  (is (= 4 (count book/learning-aux)))
  (doseq [[slug _] book/learning-aux]
    (is (.isFile (io/file (book/learning-aux-path slug))))
    (is (some #{(book/learning-aux-path slug)} book/paths)))
  (when (.isDirectory (io/file "local-books" "learning_aux"))
    (let [read-page (requiring-resolve 'hamming.learn.view/material)
          other (requiring-resolve 'hamming.learn.view/auxiliary)
          terms (other "terms")
          refs (mapcat :refs terms)
          sections (into {} (map (fn [s] [(:slug s) (read-page (:key s))]) book/learning-index))
          pages (into sections (for [[slug _] (butlast book/learning-aux)] [slug (other slug)]))
          blocks (mapcat val sections)
          text (filter #(= "text" (:type %)) blocks)]
      (is (= 178 (count terms)))
      (is (= 406 (count refs)))
      (is (every? #(not (str/blank? (:term %))) terms))
      (is (= [51 11 3] (mapv #(count (pages %)) ["foreword" "preface" "intro"])))
      (is (every? :cn (mapcat val pages)))
      (is (every? :enHtml text))
      (is (every? (fn [items] (some #(re-find #"[一-龥]" (:html %)) items)) (vals sections)))
      (is (str/includes? (:html (first (sections "l01s01"))) "本课程的目的"))
      (is (not-any? #(re-find #"(?i)(#ERROR|<script|<iframe|src=\"img-org)" (:html %)) blocks))
      (doseq [{:keys [slug block]} refs]
        (is (some #(= block (:block %)) (pages slug)) (str slug " / " block))))))
