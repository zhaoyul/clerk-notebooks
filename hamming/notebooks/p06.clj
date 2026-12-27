^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns p06
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "P06")

;; # 06 · 均匀概率赋值
;;
;; **Uniform Probability Assignments**

(p/contents "P06")

;; ## 章末实验
;;
;; **没有使用随机数, 为何十个桶中的点数也能接近相等?**
;;
;; 本章从机械过程、实验结果和数学结构寻找均匀性的来源. Hamming 以 Weyl 定理说明, 当步长是无理数时, 依次取其正整数倍的小数部分, 长期落在一个区间里的比例趋向该区间长度. 这一结论还引出了对自然变量的讨论.



;; ## 旋转序列的均匀性
;;
;; 把单位区间首尾相接, 以固定步长旋转. 每次落点进入十个等宽桶中的一个. 对比 2/5 与 √2 的小数部分, 再看一个接近 2/5 的无理步长如何在短时间里表现得像有理数. 计算机只能表示有限精度的近似值.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [100 1]))

(v/controls #'!inputs "P06")

(v/plot #'!inputs "P06")

(v/metrics #'!inputs "P06")

;; 先在前两个模式间切换, 再把模式 3 从 100 次加到 2000 次. 即使落点趋向均匀, 知道上一个位置与步长仍能预报下一个位置.

;; ## 推导与计算

(clerk/tex "x_j=\\{j\\alpha\\},\\quad D_{10}=\\max_{0\\le i<10}\\left|N_i/n-0.1\\right|")

;; 模式 1 取 2/5, 用整数余数保证分桶准确. 模式 2 取 √2−1, 模式 3 取 0.4+√2/10000. 每个左闭右开桶记录 Nᵢ 次命中. 最大桶频偏差只衡量这一种划分.

^{::clerk/visibility {:code :show :result :show}}
(let [[n mode] (mapv long @!inputs)
      a (case mode 1 0.4 2 (dec (Math/sqrt 2))
              3 (+ 0.4 (/ (Math/sqrt 2) 10000)))
      bucket (fn [j] (if (= mode 1) (mod (* j 4) 10)
                       (long (* 10 (mod (* j a) 1.0)))))
      f (frequencies (map bucket (range 1 (inc n))))]
  {:used (count f) :max-error (apply max (for [i (range 10)]
     (abs (- (/ (f i 0) (double n)) 0.1))))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "P06")

(v/journal "P06")

(v/pair "P06")

(v/nav "P06")
