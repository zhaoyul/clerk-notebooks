^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l29
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L29")

;; # 29 · 衡量什么, 就会得到什么
;;
;; 《学习的艺术》 · 第 29 章 · 你得到的, 正是你测量的
;;
;; **同一份工程成果, 改一改评分权重, 为什么获胜的团队就换了?**
;;
;; Hamming 先讲到用渔网推断海里最小的鱼, 网眼已经替观察者筛掉了一批样本. 到了软件开发, 他又举出按代码行数考核的例子. 一旦程序员知道多写几行有利于评级, 清理冗余代码就会变得吃亏. 此时量尺还参与塑造了下一批数据.

(l/contents "L29")

;; ## 让考核表选出赢家
;;
;; 比较两种等工时方案. 精简方案新增 200 行并通过 90 项验收, 扩写方案新增 800 行并通过较少项目. 分别以 1000 行和 100 项归一化到百分制, 再按权重混合. 本例只考察激励方向, 不把通过数当作完整价值.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [10 60]))

(v/controls #'!inputs "L29")

(v/plot #'!inputs "L29")

(v/metrics #'!inputs "L29")

;; 每组柱子分别比较行数分, 验收分和综合分. 先固定通过数, 切换对照, 查看哪一组柱子交换了高低. 再调整通过数, 看换位阈值如何移动.

;; ## 推导与计算

(clerk/tex "S_A=20w+90(1-w),\\qquad S_B=80w+b(1-w)")

;; 令 w 为代码行数权重的小数形式, b 为扩写方案通过数. B 比 A 多得 60w 分, 又因通过数较少损失 (90−b)(1−w) 分. 令两项相等就能反推出换位阈值.

^{::clerk/visibility {:code :show :result :show}}
(let [[pct b] @!inputs
      w (/ pct 100.0)
      score (fn [lines tests] (+ (* w lines) (* (- 1.0 w) tests)))]
  {:compact (score 20 90) :verbose (score 80 b)
   :tie-weight-pct (* 100.0 (/ (- 90.0 b) (- 150.0 b)))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L29")

(v/journal "L29")

(v/pair "L29")

(v/nav "L29")
