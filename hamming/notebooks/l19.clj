^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l19
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L19")

;; # 19 · 仿真 II
;;
;; 《学习的艺术》 · 第 19 章 · 仿真—II
;;
;; **两个院系里 A 组的录取率都更高, 全校合计却能由 B 组领先吗?**
;;
;; 谈到仿真是否可信, Hamming 用伯克利研究生申请的故事说明数据如何在汇总时改变面貌. 各院系的名额和申请人数比例不同, 申请人又未按相同比例选择院系. 在决定模型要解释哪一个差距之前, 得先还原总数的构成.

(l/contents "L19")

;; ## 把申请人重新分配到两个院系
;;
;; 构造两个虚拟院系. 在宽松院系, A 和 B 的录取率为 90% 和 80%. 在严格院系, 分别为 30% 和 20%. 让两组各自分配申请去向, 保持院系内录取率不变. 这些教学数字不代表真实招生记录, 也不能单独判定公平性.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [20 80]))

(v/controls #'!inputs "L19")

(v/plot #'!inputs "L19")

(v/metrics #'!inputs "L19")

;; 只改申请比例, 左边两组柱子完全不动, 右边的总录取率却能反转. 切换对照把两组权重统一, 观察总体差距恢复到多少个百分点.

;; ## 推导与计算

(clerk/tex "r_A=0.3+0.6a,\\qquad r_B=0.2+0.6b,\\qquad r_A-r_B=0.1+0.6(a-b)")

;; 把每组投向宽松院系的比例记为 a 和 b. A 组的总体录取率为 0.9a 加上 0.3(1−a), B 组同理. 相减后既有固定的组内差, 也有申请去向不同产生的权重差.

^{::clerk/visibility {:code :show :result :show}}
(let [[a b] @!inputs
      ra (+ 30 (* 0.6 a))
      rb (+ 20 (* 0.6 b))]
  {:a-percent ra :b-percent rb :gap-pp (- ra rb)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L19")

(v/journal "L19")

(v/pair "L19")

(v/nav "L19")
