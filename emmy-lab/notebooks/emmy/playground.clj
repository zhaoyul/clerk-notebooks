^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.playground
  "改写粒子的势能. 运行 (nextjournal.clerk/show! \"notebooks/emmy/playground.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.env :as e]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 改写粒子的势能

在输入框里修改 V(x), 按运行后观察粒子与相图. 页面支持变量 x、数值、加减乘、sin、cos、square 和 fourth. 也可以写成 `(fn [x] (square x))`, 按 Ctrl 或 Command + Enter 运行. 这里只解释 Clojure 的有限算术子集.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["双势阱" {:id :playground :x0 -1.15 :v0 1.35}]
   ["弹簧" {:id :playground :expression "(* 0.8 (square x))" :x0 -1.15 :v0 1.35}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 用 Emmy 核对默认表达式\n\n默认势阱的质量为 1, 因此负梯度也是加速度. 浏览器通过对偶数传播计算梯度. 在 REPL 里可以用 Emmy 的前向微分核对同一个结果.")

^{::clerk/visibility {:code :show :result :hide}}
(defn potential [x]
  (e/+ (e/* 0.45 (e/expt x 4)) (e/* -1.1 (e/square x))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (e/- ((e/D-forward potential) 'x))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/table
 (into [["x" "势能" "力"]]
       (for [x [-1.15 -0.5 0 0.5 1.15]]
         [x (potential x) (e/- ((e/D-forward potential) x))])))

(clerk/md "## 继续实验\n\n选择晶格, 改变余弦内部乘在 x 前的数字, 数一数新的局部极小值. 势能无下界时质点可能逃逸, 超出绘图区后播放器会暂停.")
