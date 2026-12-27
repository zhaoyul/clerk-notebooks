^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l01
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L01")

;; # 01 · 导论 · 怎么为未来做准备
;;
;; 《学习的艺术》 · 第 1 章 · 导引
;;
;; **工作 34 年后, 当年学到的技术还能覆盖这个领域的多少?**
;;
;; 汉明刚花功夫补上真空管知识, 在贝尔实验室就用计算帮助开发了晶体管, 亲手推动了旧技术的淘汰. 他把图书馆扩容和实验室人员增长放在一起估算, 问学生, 到自己职业生涯的高峰期, 眼前的知识总量可能翻了几番?

(l/contents "L01")

;; ## 知识增长和技术过时
;;
;; 沿用书中用来心算的两个历史估计, 知识总量每 17 年翻倍, 某批技术知识每 15 年有一半过时. 先故意假设毕业时掌握整个领域, 以后完全不学. 这个极端基准能分开看出两个效应, 不能拿来预测个人能力.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [34 17 15]))

(v/controls #'!inputs "L01")

(v/plot #'!inputs "L01")

(v/metrics #'!inputs "L01")

;; 先看两条曲线为何从同一点分开. 再切换对照, 把半衰期延长到 60 年. 旧知识保留得更多, 覆盖率仍然受领域扩张限制.

;; ## 推导与计算

(clerk/tex "K(t)=2^{t/D},\\quad R(t)=2^{-t/H},\\quad C(t)=\\frac{R(t)}{K(t)}")

;; 设毕业时的总量为 1. 经过 t 年, 总量增长到 K, 其中还管用的旧知识剩下 R. 两者相除得到旧知识的覆盖率 C. D 控制领域扩张, H 控制旧知识失效.

^{::clerk/visibility {:code :show :result :show}}
(let [[t d h] @!inputs
      growth (Math/pow 2.0 (/ (double t) d))
      left (Math/pow 2.0 (/ (- (double t)) h))]
  {:growth growth
   :retained-pct (* 100 left)
   :coverage-pct (/ (* 100 left) growth)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L01")

(v/journal "L01")

(v/pair "L01")

(v/nav "L01")
