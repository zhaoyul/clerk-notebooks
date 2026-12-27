^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l02
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L02")

;; # 02 · 数字革命的基础
;;
;; 《学习的艺术》 · 第 2 章 · 数字(离散)革命的基础
;;
;; **一条传输链上的每一站都丢掉一点电平, 为什么终点还能收到完整的脉冲?**
;;
;; 汉明估算横跨美国的电话线路, 每隔一段就加一台放大器, 数十次放大的总增益能大得惊人. 但放大器会把上游误差也传给下一站. 在脉冲链路上, 每一站只做一次判断, 再用本站的标准信号源发出一个新脉冲.

(l/contents "L02")

;; ## 放大传输与门限再生
;;
;; 设发送电平是 100, 各站固定产生负偏差, 第 3 站还多受一次干扰. 连续链直接传递扣除偏差后的数值, 再生链每站收到至少 50 就重发 100, 否则发 0. 这是单个脉冲的门限示范, 只考虑向下的偏差.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [6 42]))

(v/controls #'!inputs "L02")

(v/plot #'!inputs "L02")

(v/metrics #'!inputs "L02")

;; 看第 3 站判决前的圆点与虚线的相对位置. 对照只增加 3 个单位干扰, 连续链终点跟着少 3, 再生链却会丢掉整个脉冲.

;; ## 推导与计算

(clerk/tex "A_k=A_{k-1}-e_k,\\qquad D_k=100\\,\\mathbf{1}\\{D_{k-1}-e_k\\geq 50\\}")

;; 平时每站扣 e, 第 3 站扣 e 加额外干扰. 连续链走完 6 站共扣 6e 加额外干扰. 再生链在前两站都能重置, 第 3 站的输入因此只取决于本站扣掉多少.

^{::clerk/visibility {:code :show :result :show}}
(let [[e pulse] @!inputs
      incoming (- 100 e pulse)]
  {:analog (- 100 (* 6 e) pulse)
   :third-input incoming
   :digital (if (>= incoming 50) 100 0)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L02")

(v/journal "L02")

(v/pair "L02")

(v/nav "L02")
