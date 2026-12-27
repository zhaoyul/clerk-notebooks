^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l16
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L16")

;; # 16 · 数字滤波器 III
;;
;; 《学习的艺术》 · 第 16 章 · 数字滤波器—III
;;
;; **同样的截止频率, 为什么把两端系数压小, 带外波纹会减少, 转折处却变钝?**
;;
;; Hamming 把非递归滤波器的设计过程画成六幅相互对应的图, 从理想响应到无限长系数, 再到截断、加窗并重新求响应. 他问 Kaiser 怎样得到设计公式中的指数, 答案里既有数学也有大量试算. 多个边沿的波纹还会叠加, 算完系数仍要验收.

(l/contents "L16")

;; ## 从有限长系数重建低通响应
;;
;; 把截止频率固定在每个采样间隔 0.2 周, 对称保留 2N+1 个系数, 再乘一个可调余弦窗. 窗参数 100% 对应直接截断, 54% 对应 Hamming 窗. 为看清截断本身造成的增益误差, 这里没有再做直流归一化.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [10 100]))

(v/controls #'!inputs "L16")

(v/plot #'!inputs "L16")

(v/metrics #'!inputs "L16")

;; 先保持 21 个系数, 切换对照观察通带与阻带的波纹. 再逐步增加 N, 比较 0.2 附近的过渡区宽度. 0.3 处的读数只能检验一个频点.

;; ## 推导与计算

(clerk/tex "h_k=\\frac{\\sin(0.4\\pi k)}{\\pi k}\\left[a+(1-a)\\cos\\frac{\\pi k}{N}\\right],\\quad h_0=0.4")

;; 矩形通带的傅里叶系数是前面的正弦比值, 中括号是窗, a 取滑块比例. 系数左右对称, 负下标和正下标配成两倍余弦项. 图上给出带符号的零相位响应, 负数代表相位反转.

^{::clerk/visibility {:code :show :result :show}}
(let [[n pct] @!inputs a (/ pct 100.0) pi Math/PI
      h (fn [k] (* (/ (Math/sin (* 0.4 pi k)) (* pi k))
                   (+ a (* (- 1 a) (Math/cos (/ (* pi k) n))))))
      gain (fn [f] (+ 0.4 (* 2 (reduce + (for [k (range 1 (inc n))]
                       (* (h k) (Math/cos (* 2 pi f k))))))))]
  {:taps (inc (* 2 n)) :dc (gain 0) :at-0.3 (gain 0.3)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L16")

(v/journal "L16")

(v/pair "L16")

(v/nav "L16")
