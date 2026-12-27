(ns emmy.formulas
  "公式实验. 用对偶数同时求势能与梯度, 用户输入只允许有限的算术表达式."
  (:require [cljs.reader :as reader]
            [clojure.string :as str]
            [emmy.geometry :as g]))

(defn plus [[x dx] [y dy]] [(+ x y) (+ dx dy)])
(defn minus [[x dx] [y dy]] [(- x y) (- dx dy)])
(defn times [[x dx] [y dy]] [(* x y) (+ (* y dx) (* x dy))])
(defn sine [[x dx]] [(g/sin x) (* dx (g/cos x))])
(defn cosine [[x dx]] [(g/cos x) (- (* dx (g/sin x)))])
(defn square [d] (times d d))
(defn fourth [d] (square (square d)))
(defn negate [d] (minus [0 0] d))
(defn exponential [[x dx]] (let [v (js/Math.exp x)] [v (* dx v)]))

(def presets
  [["双势阱" "(+ (* 0.45 (fourth x)) (* -1.1 (square x)))"]
   ["弹簧" "(fn [x] (* 0.8 (square x)))"]
   ["晶格" "(+ (* 0.3 (square x)) (cos (* 4 x)))"]
   ["非对称" "(+ (* 0.22 (fourth x)) (* -0.65 (square x)) (* 0.5 x))"]])

(defn fail [message] (throw (js/Error. message)))

(defn- compile-tree [form depth]
  (when (> depth 12) (fail "表达式最多允许 12 层."))
  (cond
    (number? form)
    (if (<= (g/abs form) 100) (constantly [form 0]) (fail "常数范围为 −100 到 100."))
    (= form 'x) (fn [x] [x 1])
    (seq? form)
    (let [[op & args] form
          n (count args)
          fs (mapv #(compile-tree % (inc depth)) args)
          binary ({'+ plus '- minus '* times} op)
          unary ({'sin sine 'cos cosine 'square square 'fourth fourth '- negate} op)]
      (cond
        (and unary (= n 1)) (fn [x] (unary ((first fs) x)))
        (and binary (<= 2 n 8)) (fn [x] (reduce (fn [v f] (binary v (f x))) ((first fs) x) (rest fs)))
        :else (fail "请检查运算符和参数个数. 支持 + − * sin cos square fourth.")))
    :else (fail "请使用变量 x, 数值和括号表达式.")))

(defn potential
  "拒绝多条表达式和非数值结果. 不能调用宿主对象或执行任意代码."
  [source]
  (when (or (> (count source) 300)
            (not (re-matches #"[\sa-z0-9.+*()\-]+" (str/replace source #"\[\s*x\s*\]" "x"))))
    (fail "只接受 300 字符以内的算术式."))
  (let [forms (try (reader/read-string (str "[" source "]"))
                   (catch :default _ (fail "括号或数字格式不正确.")))]
    (when (not= 1 (count forms)) (fail "请输入一条表达式."))
    (let [form (first forms)
          body (if (and (seq? form) (= 'fn (first form)))
                 (do
                   (when-not (and (= 3 (count form)) (= '[x] (second form)))
                     (fail "函数请写成 (fn [x] 表达式)."))
                   (nth form 2))
                 form)
          f (compile-tree body 0)]
      (doseq [i (range -60 61)
              :let [[v d] (f (/ i 20))]]
        (when-not (and (< (g/abs v) 1e4) (< (g/abs d) 1e4))
          (fail "势能或梯度过大, 请减小系数.")))
      f)))

(defn derivative [choice x]
  (let [d [x 1]]
    (case choice
      0 (sine (square d))
      1 (times d (cosine d))
      2 (exponential (sine d))
      3 (square (plus (sine d) d)))))

(defn true-value [choice x]
  (case choice 0 (g/sin x) 1 (js/Math.exp x) 2 (js/Math.log (+ 1 x))))

(defn coefficients [choice n]
  (loop [k 0 factorial 1 result []]
    (if (> k n) result
        (recur (inc k) (* factorial (inc k))
               (conj result (case choice
                              0 (/ (nth [0 1 0 -1] (mod k 4)) factorial)
                              1 (/ 1 factorial)
                              2 (if (zero? k) 0 (/ (if (odd? k) 1 -1) k))))))))

(defn poly [cs x] (reduce (fn [a c] (+ (* a x) c)) 0 (rseq cs)))
(defn sup [n] (apply str (map #(get "⁰¹²³⁴⁵⁶⁷⁸⁹" (js/Number %)) (str n))))
(defn subscript [n] (apply str (map #(get "₀₁₂₃₄₅₆₇₈₉" (js/Number %)) (str n))))
(defn factorial [k] (reduce * 1 (range 1 (inc k))))

(defn polynomial [choice n]
  (let [terms (for [[k c] (map-indexed vector (coefficients choice n))
                    :when (not (zero? c))
                    :let [den (if (= choice 2) k (factorial k))]]
                (str (if (neg? c) " − " " + ")
                     (case k 0 "1" 1 "x" (str "x" (sup k)))
                     (when (> den 1) (str "/" den))))]
    (if (seq terms) (str/replace-first (apply str terms) #"^ \+ " "") "0")))

(defn next-row
  "位权 4, 2, 1 分别对应左, 中, 右. 有限网格外为 0."
  [rule row]
  (mapv (fn [i]
          (let [code (+ (* 4 (get row (dec i) 0)) (* 2 (get row i)) (get row (inc i) 0))]
            (bit-and 1 (bit-shift-right rule code))))
        (range (count row))))

(defn rows [rule cells generations]
  (vec (take generations (iterate #(next-row rule %) cells))))
