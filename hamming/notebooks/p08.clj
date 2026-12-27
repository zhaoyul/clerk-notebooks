^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns p08
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "P08")

;; # 08 · 概率模型
;;
;; **Models of Probability**

(p/contents "P08")

;; ## 章末实验
;;
;; **八成正面, 观察了 10 次和 100 次会给出同样的证据吗?**
;;
;; 本章把最大似然、统计观点、主观概率和逻辑推断等放在一起比较. 在二选一问题上, 可以先把一组已经观察到的正反面结果固定, 再让未知的成功概率在各个候选值之间变化.



;; ## 同一个估计, 不同的证据
;;
;; 假设所有试验独立而且成功概率相同. 绿色曲线将每个候选值的似然除以峰值, 橙色曲线将相同观察重复十组. 纵轴表示相对支持程度, 曲线下的面积没有被归一化为 1.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [8 2]))

(v/controls #'!inputs "P08")

(v/plot #'!inputs "P08")

(v/metrics #'!inputs "P08")

;; 对照把正反次数同时翻倍. 峰的位置不动, 但 p=0.5 处的相对似然会平方. 把两个数字调成一样, 再看两条曲线在哪里重合.

;; ## 推导与计算

(clerk/tex "\\ell(p)=h\\log p+t\\log(1-p),\\quad \\hat p=\\frac{h}{h+t}")

;; 对数似然的导数为 h/p−t/(1−p). 令它为零即可得到峰值位置. 相同观测重复十组, 对数似然差也放大十倍. 横轴的 0 和 1 处按极限处理.

^{::clerk/visibility {:code :show :result :show}}
(let [[h t] @!inputs p (/ h (double (+ h t)))
      ll (fn [x] (+ (* h (Math/log x)) (* t (Math/log (- 1 x)))))]
  {:estimate p :relative-at-half (Math/exp (- (ll 0.5) (ll p)))
   :n (+ h t)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "P08")

(v/journal "P08")

(v/pair "P08")

(v/nav "P08")
