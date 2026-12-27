^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l22
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L22")

;; # 22 · 计算机辅助教学
;;
;; 《学习的艺术》 · 第 22 章 · 计算机辅助教学(CAI)
;;
;; **在微积分课上能马上认出的积分, 换成热力学里的体积符号, 还能认出来吗?**
;;
;; Hamming 到一堂热力学课旁听, 发现学生对黑板上的问题毫无反应. 下一节课到走廊对面, 同一批人看到熟悉的积分记号, 很快就能给出对数形式的答案. 他由此质疑, 如果教学软件始终把概念绑定在同一幅精美的图上, 学生还能认出它的其他面貌吗?

(l/contents "L22")

;; ## 换一个字母, 面积如何变
;;
;; 把相对变化写成体积 V 的积分. 初始体积改变, 终值始终是初值的 r 倍. 图上用等宽的左端矩形近似曲线下面积. 通过改变比例尺与矩形数, 分清哪些变化来自物理量, 哪些来自计算方法.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [2 4 6]))

(v/controls #'!inputs "L22")

(v/plot #'!inputs "L22")

(v/metrics #'!inputs "L22")

;; 切到对照, 留意坐标刻度如何改变, 再看三个数值. 保持倍数不变并增加矩形数, 找出哪一项会稳定地趋近于零.

;; ## 推导与计算

(clerk/tex "\\int_{V_0}^{rV_0}\\frac{dV}{V}=\\int_1^r\\frac{du}{u}=\\ln r,\\qquad u=V/V_0")

;; 令 V 等于初值乘以 u, 分子与分母中的初值约去. 每个矩形的宽度和高度也按相反的比例变化. 曲线单调下降, 所以左端高度给出上界.

^{::clerk/visibility {:code :show :result :show}}
(let [[v r n] @!inputs
      step (/ (* v (dec r)) (double n))
      area (reduce + (for [i (range n)] (/ step (+ v (* i step)))))
      exact (Math/log (double r))]
  {:integral exact :left-sum area :excess (- area exact)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L22")

(v/journal "L22")

(v/pair "L22")

(v/nav "L22")
