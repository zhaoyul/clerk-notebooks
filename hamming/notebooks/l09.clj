^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l09
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L09")

;; # 09 · n 维空间
;;
;; 《学习的艺术》 · 第 9 章 · n维空间
;;
;; **把一个实心球最外面 5% 的半径削掉, 会损失一半以上的体积吗?**
;;
;; 汉明回顾在贝尔实验室参与的大型项目时, 意识到设计往往要在许多变量构成的空间里寻找可行点. 他用球的体积挑战三维直觉. 半径相同的单位球, 体积随维数先升后降. 即使只看同一个球的内部, 体积也会越来越集中在外层.

(l/contents "L09")

;; ## 一层薄壳能装下多少体积
;;
;; 给实心单位球按体积均匀取点, 研究点到球心的距离. 图上每个半径 r 对应一个累计比例, 表示落在这个半径以内的点占多少. 不用求单位球体积的具体常数, 也不必真的生成高维样本.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [3 5]))

(v/controls #'!inputs "L09")

(v/plot #'!inputs "L09")

(v/metrics #'!inputs "L09")

;; 先猜测外壳体积, 再把维数从 3 切到对照的 50. 圆点标出内球的累积占比. 观察曲线从哪一段半径开始陡升, 同时看等分半径向哪边移动.

;; ## 推导与计算

(clerk/tex "V_n(r)=C_nr^n,\\qquad P(R>1-s)=1-(1-s)^n")

;; 各方向同时缩小到 1−s, 体积就乘上 n 个 1−s. 内球体积与整球体积相除, 系数 Cₙ 消掉. 反过来令 rⁿ 等于 1/2, 可以找到等分体积的半径.

^{::clerk/visibility {:code :show :result :show}}
(let [[n pct] @!inputs
      r (- 1.0 (/ pct 100.0))
      inner (Math/pow r (double n))]
  {:inner-pct (* 100 inner)
   :shell-pct (* 100 (- 1 inner))
   :median-radius (Math/pow 0.5 (/ 1.0 n))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L09")

(v/journal "L09")

(v/pair "L09")

(v/nav "L09")
