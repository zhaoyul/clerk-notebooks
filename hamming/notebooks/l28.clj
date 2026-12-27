^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l28
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L28")

;; # 28 · 系统工程
;;
;; 《学习的艺术》 · 第 28 章 · 系统工程
;;
;; **改进了放大器, 为什么整台微分分析机反而连一个圆也画不闭合?**
;;
;; 验收第二台微分分析机时, Hamming 选了一个解为余弦的方程. 把解和导数分别接到两条坐标轴, 轨迹理应反复闭合. 新机器第一次就失败了. 排查发现, 改进后的放大器让原有接地线路暴露出问题, 加粗接地铜线才解决故障.

(l/contents "L28")

;; ## 让相轨迹连续跑十圈
;;
;; 复现这项验收的思路. 理想轨迹为 (cos t, −sin t), 加入一个假想的幅值漂移, 每转一圈半径乘以同一系数. 这个简化模型用于放大累积误差, 并不推断书中原机器的电路参数.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [2 8]))

(v/controls #'!inputs "L28")

(v/plot #'!inputs "L28")

(v/metrics #'!inputs "L28")

;; 从对照的闭合圆开始, 每圈只加 1% 并逐渐增加圈数. 比较起点与终点. 把变化调成负值, 观察偏差的方向和距离这两个量分别怎样变.

;; ## 推导与计算

(clerk/tex "r(t)=(1+\\delta)^{t/(2\\pi)},\\quad (x,y)=r(t)(\\cos t,-\\sin t)")

;; 将每圈幅值变化百分数换成 δ, 从单位半径起步, n 圈后半径为 (1+δ)ⁿ. 终点和起点落在同一条正半轴上, 闭合误差就是两点之间的距离.

^{::clerk/visibility {:code :show :result :show}}
(let [[pct n] @!inputs
      factor (+ 1.0 (/ pct 100.0))
      radius (Math/pow factor (double n))]
  {:radius radius :gap (abs (- radius 1.0))
   :drift-pct (* 100.0 (- radius 1.0))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L28")

(v/journal "L28")

(v/pair "L28")

(v/nav "L28")
