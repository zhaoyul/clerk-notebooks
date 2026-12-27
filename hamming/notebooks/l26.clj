^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l26
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L26")

;; # 26 · 专家
;;
;; 《学习的艺术》 · 第 26 章 · 专家
;;
;; **水柱只能升到十米左右, 这句话暗中规定了什么?**
;;
;; Hamming 讲了一则提水装置的轶事. 评审人熟悉普通吸水管的高度极限, 看到更高的提水主张便先判为不可能. 他描述的装置却利用了压力波动与阀门. 故事最后的提醒也指向专家自己, 使用一个熟练的结论前, 先把它依赖的条件写出来.

(l/contents "L26")

;; ## 给水柱的边界条件加一个旋钮
;;
;; 这里把动态装置放在一旁, 改用能直接复算的静水柱. 先给定外界气压与柱顶绝对压力, 再允许在下端液面额外加压. 假定水密度恒定, 忽略汽化, 流动和损失. 数值用于核查假设.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [101 5 0]))

(v/controls #'!inputs "L26")

(v/plot #'!inputs "L26")

(v/metrics #'!inputs "L26")

;; 左柱保持下端与大气连通, 右柱允许另加压力. 切到对照后检查高度差. 再同时改变气压与顶部压力, 找出决定这段差值的唯一旋钮.

;; ## 推导与计算

(clerk/tex "h=\\frac{(p_{\\rm atm}+p_{\\rm add}-p_{\\rm top})\\,1000}{\\rho g},\\qquad \\rho=1000\\,\\mathrm{kg/m^3}")

;; 截面积相同的两端, 压力差乘以面积等于水柱重量. 约去面积, 把千帕换成帕, 再代入重力加速度 9.81 m/s². 柱顶读数和外界气压都从绝对真空起算.

^{::clerk/visibility {:code :show :result :show}}
(let [[atm top extra] @!inputs
      base (/ (- atm top) 9.81)
      lift (/ extra 9.81)]
  {:base-m base :gain-m lift :height-m (+ base lift)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L26")

(v/journal "L26")

(v/pair "L26")

(v/nav "L26")
