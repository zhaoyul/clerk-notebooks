^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns p02
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "P02")

;; # 02 · 一些数学工具
;;
;; **Some Mathematical Tools**

(p/contents "P02")

;; ## 章末实验
;;
;; **一批零件平均有两件不合格, 能否据此估算整批退回率?**
;;
;; 本章把排列组合、伯努利试验、均值、方差与生成函数连到一起. Hamming 用零件检验讨论计数分布. 退回一批货涉及一整段可能的计数, 单看期望值会遗漏门槛附近的概率质量.



;; ## 从单件概率到批次风险
;;
;; 每件独立抽检, 不合格率 p 固定. 本实验把一次不合格记为一次命中, 累计不合格件数 X. 设达到 k 件就退回, 用橙色标出这部分柱. 同批零件若有共同工艺偏差, 独立模型可能低估尾部风险.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [20 10 3]))

(v/controls #'!inputs "P02")

(v/plot #'!inputs "P02")

(v/metrics #'!inputs "P02")

;; 对照把样本量翻倍, 同时将单件不合格率减半. 均值仍为 2, 观察方差和橙色柱的总和. 再把门槛拖过样本量, 检查结果是否为零.

;; ## 推导与计算

(clerk/tex "G(z)=(1-p+pz)^n,\\quad P(X\\ge k)=\\sum_{j=k}^{n}[z^j]G(z)")

;; 单件用常数项表示合格, 一次项表示不合格. 独立使生成函数相乘, z 的次数记录不合格总数. 从零件全合格的概率开始, 用相邻两项之比递推, 可以避开大阶乘.

^{::clerk/visibility {:code :show :result :show}}
(let [[n pct k] @!inputs
      p (/ pct 100.0) q (- 1.0 p)
      pmf (reductions (fn [v j] (* v (/ (- n j) (inc j)) (/ p q)))
                      (Math/pow q n) (range n))]
  {:mean (* n p) :variance (* n p q)
   :return-rate (reduce + 0.0 (drop (long k) pmf))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "P02")

(v/journal "P02")

(v/pair "P02")

(v/nav "P02")
