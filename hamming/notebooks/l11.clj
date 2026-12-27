^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l11
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L11")

;; # 11 · 编码理论 II
;;
;; 《学习的艺术》 · 第 11 章 · 编码理论—II
;;
;; **如果常用操作一步就能找到, 偶尔要多走一级菜单, 总体划算吗?**
;;
;; Hamming 把一棵二叉译码树搬到了人机界面上. 菜单每次让人二选一, 从根到命令的路径就写出一串比特. 他还展示了同一组概率可以给出形状不同的最优树. 两套菜单平均要按的键一样多, 最偏僻的命令却可能埋得更深.

(l/contents "L11")

;; ## 按使用次数重排菜单
;;
;; 这里用四条命令做一次 Huffman 合并. A 和 B 的使用次数可调, C 和 D 固定为 4 次和 2 次. 假定每次选择同样费时, 未来的使用比例延续这批记录. 熟悉旧菜单的成本与查找时间暂不计入.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [18 8]))

(v/controls #'!inputs "L11")

(v/plot #'!inputs "L11")

(v/metrics #'!inputs "L11")

;; 从根沿 0 或 1 走到叶子, 核对每个命令的编码. 切换对照后, 四条路径全长两步. 再逐渐增加 A 的频次, 看它在何时直接出现在第一层.

;; ## 推导与计算

(clerk/tex "L=\\frac{\\sum_i n_i\\ell_i}{\\sum_i n_i}=\\frac{\\sum_{v\\,\\mathrm{internal}}n_v}{\\sum_i n_i}")

;; 每次合并使用次数最少的两个节点, 两棵子树里所有命令的路径都加深一级. 新节点的次数正是新增的按键总数. 把三次合并的次数累加后除以总使用次数, 就得到平均路径长.

^{::clerk/visibility {:code :show :result :show}}
(let [[a b] @!inputs
      counts [a b 4 2]]
  (loop [[x y & more] (sort counts) cost 0]
    (if y
      (recur (sort (conj (vec more) (+ x y))) (+ cost x y))
      {:key-presses cost :mean (/ (double cost) x)})))

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L11")

(v/journal "L11")

(v/pair "L11")

(v/nav "L11")
