(ns emmy.models
  "实验室共用的符号模型. 浏览器使用 Emmy 编译的纯数值函数."
  (:require [clojure.string :as str]
            [emmy.env :as e]
            [emmy.expression.compile :as xc]
            [emmy.mechanics.lagrange :as l]))

(defn signal [t]
  (let [u (e/square t)]
    (e/+ (e/sin u) (e/cos u))))

(defn expression-views
  "将同一表达式的中缀式、Clojure 结构和 TeX 一同嵌入离线页面."
  []
  (mapv (fn [expr]
          (let [simple (e/simplify expr)]
            [(e/->infix simple) (pr-str (e/freeze simple))
             (e/->infix expr) (pr-str (e/freeze expr))
             (e/->TeX simple) (e/->TeX expr)]))
        [(e/+ (e/square (e/sin 'x)) (e/square (e/cos 'x)))
         ((e/D (fn [x] (e/* (e/+ x 1) (e/+ x 2)))) 'x)]))

(defn L-double
  "两个单位质量, 两根等长无质量杆, 角度从向下的铅垂线量起."
  [g length]
  (fn [[_ [a b] [u v]]]
    (e/+ (e/* 1/2 (e/square length)
              (e/+ (e/* 2 (e/square u)) (e/square v)
                   (e/* 2 u v (e/cos (e/- a b)))))
         (e/* g length (e/+ (e/* 2 (e/cos a)) (e/cos b))))))

(defn L-torus
  "无重力环面. u 是经度, v 是截面圆上的纬角."
  [R r]
  (fn [[_ [_ v] [du dv]]]
    (e/* 1/2 (e/+ (e/square (e/* (e/+ R (e/* r (e/cos v))) du))
                  (e/square (e/* r dv))))))

(defn ellipsoid
  "把经纬角映射到三轴椭球."
  [a b c]
  (fn [[_ [u v]]]
    (e/up (e/* a (e/cos v) (e/cos u))
          (e/* b (e/cos v) (e/sin u))
          (e/* c (e/sin v)))))

(defn L-ellipsoid
  "用 F->C 同时提升位置和速度, 取 z 为竖直方向."
  [m g a b c]
  (comp (fn [[_ [_ _ z] velocity]]
          (e/- (e/* 1/2 m (e/square velocity)) (e/* m g z)))
        (e/F->C (ellipsoid a b c))))

(defn spring-energy [k length distance]
  (e/* 1/2 k (e/square (e/- distance length))))

(defn potential [a b c x]
  (e/+ (e/* a (e/expt x 4)) (e/* b (e/square x)) (e/* c x)))

(defn L-well [a b c]
  (fn [[_ x v]] (e/- (e/* 1/2 (e/square v)) (potential a b c x))))

(defn knot
  "p 次绕轴, q 次绕截面."
  [p q]
  (fn [t]
    (let [u (e/* p t) v (e/* q t) rho (e/+ 2 (e/* 4/5 (e/cos v)))]
      (e/up (e/* rho (e/cos u)) (e/* rho (e/sin u)) (e/* 4/5 (e/sin v))))))

(defn unit [v] (e// v (e/sqrt (e/dot-product v v))))

(defn ->TNB
  "曲率非零时的单位切向量, 主法向量和副法向量."
  [path]
  (let [T (comp unit (e/D path))
        N (comp unit (e/D T))]
    (fn [t]
      (let [tangent (T t) normal (N t)]
        (e/up tangent normal (e/cross-product tangent normal))))))

(defn- kinematics [L t a b u v]
  (let [s (e/up t (e/up a b) (e/up u v))]
    (e/up ((l/Lagrangian->acceleration L) s)
          ((l/Lagrangian->energy L) s))))

(defn- simple-state [L x v]
  (let [state (e/up 0 x v)]
    (e/up ((l/Lagrangian->acceleration L) state)
          ((l/Lagrangian->energy L) state))))

(def kernels
  {"pendulum" [4 (fn [g length x v] (simple-state (l/L-pendulum g 1 length) x v))]
   "double" [6 (fn [g length a b u v] (kinematics (L-double g length) 0 a b u v))]
   "torus" [6 (fn [R r a b u v] (kinematics (L-torus R r) 0 a b u v))]
   "well" [5 (fn [a b c x v] (simple-state (L-well a b c) x v))]
   "spring" [3 (fn [k length d] ((e/D (partial spring-energy k length)) d))]
   "slope" [1 (e/D signal)]
   "third" [1 ((e/cube e/D) e/tanh)]
   "frame" [3 (fn [p q t]
                (let [curve (knot p q)]
                  (e/up (curve t) ((e/D curve) t) ((e/D (e/D curve)) t))))]})

(defn compile-kernel
  "把参数及状态编译为可嵌入页面的函数. 高阶向量只做公共子表达式消除."
  [id mode]
  (let [[arity f] (get kernels id)]
    (xc/compile-fn f arity {:mode mode :simplify? (not (#{"frame" "double"} id))})))

(defn javascript []
  (str "globalThis.emmyKernels = {\n"
       (str/join ",\n"
                 (for [id (sort (keys kernels))
                       :let [parts (compile-kernel id :js)]]
                   (str id ": function(" (str/join ", " (butlast parts)) ") {\n"
                        (last parts) "\n}")))
       "\n};"))
