^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns p04
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "P04")

;; # 04 · 可数无限样本空间
;;
;; **Countably Infinite Sample Spaces**

(p/contents "P04")

;; ## 章末实验
;;
;; **等到连续两次正面, 四次投掷够吗?**
;;
;; 从第一次成功到收集全部骰面, 等待时间都可能没有有限上界. Hamming 随后用状态图讨论连续出现两次或三次正面. 真正需要记住的历史很短, 只要知道末尾已经连出了几个正面, 以及目标有没有达成.



;; ## 连续正面的首次到达
;;
;; 把尚未完成且末尾没有正面的概率记作 u, 末尾一个正面的记作 v. 其余质量留在完成状态. 每一步同时更新两项, 可得到任意有限截止时间的成功概率. 虽然窗口有限, 理论期望仍对无限的等待求和.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [50 4]))

(v/controls #'!inputs "P04")

(v/plot #'!inputs "P04")

(v/metrics #'!inputs "P04")

;; 在第四次投掷时读出完成概率. 对照延长截止时间, 平均等待时间不变. 降低正面概率时, 观察尚未达到目标的概率质量如何滞留.

;; ## 推导与计算

(clerk/tex "u_{t+1}=(1-p)(u_t+v_t),\\quad v_{t+1}=pu_t,\\quad F_t=1-u_t-v_t")

;; 从 (1,0) 出发, 反面把未完成的两种状态都送回起点. 从 v 抛到正面的那部分进入完成状态. 对起点和已有一个正面两种状态写首次步期望方程, 解得平均等待 (1+p)/p².

^{::clerk/visibility {:code :show :result :show}}
(let [[pct n] @!inputs p (/ pct 100.0)
      step (fn [[u v]] [(* (- 1 p) (+ u v)) (* p u)])
      [u v] (nth (iterate step [1.0 0.0]) (long n))]
  {:finished (- 1.0 u v) :waiting (+ u v)
   :mean-time (/ (inc p) (* p p))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "P04")

(v/journal "P04")

(v/pair "P04")

(v/nav "P04")
