^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns p10
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]
            [hamming.sim :as sim]))

(v/setup)

(v/nav "P10")

;; # 10 · 关于模拟的一篇论述
;;
;; **An Essay On Simulation**

(p/contents "P10")

;; ## 章末实验
;;
;; **在单位圆盘里随机取三点, 三角形面积平均有多大?**
;;
;; 书中的圆内三角形问题有一个方便检查模拟的精确答案. Hamming 从方形区域抽点, 拒绝落在圆外的候选, 再用行列式求三角形面积. 他还讨论了如何用模拟检查推导, 以及怎样比较不同设计.



;; ## 圆内三角形的蒙特卡洛实验
;;
;; 这里改用等面积的极坐标采样. 给定一个种子, 用同一条伪随机序列生成三点. 绿色展示按面积均匀的估计, 橙色故意把半径取成均匀分布. 两者共享随机数, 更容易辨认抽样模型造成的系统差异.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [1000 17]))

(v/controls #'!inputs "P10")

(v/plot #'!inputs "P10")

(v/metrics #'!inputs "P10")

;; 固定种子增加样本数, 原来的轨迹前缀会保留. 再换几个种子, 看哪一条曲线围绕理论均值波动. 绿色曲线的误差不必随每次增加样本而单调减小.

;; ## 推导与计算

(clerk/tex "r=\\sqrt{U},\\quad \\theta=2\\pi V,\\quad A=\\tfrac12 |(B-A_0)\\times(C-A_0)|,\\quad E[A]=\\frac{35}{48\\pi}")

;; 圆盘内半径不超过 r 的面积比例为 r², 因此要对均匀变量 U 开平方. 角度由独立均匀变量 V 生成. 将两条边的二维叉积取绝对值再除以 2 得到面积, 精确均值用作参照线.

^{::clerk/visibility {:code :show :result :show}}
(let [[n seed] (mapv long @!inputs)
      areas (sim/triangles n seed true)
      avg (/ (reduce + areas) n)
      exact (/ 35.0 (* 48 Math/PI))]
  {:estimate avg :exact exact :error (abs (- avg exact))})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "P10")

(v/journal "P10")

(v/pair "P10")

(v/nav "P10")
