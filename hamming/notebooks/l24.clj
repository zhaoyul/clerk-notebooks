^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l24
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L24")

;; # 24 · 量子力学
;;
;; 《学习的艺术》 · 第 24 章 · 量子力学
;;
;; **单独看两条路径强度相同, 让它们共同到达一个出口, 为什么可能一次也测不到?**
;;
;; Hamming 在介绍波粒二象性时, 把能否算出实验结果和能否用日常语言解释现象分开讨论. 他谈到 Born 如何把复数振幅的模平方与观测概率联系起来. 对一个陌生的理论, 可以先追踪它对读数作出的预言, 再检查直觉在哪一步失效.

(l/contents "L24")

;; ## 两个出口的干涉概率
;;
;; 用理想平衡双路径干涉仪做例子. 每次送入一个量子, 两出口没有损耗. 相位差 φ 控制干涉, 可见度 V 在 0 与 1 之间缩放干涉项. 模型只给出重复实验的概率, 不指定单次事件的结果.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [180 100]))

(v/controls #'!inputs "L24")

(v/plot #'!inputs "L24")

(v/metrics #'!inputs "L24")

;; 跟着竖线把相位从 0° 拖到 180°, 看两条概率曲线如何交换高低. 切换对照后再次扫动相位, 观察两条曲线是否还能分开.

;; ## 推导与计算

(clerk/tex "P_A=\\tfrac12(1+V\\cos\\phi),\\qquad P_B=1-P_A")

;; 完全相干时, A 口的振幅是 (1+exp(iφ))/2. 对它取模平方, 交叉项给出余弦. 可见度从百分数换算为小数后乘在余弦前, B 口概率由归一化得到.

^{::clerk/visibility {:code :show :result :show}}
(let [[deg visibility] @!inputs
      phi (Math/toRadians (double deg))
      v (/ visibility 100.0)
      a (* 50.0 (+ 1.0 (* v (Math/cos phi))))]
  {:a-pct a :b-pct (- 100.0 a) :difference-pp (- (* 2 a) 100.0)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L24")

(v/journal "L24")

(v/pair "L24")

(v/nav "L24")
