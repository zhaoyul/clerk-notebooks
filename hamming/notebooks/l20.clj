^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l20
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L20")

;; # 20 · 仿真 III
;;
;; 《学习的艺术》 · 第 20 章 · 仿真—III
;;
;; **放大器的增益估错了 20%, 输出也一定跟着错 20% 吗?**
;;
;; Hamming 质疑一条流行的计算经验, 输入粗糙就必然得到粗糙的结果. 他借 H. S. Black 的负反馈放大器说明, 当环路增益足够大时, 整机放大倍数主要由反馈支路决定. 设计者能主动选择, 究竟哪些元件需要精密制造.

(l/contents "L20")

;; ## 把同一误差放到不同元件上
;;
;; 设放大器开环增益为 A, 反馈比例固定为 0.1. 分别把同一百分比的偏差加在开环增益和反馈比例上, 比较闭环输出相对标称值的变化. 采用静态线性模型, 忽略频率、延迟和饱和, 不在这里判断动态稳定性.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [10 20]))

(v/controls #'!inputs "L20")

(v/plot #'!inputs "L20")

(v/metrics #'!inputs "L20")

;; 观察同一偏差下两条线的符号. 切换对照把标称增益增至 500 倍, 开环增益误差对应的曲线几乎贴住零轴, 反馈支路的偏差仍十分显眼.

;; ## 推导与计算

(clerk/tex "y=A(x-\\beta y),\\qquad G=\\frac{y}{x}=\\frac{A}{1+A\\beta}")

;; 把输入 x 减去输出 y 的一小部分再放大, 移项即得闭环增益 G. 分子分母同除以 A, 便得到 1/(β+1/A). 当 A 很大时, 反馈比例 β 的变化几乎直接决定了分母的变化.

^{::clerk/visibility {:code :show :result :show}}
(let [[a pct] @!inputs factor (+ 1.0 (/ pct 100.0))
      gain (fn [x beta] (/ x (+ 1.0 (* x beta))))
      base (gain a 0.1)
      error (fn [v] (* 100 (- (/ v base) 1.0)))]
  {:gain base :a-error (error (gain (* a factor) 0.1))
   :beta-error (error (gain a (* 0.1 factor)))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L20")

(v/journal "L20")

(v/pair "L20")

(v/nav "L20")
