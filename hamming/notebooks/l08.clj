^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l08
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L08")

;; # 08 · 计算机应用的边界 · AI III
;;
;; 《学习的艺术》 · 第 8 章 · 计算机应用的局限—AI–III
;;
;; **如果有人声称机器能替你审查证明, 看到什么结果你才会改变判断?**
;;
;; 汉明建议读者把关于机器思考的争论分成两场. 先替反方提出最有力的理由, 想清楚什么证据会让自己改口. 然后回到熟悉的领域, 讨论人和机器将怎样分工. 只列举已经实现的应用, 就会漏掉真正需要自己作出的选择.

(l/contents "L08")

;; ## 给自己的立场设置反例
;;
;; 接着上一章, 假想 100 份证明里 80 份正确, 20 份错误. 系统放行其中一部分, 余下交给能准确复核的人. 每次复核算 1 单位, 每份误放按代价 λ 计. 这是一道自拟的协作决策题, 只衡量这批任务的代价.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [60 2 10]))

(v/controls #'!inputs "L08")

(v/plot #'!inputs "L08")

(v/metrics #'!inputs "L08")

;; 切换对照, 机器的判断一份也没变, 代价却越过了人工基线. 试着为双方各写一句主张, 明确究竟是哪项假设使你改变了选择.

;; ## 推导与计算

(clerk/tex "R=100-c-e,\\qquad J=R+\\lambda e,\\qquad J<100\\iff c>(\\lambda-1)e")

;; 从 100 份里扣掉正确放行的 c 份和错误放行的 e 份, 得人工复核量 R. 总代价 J 加回误放损失. 对照基准是每份都由人核查, 固定花费 100 单位.

^{::clerk/visibility {:code :show :result :show}}
(let [[c e penalty] @!inputs
      review (- 100 c e)
      cost (+ review (* penalty e))]
  {:reviews review :cost cost :saving (- 100 cost)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L08")

(v/journal "L08")

(v/pair "L08")

(v/nav "L08")
