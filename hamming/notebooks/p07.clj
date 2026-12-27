^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns p07
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "P07")

;; # 07 · 最大熵
;;
;; **Maximum Entropy**

(p/contents "P07")

;; ## 章末实验
;;
;; **只知道骰子点数的平均值是 4.5, 应该给六个面分配多大的概率?**
;;
;; 在 Jaynes 的六点例子中, Hamming 从一条有限的信息出发. 骰子的期望点数是 4.5, 比公平骰子的 3.5 高. 这条约束仍允许很多不同的分布. 最大熵原则提供了在这些分布之间作选择的一种依据.



;; ## 从均值反求分布
;;
;; 固定点数范围为 1 到 m, 约束期望为 μ. 绿色柱给出最大熵解, 橙色柱只把质量放在最小和最大点数上, 二者都满足约束. 比较它们的熵, 体会相同均值可以对应很不同的分布.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [4.5 6]))

(v/controls #'!inputs "P07")

(v/plot #'!inputs "P07")

(v/metrics #'!inputs "P07")

;; 恢复原题后观察绿色柱向大点数倾斜. 点击对照令均值为 3.5, 这时 λ 回到零. 将面数增加到 8, 再将期望调到 4.5 检查同样的现象.

;; ## 推导与计算

(clerk/tex "p_i=\\frac{e^{\\lambda i}}{\\sum_{j=1}^{m}e^{\\lambda j}},\\qquad \\sum_i i p_i=\\mu")

;; 对归一化与均值约束引入乘子, 熵的一阶条件给出指数形式. 均值对 λ 的导数等于方差, 严格为正, 所以可二分查找. 熵用以 2 为底的对数, 单位为 bit.

^{::clerk/visibility {:code :show :result :show}}
(let [[target m] @!inputs xs (range 1 (inc (long m)))
      probs (fn [t] (let [w (mapv #(Math/exp (* t %)) xs)]
                      (mapv #(/ % (reduce + w)) w)))
      mean (fn [t] (reduce + (map * xs (probs t))))
      t (loop [a -12.0 b 12.0 i 0]
          (let [c (/ (+ a b) 2)]
            (cond (= i 52) c (< (mean c) target) (recur c b (inc i))
                  :else (recur a c (inc i)))))]
  {:lambda t :mean (mean t) :p (probs t)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "P07")

(v/journal "P07")

(v/pair "P07")

(v/nav "P07")
