^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l06
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L06")

;; # 06 · 计算机应用的边界 · AI I
;;
;; 《学习的艺术》 · 第 6 章 · 计算机应用的局限—AI–I
;;
;; **在 4 × 4 × 4 的立体棋盘上, 角落与中心为什么同样值得争取?**
;;
;; 汉明把棋类当成研究机器推理的试验场, 规则清楚, 胜负也能检查. 在立体四子连线里, 有一步能赢就走, 对方就要赢就得堵. 可到了空棋盘, 那些紧迫的规则都派不上用场, 他就换一个问题, 哪些格子能参加更多条获胜直线?

(l/contents "L06")

;; ## 透视三维棋盘的 76 条直线
;;
;; 把立方体从下到上切成四层, 选定一个格子, 点亮所有能和它同处一条四连线的格子. 只数完整直线, 不考虑已有棋子和对手的应对. 这个分数可作开局启发, 无法单独决定中局的最佳着法.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [1 1 1]))

(v/controls #'!inputs "L06")

(v/plot #'!inputs "L06")

(v/metrics #'!inputs "L06")

;; 从角落切换到对照的中心格, 比较点亮的格数. 接着只把 z 调回 1, 看哪几类斜线消失了. 每层从左到右数列, 从上到下数行.

;; ## 推导与计算

(clerk/tex "f(u)=\\min(u,5-u),\\quad N=3+\\sum_{i<j}[f_i=f_j]+[f_x=f_y=f_z]")

;; 每格有 3 条轴线. 两个坐标相同或相加为 5 时, 多出 1 条平面对角线. 让 f 把对称坐标折在一起, 三个折叠值都相同, 就再加 1 条空间对角线. 方括号内成立记 1.

^{::clerk/visibility {:code :show :result :show}}
(let [[x y z] @!inputs
      [a b c] (map #(min % (- 5 %)) [x y z])
      face (count (filter true? [(= a b) (= b c) (= a c)]))
      body (if (= a b c) 1 0)
      n (+ 3 face body)]
  {:lines n :diagonals (+ face body) :neighbors (* 3 n)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L06")

(v/journal "L06")

(v/pair "L06")

(v/nav "L06")
