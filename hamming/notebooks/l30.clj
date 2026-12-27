^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l30
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L30")

;; # 30 · 你和你的研究
;;
;; 《学习的艺术》 · 第 30 章 · 你和你的研究
;;
;; **同样投入一百个工作日, 为什么有些工作相互抵消, 有些却能沿同一方向积累?**
;;
;; Hamming 常在午餐桌上问同事, 领域里真正重要的问题有哪些, 自己又在做其中哪一个. 他用醉汉的步子说明方向的作用. 各走各的步子会互相抵消, 一个值得长期追问的问题则有机会让不同阶段的努力彼此接续. 这个问题也可以带回工程团队.

(l/contents "L30")

;; ## 方向偏好与长期积累
;;
;; 将比喻缩成一维独立步行. 每一步向前或向后走一个单位, 向前概率固定为 p. 比较平均有向位移和均方根距离, 另画一条无偏基线. 图描述一批随机过程的统计量, 不预测个人成就.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [50 100]))

(v/controls #'!inputs "L30")

(v/plot #'!inputs "L30")

(v/metrics #'!inputs "L30")

;; 默认情况下, 平均有向位移一直为零, 均方根距离仍会增长. 切到对照并拉长步数, 找出均值曲线何时超过无偏基线. 重合的线表示数值相同.

;; ## 推导与计算

(clerk/tex "\\mu=2p-1,\\quad E[S_n]=n\\mu,\\quad \\sqrt{E[S_n^2]}=\\sqrt{n(1-\\mu^2)+n^2\\mu^2}")

;; 单步的平均位移为 μ, 平方恒为 1, 方差因此为 1−μ². 独立步子的方差可以相加, 再加上总位移均值的平方得到二阶矩. 开根后就是均方根距离.

^{::clerk/visibility {:code :show :result :show}}
(let [[pct n] @!inputs
      mu (- (/ pct 50.0) 1.0)
      mean (* n mu)
      variance (* n (- 1.0 (* mu mu)))]
  {:mean mean :rms (Math/sqrt (+ variance (* mean mean)))
   :unbiased-rms (Math/sqrt (double n))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L30")

(v/journal "L30")

(v/pair "L30")

(v/nav "L30")
