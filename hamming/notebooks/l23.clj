^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l23
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L23")

;; # 23 · 数学
;;
;; 《学习的艺术》 · 第 23 章 · 数学
;;
;; **一个三角形已经有两个直角, 第三个角还可以有多大?**
;;
;; Hamming 把数学本身从日常工作的背景移到前台. 他比较了把定理视作发现和把证明视作形式操作的不同立场, 并用非欧几何提醒读者, 连看似天经地义的平行线规则也可以重新审视. 工程师使用一套符号时, 还要说清这些符号在所研究的世界中代表什么.

(l/contents "L23")

;; ## 球面上的两个直角
;;
;; 在理想球面上把大圆的短弧当作边. 取北极和赤道上两个经度相差 θ 的点, 两条经线都与赤道正交. 这里用球面几何展示改变模型带来的后果, 图中采用正投影, 请按球面上的夹角读数.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [60 3]))

(v/controls #'!inputs "L23")

(v/plot #'!inputs "L23")

(v/metrics #'!inputs "L23")

;; 在对照组里检查三个角是否全是直角. 再把半径从 3 改到 6, 图中的球保持同样的显示尺寸, 观察面积和半球占比各自怎样变化.

;; ## 推导与计算

(clerk/tex "\\alpha+\\beta+\\gamma=180^\\circ+\\theta,\\qquad A=2\\pi R^2\\frac{\\theta}{360^\\circ}")

;; 两个赤道角各为 90°, 极点角等于经度差 θ. 这个三角形占北半球的比例等于经度差除以整周角. 用半球面积乘这个比例, 就得到曲面面积.

^{::clerk/visibility {:code :show :result :show}}
(let [[theta r] @!inputs
      fraction (/ theta 360.0)]
  {:angle-sum (+ 180 theta)
   :hemisphere-pct (* 100.0 fraction)
   :area (* 2.0 Math/PI r r fraction)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L23")

(v/journal "L23")

(v/pair "L23")

(v/nav "L23")
