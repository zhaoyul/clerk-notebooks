^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.double-pendulum
  "混沌双摆. 运行 (nextjournal.clerk/show! \"notebooks/emmy/double_pendulum.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.models :as m]
            [emmy.env :as e]
            [emmy.mechanics.lagrange :as l]
            [emmy.expression.compile :as xc]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 混沌双摆

把初始角差设为零, 两组摆会完全重合. 再试 0.012 弧度, 看两条尾迹如何分开. 画面下方分别报告两个系统的能量, ΔE 跟踪第一组相对初值的变化.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["微扰" {:id :double :delta 0.012}]
   ["完全重合" {:id :double :delta 0}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 从两个角度出发\n\n两个摆球的质量都为 1. 两根杆长相等, 夹角决定耦合项. Emmy 从同一个 L 推导状态导数与能量.")

^{::clerk/visibility {:code :show :result :hide}}
(def state (e/up 't (e/up 'alpha 'beta) (e/up 'u 'v)))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX ((m/L-double 'g 'ell) state)))

^{::clerk/visibility {:code :show :result :hide}}
(defn evolution [g ell] (l/Lagrangian->state-derivative (m/L-double g ell)))

^{::clerk/visibility {:code :show :result :hide}}
(def start (e/up 0.0 (e/up (:theta @!scene 2.28) (:beta @!scene 1.38)) (e/up 0.0 0.0)))

^{::clerk/visibility {:code :show :result :hide}}
(def advance-rate
  (xc/compile-state-fn evolution [9.8 1.0] start
                       {:mode :native :simplify? false}))

^{::clerk/visibility {:code :show :result :show}}
(advance-rate start [(:gravity @!scene 9.8) (:length @!scene 1.0)])

^{::clerk/visibility {:code :show :result :show}}
((l/Lagrangian->energy (m/L-double (:gravity @!scene 9.8) (:length @!scene 1.0))) start)

(clerk/md "## 怎样读结果\n\n状态导数包含时间、两个角度和两个角速度的变化率. 比较两组相近初值时, 同时看每组自身的能量误差. 改变初值会改变能量, 因此两组能量不必相等.")
