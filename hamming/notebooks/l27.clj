^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l27
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L27")

;; # 27 · 不可靠的数据
;;
;; 《学习的艺术》 · 第 27 章 · 不可靠数据
;;
;; **月末盘点丝毫不差, 能证明月中的每一笔流水都可信吗?**
;;
;; Hamming 为西部电气分析一批横跨 18 个月的库存记录. 他问过是否会有无货可取却记了出库的情形, 对方说已经补过记录. 直到项目后期, 残留的矛盾才迫使他清理数据并重新计算. 此后他宁肯先花时间查一致性和异常值.

(l/contents "L27")

;; ## 迟到的入库单
;;
;; 模拟一个禁止欠货的库位. 每天固定发出 6 件, 第 3 天开工前到货一次, 系统可能晚几天才记入. 每日先入后出, 从第 0 天的期初余额画到第 10 天. 比较两本账, 识别期末求和会遗漏的异常.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [24 60 0]))

(v/controls #'!inputs "L27")

(v/plot #'!inputs "L27")

(v/metrics #'!inputs "L27")

;; 对照把入账日期推迟四天. 先比较两条线的终点, 再沿着账面库存倒查, 找出第一天不可能的余额. 图中各点按日结算, 连线仅帮助追踪.

;; ## 推导与计算

(clerk/tex "S_t=S_0-6t+Q\\,\\mathbf{1}_{t\\geq 3+d},\\qquad t=0,1,\\ldots,10")

;; 期初余额 S₀ 减去截至第 t 天累计发出的 6t 件. 当天数达到 3 加延迟 d 时, 再一次性计入 Q 件. 让 d 为零就得到按实际到货日计算的参考账.

^{::clerk/visibility {:code :show :result :show}}
(let [[stock qty delay] @!inputs
      balance (fn [t] (+ stock (* -6 t) (if (>= t (+ 3 delay)) qty 0)))
      ledger (map balance (range 11))]
  {:minimum (apply min ledger) :negative-days (count (filter neg? ledger))
   :closing (last ledger)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L27")

(v/journal "L27")

(v/pair "L27")

(v/nav "L27")
