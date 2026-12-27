^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l10
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L10")

;; # 10 · 编码理论 I
;;
;; 《学习的艺术》 · 第 10 章 · 编码理论—I
;;
;; **一串没有分隔符的 0 和 1, 接收者在什么时刻才可以放心输出一个字母?**
;;
;; 汉明先提醒读者, 莫尔斯通信除了点和划还依靠停顿. 如果去掉分隔符, 不同的符号串就可能留下同一串比特. 他用解码树说明, 只要码字都落在叶子上, 走到叶子就能立即输出, 再从根出发. 唯一可译与即时可译之间还有区别.

(l/contents "L10")

;; ## 逐位追踪解码边界
;;
;; 固定发送 0101101110, 从左向右逐位接收. 方案 0 用 A=0, B=10, C=110, D=111. 方案 1 把 B 缩短为 1, 其余不动. 逐步数出已收部分能被完整切分的方式, 并留意没收完一个码字时的读数.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [6 0]))

(v/controls #'!inputs "L10")

(v/plot #'!inputs "L10")

(v/metrics #'!inputs "L10")

;; 在方案 0 下由第 4 位走到第 6 位, 看切分数如何从 0 恢复成 1. 再切换对照, 找出首次出现两种切分的地方, 并比较收满 10 位时的结果.

;; ## 推导与计算

(clerk/tex "F(0)=1,\\qquad F(k)=\\sum_{w\\in W_k} F(k-|w|)")

;; 令 Wₖ 表示恰好出现在前 k 位末尾的所有码字. 每种切分都以其中一个码字 w 结束, 把去掉 w 后的切分数相加即可. 空串有一种空切分. 计数为 0 可能只是尚未收全.

^{::clerk/visibility {:code :show :result :show}}
(let [[k mode] @!inputs
      words ["0" (if (zero? mode) "10" "1") "110" "111"]
      msg "0101101110"
      step (fn [v i]
             (let [matches (for [w words
                                 :let [j (- i (count w))]
                                 :when (and (>= j 0) (= w (subs msg j i)))]
                             (v j))]
               (conj v (reduce + matches))))
      ways (reduce step [1] (range 1 (inc (int k))))]
  {:received k :parses (peek ways) :max-parses (apply max ways)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L10")

(v/journal "L10")

(v/pair "L10")

(v/nav "L10")
