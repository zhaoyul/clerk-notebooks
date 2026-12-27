^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l13
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L13")

;; # 13 · 信息论
;;
;; 《学习的艺术》 · 第 13 章 · 信息论
;;
;; **接收端的 0 和 1 各占一半, 是否意味着链路传来了最多的信息?**
;;
;; Hamming 特意追问 Shannon 的信息量在量什么. 一串按公式生成的数字, 对外行可能每项都出乎意料, 在知道公式的人眼里却可以逐项预测. 他又把同样的追问用在信道编码定理上. 数学上存在好编码, 码长和等待时间仍会限制实际使用.

(l/contents "L13")

;; ## 从接收端的熵里扣除噪声
;;
;; 让二元输入以概率 p 取 1, 每个比特独立地以概率 q 被翻转. 画出输入分布改变时的输出熵和互信息. 同一个输出既带有信源的变化, 也混入了信道的随机性. 这里的容量按每次信道使用计, 不涉及语义.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [25 10]))

(v/controls #'!inputs "L13")

(v/plot #'!inputs "L13")

(v/metrics #'!inputs "L13")

;; 固定翻转概率, 把发送比例从一端拖到另一端, 看选中点到峰顶的距离. 切换对照时输出熵整条线都在 1, 互信息却贴着零线.

;; ## 推导与计算

(clerk/tex "I(X;Y)=h_2(p+q-2pq)-h_2(q),\\quad C=1-h_2(q)")

;; 收到 1 可能是发 1 且没翻转, 也可能是发 0 后翻转. 两项相加得输出概率. 二元熵 h₂ 是按概率加权的负二进制对数之和. 给定输入以后只剩翻转的不确定性, 从输出熵减去它即得互信息.

^{::clerk/visibility {:code :show :result :show}}
(let [[p q] (mapv #(/ % 100.0) @!inputs)
      term (fn [x] (if (zero? x) 0.0 (/ (* (- x) (Math/log x)) (Math/log 2.0))))
      h (fn [x] (+ (term x) (term (- 1.0 x))))
      out (h (+ (* p (- 1 q)) (* (- 1 p) q)))]
  {:output out :mutual (- out (h q)) :capacity (- 1 (h q))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L13")

(v/journal "L13")

(v/pair "L13")

(v/nav "L13")
