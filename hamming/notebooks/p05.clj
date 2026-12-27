^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns p05
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "P05")

;; # 05 · 连续样本空间
;;
;; **Continuous Sample Spaces**

(p/contents "P05")

;; ## 章末实验
;;
;; **在圆里随手画一条弦, 比内接正三角形边更长的概率是多少?**
;;
;; Bertrand 弦悖论让一个看起来明确的问题得到三种答案. 可以沿半径选垂足, 可以在圆周上选端点, 也可以在圆盘内选中点. Hamming 用这个例子提醒读者, 连续样本空间必须连同产生样本的程序一起说明.



;; ## 三种随机弦
;;
;; 设圆半径为 1. 滑块控制判为长弦的临界半长 h 和示例分位数 u. 三个图使用同一分位数, 按各自规则将其变换为弦心距. 弦的方向不影响长度, 所以都画为水平线.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [0.866 0.4]))

(v/controls #'!inputs "P05")

(v/plot #'!inputs "P05")

(v/metrics #'!inputs "P05")

;; 默认 h 取 √3/2 的三位小数近似. 拖动 u, 观察弦逐渐越过虚线的先后顺序. 三个概率只由 h 决定, 单条弦的结果则随 u 改变.

;; ## 推导与计算

(clerk/tex "d=\\sqrt{1-h^2},\\quad P_R=d,\\quad P_\\theta=2\\arcsin(d)/\\pi,\\quad P_A=d^2")

;; 半弦长由勾股定理给出, 长弦对应弦心距小于 d. 半径均匀时直接取长度比, 端点均匀时取角度比, 圆盘均匀时取面积比. h = √3/2 时恰好得到原题.

^{::clerk/visibility {:code :show :result :show}}
(let [[h u] @!inputs
      d (Math/sqrt (- 1.0 (* h h)))
      distances [u (Math/sin (* 0.5 Math/PI u)) (Math/sqrt u)]]
  {:probabilities [d (/ (* 2 (Math/asin d)) Math/PI) (* d d)]
   :long? (mapv #(< % d) distances)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "P05")

(v/journal "P05")

(v/pair "P05")

(v/nav "P05")
