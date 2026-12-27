^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns p01
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "P01")

;; # 01 · 概率
;;
;; **Probability**

(p/contents "P01")

;; ## 章末实验
;;
;; **两颗骰子中至少有一颗是偶数, 点数和为 8 的概率是多少?**
;;
;; Hamming 在一章中并列讨论单次事件、对称性、独立性和条件概率. 例 1.8-2 只增加了一条线索, 两颗骰子中至少有一颗为偶数. 一旦知道这个条件, 原本等可能的 36 个格子里有 9 个已不可能出现.



;; ## 有条件的样本空间
;;
;; 给两颗公平且独立的骰子编号, 每个格子代表一个有序对. 用第二个滑块改变筛选条件, 再数出满足点数和的格子. 这里假定观察者总是如实报告这一条件是否成立, 报告规则本身也属于模型.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [8 1]))

(v/controls #'!inputs "P01")

(v/plot #'!inputs "P01")

(v/metrics #'!inputs "P01")

;; 默认的 27 格中有 3 格命中. 切到对照让 36 格全部恢复, 观察分子和分母分别增加多少. 把偶数门槛升到 2, 再选择奇数目标.

;; ## 推导与计算

(clerk/tex "P(S=s\\mid E\\ge k)=\\frac{\\#\\{S=s, E\\ge k\\}}{\\#\\{E\\ge k\\}}")

;; S 表示点数和, E 表示偶数的个数. 先保留 E 不小于 k 的格子, 再沿对角线数出 S 等于 s 的格子. 公平与独立使每格原有的 1/36 权重可以约掉.

^{::clerk/visibility {:code :show :result :show}}
(let [[s k] (mapv long @!inputs)
      sums (for [x (range 1 7) y (range 1 7)
                 :when (>= (count (filter even? [x y])) k)]
             (+ x y))
      hits (count (filter #{s} sums))]
  {:kept (count sums) :hits hits :p (/ (double hits) (count sums))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "P01")

(v/journal "P01")

(v/pair "P01")

(v/nav "P01")
