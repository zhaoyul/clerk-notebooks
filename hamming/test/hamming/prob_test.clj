(ns hamming.prob-test
  "Check the section notebooks without loading Clerk or evaluating notebook code."
  (:require [clojure.edn :as edn]
            [clojure.java.io :as io]
            [clojure.string :as str]
            [clojure.test :refer [deftest is testing]]
            [hamming.book :as book]
            [hamming.prob.m01 :as m01]
            [hamming.prob.m02 :as m02]
            [hamming.prob.m03 :as m03]
            [hamming.prob.m04 :as m04]
            [hamming.prob.m05 :as m05]
            [hamming.prob.m06 :as m06]
            [hamming.prob.m07 :as m07]
            [hamming.prob.m08 :as m08]
            [hamming.prob.m09 :as m09]
            [hamming.prob.m10 :as m10]))

(def ^:private chapters
  {"P01" m01/models, "P02" m02/models, "P03" m03/models, "P04" m04/models
   "P05" m05/models, "P06" m06/models, "P07" m07/models, "P08" m08/models
   "P09" m09/models, "P10" m10/models})

(deftest section-inventory
  (let [sections book/sections-index
        groups (mapcat :models sections)
        by-chapter (group-by :chapter sections)]
    (is (= 103 (count sections) (count (set (map :key sections))) (count (set (map :slug sections)))))
    (is (= 255 (count groups) (count (set (map :key groups)))))
    (is (= {"section" 103 "example" 148 "aside" 4} (frequencies (map :kind groups))))
    (is (= 1194 (reduce + (map :equations sections))))
    (is (= (set (keys chapters)) (set (keys by-chapter))))
    (doseq [[chapter models] chapters]
      (testing chapter
        (is (= (set (keys models)) (set (map :key (mapcat :models (by-chapter chapter))))))))
    (doseq [{:keys [key title slug chapter models]} sections]
      (testing key
        (let [[ch part] (str/split key #"\.")
              suffix (if-let [n (parse-long part)] (format "%02d" n) (str/lower-case part))
              examples (filter #(= "example" (:kind %)) models)]
          (is (= chapter (format "P%02d" (parse-long ch))))
          (is (= slug (str (str/lower-case chapter) "s" suffix)))
          (is (= {:key key :kind "section" :title title} (first models)))
          (is (= (map #(str key "-" (inc %)) (range (count examples))) (map :key examples)))
          (doseq [g models :when (= "aside" (:kind g))]
            (is (= (str key "-side") (:key g)))))))))

(defn- notebook-forms [path]
  (let [source (slurp path :encoding "UTF-8")]
    (binding [*read-eval* false]
      (read-string (str "[" (str/replace source "::clerk/" ":nextjournal.clerk/") "\n]")))))

(defn- check-material [{:keys [slug models key]} calls]
  (let [path (io/file "local-books" "sections" (str slug ".edn"))
        parts (edn/read-string (slurp path :encoding "UTF-8"))
        formulas (filter #(= "eq" (:type %)) parts)
        scopes (conj (set (map :key models)) (str key "-practice"))]
    ;; Compare identifiers only, so assertion reports never print manuscript HTML.
    (is (true? (vector? parts)))
    (is (= (map :type parts) (map (comp {'p/prose "text" 'p/equation "eq"} first) calls)))
    (is (true? (every? #(and (string? (:html %)) (not (str/blank? (:html %)))) parts)))
    (is (true? (every? #(= (if (= "eq" (:type %)) 1 0)
                           (count (re-seq #"<math\b[^>]*\bdisplay=\"block\"" (:html %)))) parts)))
    (is (= (range 1 (inc (count formulas))) (map :number formulas)))
    (doseq [[scope xs] (group-by :scope formulas)]
      (is (contains? scopes scope))
      (is (= (range 1 (inc (count xs))) (map :ordinal xs))))))

(defn- check-viewers [forms models]
  (let [calls #(filter (fn [form] (= % (first form))) forms)
        ids (map :key models)
        syncs (calls 'defonce)
        parameters (calls 'p/parameters)
        graphs (calls 'p/graph)
        steps (calls 'p/calculation)
        results (filter #(= 'p/solve (first (nth % 2))) (calls 'def))]
    (is (= ids (map #(nth % 2) parameters) (map second graphs) (map second steps)))
    (is (= (count ids) (count syncs) (count results) (count (set (map second syncs)))
           (count (set (map second results)))))
    (doseq [[id atom-form param result graph step] (map vector ids syncs parameters results graphs steps)]
      (testing id
        (let [state (second atom-form) model (list 'm/models id)]
          (is (:nextjournal.clerk/sync (meta atom-form)))
          (is (= (list 'atom (list 'p/initial model)) (nth atom-form 2)))
          (is (= (list 'p/parameters (list 'var state) id model) param))
          (is (= (list 'p/solve model (list 'clojure.core/deref state)) (nth result 2)))
          (is (= (second result) (nth graph 2) (nth step 2))))))))

(deftest section-notebooks
  ;; The public checkout has no local-books/sections. If the book is installed,
  ;; also catch missing sections and off-by-one references into the private EDN.
  (let [installed? (some #(str/ends-with? (.getName %) ".edn")
                         (.listFiles (io/file "local-books" "sections")))]
    (doseq [{:keys [key slug chapter equations models] :as section} book/sections-index]
      (testing key
        (let [path (book/section-path slug)]
          (is (= (str "notebooks/probability/" slug ".clj") path))
          (is (.isFile (io/file path)))
          (let [forms (filter seq? (notebook-forms path))
                calls (filter #(#{'p/prose 'p/equation} (first %)) forms)
                imports (tree-seq coll? seq (first forms))]
            (is (= (symbol (str "probability." slug)) (second (first forms))))
            (is (some #{[(symbol (str "hamming.prob.m" (subs chapter 1))) :as 'm]} imports))
            (is (some #{(list 'def 'material (list 'p/material key))} forms))
            (is (= equations (count (filter #(= 'p/equation (first %)) calls))))
            (is (every? #(= 'material (second %)) calls))
            (is (= (range (count calls)) (map #(nth % 2) calls)))
            (check-viewers forms models)
            (when installed? (check-material section calls))))))))

(defn- finite-output? [v]
  (cond
    (number? v) (Double/isFinite (double v))
    (string? v) (not (re-find #"NaN|Infinity|##-?Inf" v))
    (map? v) (every? finite-output? (vals v))
    (sequential? v) (every? finite-output? v)
    :else true))

(defn- sample-inputs [params]
  (let [column (fn [i] (mapv #(nth % i) params))
        initial (column 4)]
    (distinct (concat [initial (mapv double initial) (column 1) (column 2)]
                      (for [i (range (count params)) j [1 2]]
                        (assoc initial i (nth (nth params i) j)))))))

(deftest interactive-models
  (doseq [[chapter models] (sort chapters)
          [id {:keys [title hint params run]}] (sort models)]
    (testing (str chapter " " id)
      (is (and (not (str/blank? title)) (not (str/blank? hint))))
      (is (<= 1 (count params) 4))
      (doseq [[label lo hi step start] params]
        (is (and (not (str/blank? label)) (< lo hi) (pos? step) (<= lo start hi))))
      (doseq [inputs (sample-inputs params)]
        (testing (pr-str inputs)
          (let [{:keys [metrics steps] :as output} (run inputs)
                graph (select-keys output [:bars :lines :grid :svg])]
            (is (<= 2 (count metrics) 4))
            (is (<= 2 (count steps) 5))
            (is (= 1 (count graph)))
            (is (boolean (seq (first (vals graph)))))
            (is (true? (finite-output? output)))))))))

