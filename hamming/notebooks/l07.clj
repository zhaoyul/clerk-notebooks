^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l07
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L07")

;; # 07 · 计算机应用的边界 · AI II
;;
;; 《学习的艺术》 · 第 7 章 · 计算机应用的局限—AI–II
;;
;; **不画辅助线, 怎样证明等腰三角形的两个底角相等?**
;;
;; 一道常见几何题交给证明程序, 它把三角形 ABC 和顶点顺序倒过来的 CBA 放在一起比较. 两腰相等, 底边共用, 三边对应相等就推出两个底角相等. 这个出乎设计者预料的证明, 让汉明追问, 搜索顺序对我们所说的独创性有多大影响?

(l/contents "L07")

;; ## 把同一个三角形读两遍
;;
;; 把 A 和 C 固定在底边两端, 中点为原点, 让顶点 B 可以左右移动. 图上同时量出两个底角, 试着让翻转前后的对应关系失效. 数值测量帮助找到关键条件, 对所有等腰三角形的证明仍靠三边对应.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [0 10]))

(v/controls #'!inputs "L07")

(v/plot #'!inputs "L07")

(v/metrics #'!inputs "L07")

;; 保持偏移为 0, 改高度观察两角如何一起变化. 切换对照让 B 右移, 再把偏移改成相反数. 两个角的读数会交换, 角差的绝对值保持不变.

;; ## 推导与计算

(clerk/tex "\\angle A=\\arctan\\frac{h}{10+u},\\qquad \\angle C=\\arctan\\frac{h}{10-u}")

;; 取 A 在 −10, C 在 10. 从 B 向底边垂直投影, 两段水平距离分别为 10+u 和 10−u. 用高度除以水平距离得到正切值. 反正切换算为度, 可以检验顶点交换后的角度差.

^{::clerk/visibility {:code :show :result :show}}
(let [[u h] @!inputs
      angle (fn [x] (Math/toDegrees
                      (Math/atan2 (double h) (double x))))
      a (angle (+ 10 u))
      c (angle (- 10 u))]
  {:A a :C c :gap (Math/abs (double (- a c)))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L07")

(v/journal "L07")

(v/pair "L07")

(v/nav "L07")
