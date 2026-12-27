^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns p09
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "P09")

;; # 09 · 一些极限定理
;;
;; **Some Limit Theorems**

(p/contents "P09")

;; ## 章末实验
;;
;; **二项分布在什么位置最不像一条钟形曲线?**
;;
;; Hamming 先考察对称二项和, 再把正态近似用于偏斜的分布. 这样安排能区分两件事, 样本数变大与分布形状变得对称. 对工程判断来说, 真正重要的往往是指定阈值附近误差有多大.



;; ## 精确概率与局部正态近似
;;
;; 对每个整数 k, 绿色曲线给出恰好 k 次成功的精确概率. 橙线取匹配均值、方差的正态密度在 k 处的高度乘单位宽度. 这是中点近似, 未额外归一化. 误差按所有整数格的最大绝对差报告.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [20 10]))

(v/controls #'!inputs "P09")

(v/plot #'!inputs "P09")

(v/metrics #'!inputs "P09")

;; 先固定 n=20, 仅把 p 从 10% 推到 50%. 再固定 p 增大 n. 最后将概率换成 90%, 检查误差和峰的位置是否按预期发生镜像变化.

;; ## 推导与计算

(clerk/tex "b_k=\\binom{n}{k}p^k(1-p)^{n-k},\\quad g_k=\\frac{e^{-(k-np)^2/(2v)}}{\\sqrt{2\\pi v}},\\quad v=np(1-p)")

;; 用相邻概率比递推出二项分布. 正态近似在相同的整数位置取样, 再逐点比较. 当 np 或 n(1−p) 很小, 分布会挤在边界附近, 此时对称的正态曲线很难拟合.

^{::clerk/visibility {:code :show :result :show}}
(let [[n pct] @!inputs p (/ pct 100.0) q (- 1 p)
      v (* n p q) mu (* n p)
      bs (reductions (fn [b i] (* b (/ (- n i) (inc i)) (/ p q)))
                     (Math/pow q n) (range n))
      g (fn [x] (/ (Math/exp (/ (* -0.5 (- x mu) (- x mu)) v))
                   (Math/sqrt (* 2 Math/PI v))))]
  {:mean mu :variance v :max-error
   (apply max (map-indexed (fn [i b] (abs (- b (g i)))) bs))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "P09")

(v/journal "P09")

(v/pair "P09")

(v/nav "P09")
