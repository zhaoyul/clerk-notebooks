^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l12
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L12")

;; # 12 · 纠错码
;;
;; 《学习的艺术》 · 第 12 章 · 纠错码
;;
;; **收到的七位里至多有一位翻转, 只问三个是非问题, 能把它找出来吗?**
;;
;; Hamming 回忆, 他曾靠周末空档在继电器计算机上跑任务, 机器发现错误时却可能白白耗掉整个周末. 一次搭邮车去上班, 他从矩形校验想到三角形, 又想到高维立方体. 直至数清校验结果能区分多少种情况, 才发现原方案还在浪费冗余.

(l/contents "L12")

;; ## 让校验失败的位置说话
;;
;; 用偶校验搭建一个 (7,4) 码. 数据从高位到低位依次放到位置 3, 5, 6, 7. 其余三位分别负责一个重叠的校验组. 把差错位置设为 0 表示正常传输. 整个演示限定为一次最多翻转一位.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [11 6]))

(v/controls #'!inputs "L12")

(v/plot #'!inputs "L12")

(v/metrics #'!inputs "L12")

;; 看第 6 列. 它同时属于权重 2 和 4 的组, 翻转后这两行余数变成 1. 换一条数据, 保持相同的翻转位置, 比较校验结果. 最后切换对照.

;; ## 推导与计算

(clerk/tex "s_j=\\left(\\sum_{i:\\,i_j=1}r_i\\right)\\bmod 2,\\qquad s=s_0+2s_1+4s_2")

;; 把位置 i 写成三位二进制数, 第 j 位为 1 就参加对应的校验. 收到的比特记为 r. 单处翻转恰好破坏覆盖它的那些组, 三个余数便拼出了那一列的地址. 其余一组结果 000 留给无错.

^{::clerk/visibility {:code :show :result :show}}
(let [[m pos] (mapv long @!inputs)
      data (for [[i j] [[3 3] [5 2] [6 1] [7 0]] :when (bit-test m j)] i)
      parity (reduce bit-xor 0 data)
      sent (into (set data) (filter #(pos? (bit-and % parity)) [1 2 4]))
      flip (fn [s i] (cond (zero? i) s (s i) (disj s i) :else (conj s i)))
      rx (flip sent pos)
      syn (reduce bit-xor 0 rx)]
  {:syndrome syn :restored (= sent (flip rx syn))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L12")

(v/journal "L12")

(v/pair "L12")

(v/nav "L12")
