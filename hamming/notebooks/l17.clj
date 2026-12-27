^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l17
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L17")

;; # 17 · 数字滤波器 IV
;;
;; 《学习的艺术》 · 第 17 章 · 数字滤波器—IV
;;
;; **每次都朝正确方向调水温, 为什么反而会忽冷忽热?**
;;
;; Hamming 出差时常住同一间旅馆客房. 早晨打开淋浴, 他嫌水冷, 一次次拧大热水阀. 等水温刚好, 之前多开的热水才陆续到达, 逼得他又得躲开. 这段经历把递归系统的关键说得很直观, 此刻的动作可能在纠正好几步以前的误差.

(l/contents "L17")

;; ## 让旧读数进入反馈回路
;;
;; 用离散误差 e 表示温度离目标的偏差, 初始和此前各步都取 1. 每次按 d 步前的误差乘以增益 g 来修正. 作为对照, 同时画出立即看到结果时的轨迹. 这里忽略阀门限位和真实水流, 只观察线性反馈的稳定性.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [85 0]))

(v/controls #'!inputs "L17")

(v/plot #'!inputs "L17")

(v/metrics #'!inputs "L17")

;; 切到延迟两步的对照, 先看第 3 步是否越过零线, 再看后面各峰在放大还是缩小. 保持延迟, 把修正比例降到 30%, 观察振荡能否衰减.

;; ## 推导与计算

(clerk/tex "e_{n+1}=e_n-g e_{n-d},\\qquad e_k=1\\ (k\\leq 0)")

;; 没有延迟时, 每一步只剩上次误差的 1−g 倍. 延迟两步时, 本次和随后两次修正最初都依据 1 这个旧值. 即使误差已变号, 来不及更新的读数仍把系统推向原方向.

^{::clerk/visibility {:code :show :result :show}}
(let [[pct delay] @!inputs g (/ pct 100.0)
      path (reduce (fn [es i]
                     (conj es (- (peek es) (* g (es (max 0 (- i (long delay))))))))
                   [1.0] (range 20))]
  {:step-3 (path 3) :step-20 (peek path)
   :peak (apply max (map #(Math/abs (double %)) path))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L17")

(v/journal "L17")

(v/pair "L17")

(v/nav "L17")
