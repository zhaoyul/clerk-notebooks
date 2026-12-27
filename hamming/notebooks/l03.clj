^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l03
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L03")

;; # 03 · 计算机史 · 硬件
;;
;; 《学习的艺术》 · 第 3 章 · 计算机史—硬件
;;
;; **只有加法机构, 能连续打印出一整张平方数表吗?**
;;
;; 巴贝奇设计差分机时, 注意到等间距的多项式函数值可以靠一连串加减法算出来. 他还坚持让机器直接印表, 避免算对之后又抄错. 汉明接着讲到, 谢乌茨父子实际造出了可以工作的机器, 其中一台被天文台用于制表.

(l/contents "L03")

;; ## 用加法驱动一台差分机
;;
;; 把差分机简化成三个寄存器, 分别保存当前平方值, 下一步要加的数和固定的二阶差分. 令起点为 0, 步长固定为 h. 先看表中高亮行, 在心里完成一次加法, 再把步数往前推一格.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [1 2]))

(v/controls #'!inputs "L03")

(v/plot #'!inputs "L03")

(v/metrics #'!inputs "L03")

;; 默认的差分列恰好是一串奇数. 切换对照, 步数没变, 步长变成 3, 观察平方值和两列差分分别放大了多少倍.

;; ## 推导与计算

(clerk/tex "y_n=(nh)^2,\\quad d_n=y_{n+1}-y_n=(2n+1)h^2,\\quad \\Delta d_n=2h^2")

;; 相邻两个平方相减, 二次项消失. 再对差值做一次相减, 只剩下常数 2h². 每一行先把旧 d 加给 y, 再把 2h² 加给 d. 程序里只在初始化时计算 h².

^{::clerk/visibility {:code :show :result :show}}
(let [[h n] @!inputs
      u (* h h)
      step (fn [[y d]] [(+ y d) (+ d u u)])
      [y d] (nth (iterate step [0 u]) (int n))]
  {:value y :delta d :next (+ y d)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L03")

(v/journal "L03")

(v/pair "L03")

(v/nav "L03")
