^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l21
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L21")

;; # 21 · 光纤通信
;;
;; 《学习的艺术》 · 第 21 章 · 光纤
;;
;; **纤芯已经很透明了, 为什么现场接头仍会决定通信距离?**
;;
;; 曼哈顿地下电话管道快满了. Hamming 听出这句话的分量, 换用更细的光纤可能省去开挖街道的费用. 他自己装过电子套件, 知道接线有多琐碎, 于是一直追问细如发丝的玻璃怎样接续. 直到看到多种接续方案出现, 他才逐渐相信现场施工有望过关.

(l/contents "L21")

;; ## 一条光缆的损耗台阶
;;
;; 把施工问题变成光功率预算. 假定每公里衰减 0.2 dB, 各段等长, 末段可以更短, 全程容许损耗 20 dB. 这些是实验设定. 暂时忽略端口损耗, 色散和放大器, 专看多个小损耗如何累积.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [80 10 10]))

(v/controls #'!inputs "L21")

(v/plot #'!inputs "L21")

(v/metrics #'!inputs "L21")

;; 对照组长度仍是 80 km. 观察橙色的预算线与实际损耗曲线如何相交. 只把单段长度从 4 km 拉回 10 km, 看余量能否重新变正.

;; ## 推导与计算

(clerk/tex "N=\\lceil L/d\\rceil-1,\\quad A=0.2L+N\\ell,\\quad M=20-A")

;; 线路长度 L 除以单段长度 d 后向上取整得到段数. 两段相连只需一个内部接头. 将滑块读数除以 100 得到单个接头损耗 ℓ, 在分贝尺度上直接累加即可算出余量 M.

^{::clerk/visibility {:code :show :result :show}}
(let [[length segment loss] @!inputs
      joints (dec (long (Math/ceil (/ (double length) segment))))
      total (+ (* 0.2 length) (* joints (/ loss 100.0)))]
  {:joints joints :loss-db total :margin-db (- 20.0 total)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L21")

(v/journal "L21")

(v/pair "L21")

(v/nav "L21")
