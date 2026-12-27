^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l18
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L18")

;; # 18 · 仿真 I
;;
;; 《学习的艺术》 · 第 18 章 · 仿真—I
;;
;; **一个容器最多装 20 升水, 每步都限容和最后才限容会给出相同结果吗?**
;;
;; 一次求解 28 个一阶微分方程的任务中, Hamming 坚持让提出问题的同事和他一起逐步核对程序. 两人读公式时都很有把握, 看到程序里限制数值的位置才发现理解不同. 一个想让限制影响每一步的演化, 另一个把它留到了计算末尾.

(l/contents "L18")

;; ## 让溢出的水从状态里消失
;;
;; 把这个分歧搬到水箱. 空箱先连续进水 6 步, 后连续放水 4 步, 每步放 4 升. 第一种模型满箱后立即溢流, 第二种模型让内部累计量无限增长, 只给显示值加上限. 两者都不允许负水量.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [20 6]))

(v/controls #'!inputs "L18")

(v/plot #'!inputs "L18")

(v/metrics #'!inputs "L18")

;; 默认设置下, 前 6 步的两条线重合. 看第 7 步放水时发生了什么. 切换对照后水箱不再溢出, 两种算法的差别也随之隐藏.

;; ## 推导与计算

(clerk/tex "x_{t+1}=\\min(C,\\max(0,x_t+u_t)),\\qquad y_t=\\min(C,\\max(0,\\sum_{j<t}u_j))")

;; 记容量为 C, 进水时 u 为正, 放水时 u 为 −4. 第一种算法把截断后的 x 交给下一步. 第二种直接对净流入量求和后再截断, 于是超出上限的部分在放水时仍能参与计算.

^{::clerk/visibility {:code :show :result :show}}
(let [[capacity rate] @!inputs
      clamp (fn [v] (min capacity (max 0 v)))
      flows (concat (repeat 6 rate) (repeat 4 -4))
      tank (reduce #(clamp (+ %1 %2)) 0 flows)
      display (clamp (reduce + flows))]
  {:tank tank :display display :gap (- display tank)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L18")

(v/journal "L18")

(v/pair "L18")

(v/nav "L18")
