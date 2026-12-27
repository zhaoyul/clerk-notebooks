^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l15
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L15")

;; # 15 · 数字滤波器 II
;;
;; 《学习的艺术》 · 第 15 章 · 数字滤波器—II
;;
;; **把方波展开得越来越精细, 跳边附近那一小截凸起为什么还在?**
;;
;; Michelson 用自己制造的模拟装置求傅里叶系数, 再从系数重建曲线时看到了过冲. 多位数学家怀疑仪器出了毛病, Gibbs 却认真研究了问题. Hamming 借这个插曲说明, 在跳变点附近, 有限项求和会留下一个高度颇为稳定的尖峰.

(l/contents "L15")

;; ## 追踪越挤越窄的第一座峰
;;
;; 把在 0 和 1 之间切换的周期方波写成一串奇次正弦. 实线保留前 N 个奇次项, 另一条线对每个谐波乘以可调的 sinc 权重, 模拟 Lanczos 局部平均. 只放大原点附近的一次跳变, 方便比较过冲和边沿宽度.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [5 0]))

(v/controls #'!inputs "L15")

(v/plot #'!inputs "L15")

(v/metrics #'!inputs "L15")

;; 只增加项数, 比较原曲线第一峰的位置和高度. 切换对照, 看加窗后边沿如何变缓. 读数都取原曲线的峰位, 加窗曲线的最大值可能在别处.

;; ## 推导与计算

(clerk/tex "S_N(x)=\\tfrac12+\\tfrac2\\pi\\sum_{j=1}^N\\frac{\\sin((2j-1)x)}{2j-1},\\quad x_* = \\frac{\\pi}{2N}")

;; 原级数的导数正比于一串奇次余弦之和, 即 sin(2Nx) 除以 2sin(x), 故第一处峰值在 x*. 强度 s 按 0 到 1 计, 第 k 次谐波的权重为 sin(u)/u, 其中 u = πsk/(2N), 零点取 1.

^{::clerk/visibility {:code :show :result :show}}
(let [[n pct] @!inputs x (/ Math/PI (* 2 n))
      term (fn [s k] (let [u (* x s k)]
                       (* (/ (Math/sin (* k x)) k)
                          (if (zero? u) 1.0 (/ (Math/sin u) u)))))
      at-peak (fn [s] (+ 0.5 (* (/ 2 Math/PI)
                         (reduce + (map #(term s %) (range 1 (* 2 n) 2))))))]
  {:x x :raw (at-peak 0) :weighted (at-peak (/ pct 100.0))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L15")

(v/journal "L15")

(v/pair "L15")

(v/nav "L15")
