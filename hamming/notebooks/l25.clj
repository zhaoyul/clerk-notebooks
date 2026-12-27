^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l25
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L25")

;; # 25 · 创造力
;;
;; 《学习的艺术》 · 第 25 章 · 创造力
;;
;; **几乎可以保证此前没人做过的计算, 为什么可能毫无研究价值?**
;;
;; 有人对 Hamming 说, 想用电脑做一件前人从未做过的事. 他随口建议把两个随机的十位数相乘. 对方并不满意, 这恰好暴露出问题里漏掉的要求. 随后他讨论了反复澄清问题, 暂时搁置和重新检验灵感的过程, 其中一次失败也能帮助缩小下一轮搜索范围.

(l/contents "L25")

;; ## 抽到新卡与找到可用方案
;;
;; 设有 M 张不同的方案卡, 其中 K 张满足事先写明的验收条件. 每次独立等概率抽一张再放回. 用这个反例区分罕见和有用. 真实创作会吸取前次经验, 这个抽样模型只刻画盲目尝试.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [200 5 80]))

(v/controls #'!inputs "L25")

(v/plot #'!inputs "L25")

(v/metrics #'!inputs "L25")

;; 对照只增加未达标的候选卡. 观察曲线最右端, 分别读出最后一次抽到新卡的概率和到此为止至少一次达标的概率. 它们可以同时很高, 也可以反向变化.

;; ## 推导与计算

(clerk/tex "P(\\text{new at }n)=(1-1/M)^{n-1},\\quad P(\\text{hit by }n)=1-(1-K/M)^n")

;; 固定第 n 次抽到的卡, 前面每次都要避开它, 得到当次见新卡的概率. 再算连续 n 次都没有达标的概率, 用 1 减去它就得到累计至少一次达标的概率.

^{::clerk/visibility {:code :show :result :show}}
(let [[m k n] @!inputs
      fresh (Math/pow (- 1.0 (/ 1.0 m)) (double (dec n)))
      hit (- 1.0 (Math/pow (- 1.0 (/ (double k) m)) (double n)))]
  {:new-pct (* 100 fresh) :success-pct (* 100 hit)
   :expected-distinct (* m (- 1.0 (Math/pow (- 1.0 (/ 1.0 m)) (double n))))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L25")

(v/journal "L25")

(v/pair "L25")

(v/nav "L25")
