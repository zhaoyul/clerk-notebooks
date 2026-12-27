(ns hamming.learn-test
  "Validate the 30 Learning to Learn chapters without a running Clerk, browser or private book."
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.string :as str]))

(def ^:dynamic *chapters* (range 1 31))

(defn- title? [s] (and (string? s) (not (str/blank? s))))
(defn- finite-num? [x] (and (number? x) (Double/isFinite (double x))))
(defn- finite-result? [x]
  (cond (number? x) (finite-num? x)
        (map? x) (every? finite-result? (vals x))
        (sequential? x) (every? finite-result? x)
        (string? x) (not (re-find #"\b(?:NaN|Infinity)\b" x))
        :else true))
(defn- pair? [x] (and (sequential? x) (= 2 (count x))))
(defn- matrix? [rows]
  (and (sequential? rows) (seq rows)
       (every? #(and (sequential? %) (seq %)) rows)
       (apply = (map count rows))))
(defn- chart-ok? [{:keys [lines bars grid cells svg] :as result}]
  (and (= 1 (count (select-keys result [:bars :lines :svg :grid])))
       (cond
         lines (and (<= 1 (count lines) 4)
                    (every? (fn [[label xy]]
                              (and (title? label) (seq xy)
                                   (every? #(and (pair? %) (every? finite-num? %)) xy))) lines))
         bars (and (matrix? bars) (<= 2 (count (first bars)) 5)
                   (every? #(and (some? (first %)) (every? finite-num? (rest %))) bars))
         grid (and (matrix? grid) (every? #(every? (fn [n] (and (integer? n) (<= 0 n 4))) %) grid)
                   (or (nil? cells) (and (matrix? cells) (= (map count grid) (map count cells)))))
         svg (and (title? svg) (str/includes? svg "<") (not (re-find #"(?i)<(?:script|iframe)\b" svg)))
         :else false)))
(defn- check-render-data [model input result]
  (is (map? result))
  (is (true? (finite-result? result)))
  (is (<= 2 (count (:steps result))))
  (is (every? #(and (pair? %) (every? title? %)) (:steps result)))
  (if (= :scenario (:kind model))
    (let [idx (long (first input)) [name action effect why] (get (:choices model) idx)]
      (is (= idx (:selected result)))
      (is (= [name action] [(:choice result) (:action result)]))
      (is (= [effect why] (mapv second (:steps result))))
      (is (= (count (:choices model)) (count (:alternatives result)))))
    (do (is (<= 2 (count (:metrics result))))
        (is (every? (fn [[label value]]
                      (and (title? label) (or (finite-num? value) (title? value)))) (:metrics result)))
        (is (true? (boolean (chart-ok? result))) (str (:title model) " at " input)))))
(defn- check-slider [[label lo hi step init]]
  (is (title? label))
  (is (every? finite-num? [lo hi step init]))
  (is (and (< lo hi) (<= lo init hi) (pos? step)))
  (let [count-steps (/ (- init lo) (double step))]
    (is (< (abs (- count-steps (Math/rint count-steps))) 1e-6) label)))
(defn- check-model [chapter {:keys [after title hint kind params choices run] :as model}]
  (testing (str chapter " block " after " " title)
    (is (and (pos-int? after) (title? title) (title? hint)))
    (is (#{:lab :scenario} kind))
    (is (ifn? run))
    (is (<= 1 (count params) 4))
    (doseq [p params] (check-slider p))
    (when (= kind :scenario)
      (is (title? (:prompt model)))
      (is (< 1 (count choices)))
      (is (every? #(and (= 4 (count %)) (every? title? %)) choices)))
    (let [init (mapv #(nth % 4) params)
          inputs (distinct (concat [init (mapv double init) (mapv second params) (mapv #(nth % 2) params)]
                                   (for [i (range (count params)) j [1 2]]
                                     (assoc init i (get-in params [i j])))
                                   (when (= kind :scenario) (map vector (range (count choices))))))
          results (into {} (for [input inputs]
                             (testing (str "inputs " input)
                               (let [value (run input)]
                                 (check-render-data model input value)
                                 [input value]))))]
      (doseq [[i [label lo hi step]] (map-indexed vector params)]
        ;; Endpoints can be symmetric, or a queue limit can be inactive below capacity.
        ;; Try a legal interior value and both extreme settings of the other controls.
        (let [mid (+ lo (* step (long (Math/floor (/ (- hi lo) (* 2.0 step))))))
              sample (fn [x] (or (results x) (run x)))
              affects? (fn [base]
                         (or (not= (sample (assoc base i lo)) (sample (assoc base i hi)))
                             (not= (sample (assoc base i lo)) (sample (assoc base i mid)))))
              active? (or (not= (sample (assoc init i lo)) (sample init))
                          (some affects? [init (mapv second params) (mapv #(nth % 2) params)]))]
          (when-not active?
            (println "WARN unchanged parameter" chapter after title label))
          (is (true? (boolean active?)) (str "Slider " label)))))))
(defn check-chapter [chapter]
  (let [nsym (symbol (format "hamming.learn.l%02d" chapter))]
    (require nsym)
    (let [sections @(ns-resolve nsym 'sections)
          models @(ns-resolve nsym 'models)]
      (testing (str nsym)
        (is (seq sections))
        (is (seq models))
        (is (= 1 (ffirst sections)))
        (is (every? #(and (pair? %) (pos-int? (first %)) (title? (second %))) sections))
        (is (apply < (map first sections)))
        (is (apply <= (map :after models)))
        (is (= (count models) (count (set (map :after models)))))
        (doseq [[[start name] [end]] (partition 2 1 (conj (vec sections) [Long/MAX_VALUE]))]
          (is (some #(<= start (:after %) (dec end)) models) name))
        (doseq [model models] (check-model chapter model))))))
(deftest learning-chapters
  (doseq [chapter *chapters*] (check-chapter chapter)))
