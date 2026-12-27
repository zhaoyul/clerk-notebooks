^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns p03
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "P03")

;; # 03 · 求解问题的方法
;;
;; **Methods for Solving Problems**

(p/contents "P03")

;; ## 章末实验
;;
;; **三个人在三层楼下电梯, 恰好每层下一人的概率有多大?**
;;
;; Hamming 用同一道电梯题串起五种方法, 从列出完整样本空间, 到逐步追踪、递推和引入随机变量. 到本章后面, 他又回头追问, 如果乘客选择楼层的概率不等, 答案有多稳健?



;; ## 电梯里的占位问题
;;
;; 先只改变人数 n 和可选楼层数 m, 每人独立且均匀选择一层. 每加一人, 比较楼层互异与至少两人同层两件互补事件. 如果有人结伴下楼, 这张图的相乘规则就需要改写.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [3 3]))

(v/controls #'!inputs "P03")

(v/plot #'!inputs "P03")

(v/metrics #'!inputs "P03")

;; 先检验书中的三人三层, 互异概率为 6/27. 再让人数超过层数, 互异曲线会贴地. 此时预计停靠楼层数仍可能小于总层数.

;; ## 推导与计算

(clerk/tex "P_n=\\prod_{i=0}^{n-1}\\max(0,1-i/m),\\quad E[D]=m[1-(1-1/m)^n]")

;; 已有 i 人选了不同楼层时, 下一人还有 m−i 种不冲突选择. 将条件概率连乘得到 Pₙ. 而一层楼无人选择的概率是 (1−1/m)ⁿ, 对各层的占用指示量求和得到停靠数 D 的期望.

^{::clerk/visibility {:code :show :result :show}}
(let [[n m] @!inputs
      unique (reduce * 1.0 (for [i (range n)]
                             (max 0.0 (- 1.0 (/ i (double m))))))]
  {:distinct unique :collision (- 1.0 unique)
   :stops (* m (- 1.0 (Math/pow (- 1.0 (/ 1.0 m)) n)))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "P03")

(v/journal "P03")

(v/pair "P03")

(v/nav "P03")
