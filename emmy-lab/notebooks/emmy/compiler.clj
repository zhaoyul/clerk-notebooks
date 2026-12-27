^{:nextjournal.clerk/visibility {:code :hide :result :hide}}
(ns emmy.compiler
  "用同一个函数比较符号表达式和两种编译结果."
  (:require [emmy.lab :as lab]
            [emmy.env :as e]
            [emmy.expression.compile :as xc]
            [emmy.multiviewer :as mv]
            [nextjournal.clerk :as clerk]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

^{::clerk/visibility {:result :show}}
(clerk/md "# 从符号函数到数值代码

运行 `(nextjournal.clerk/show! \"notebooks/emmy/compiler.clj\")`.
设角度随时间按平方增长. 观察同一个角度怎样同时进入正弦和余弦.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["JavaScript" {:id :compiler :view 0 :x 1.25}]
   ["Clojure" {:id :compiler :view 1 :x 1.25}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

^{::clerk/visibility {:code :show}}
(defn signal
  "计算相位为 t² 的两个分量之和."
  [t]
  (let [phase (e/square t)]
    (e/+ (e/sin phase) (e/cos phase))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer mv/multiviewer ((e/D signal) 't))

^{::clerk/visibility {:result :show}}
(clerk/md "## 哪些计算只做了一次?

对信号求导, 再编译导数. 在下面两段代码里找出保存平方项的局部变量.
两个三角函数复用它, 这就是公共子表达式消除 (CSE).")

(def slope (e/D signal))

^{::clerk/visibility {:code :show :result :show}}
(clerk/code (pr-str (xc/compile-fn slope 1 {:mode :clj})))

^{::clerk/visibility {:code :show :result :show}}
(let [[arg body] (xc/compile-fn slope 1 {:mode :js})]
  (clerk/code (str "function slope(" arg ") {\n" body "\n}")))

^{::clerk/visibility {:result :show}}
(clerk/md "## 数值核对

用链式法则手算导数, 再与 JVM 上的编译结果比较. 表中最后一列是绝对误差.")

^{::clerk/visibility {:code :show}}
(def compiled-slope (xc/compile-fn slope 1 {:mode :native}))

^{::clerk/visibility {:code :show :result :show}}
(clerk/table
 (into [["t" "手算导数" "编译结果" "绝对误差"]]
       (for [t [(:x @!scene 1.25) -2.0 -0.5 0.0 0.5 2.0]
             :let [phase (* t t)
                   expected (* 2 t (- (Math/cos phase) (Math/sin phase)))
                   actual (compiled-slope t)]]
         [t expected actual (Math/abs (double (- expected actual)))])))
