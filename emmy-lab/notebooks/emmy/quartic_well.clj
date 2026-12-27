^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.quartic-well
  "四次方势阱. 运行 (nextjournal.clerk/show! \"notebooks/emmy/quartic_well.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.env :as e]
            [emmy.models :as m]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 四次方势阱

调节二次项, 看两个最低点如何合并. 再改变一次项, 让一侧的势阱变浅. 在相图中, 每条等能线由同一势能函数确定.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["双势阱" {:id :well :alpha 0.5 :beta -1.25 :gamma 0.15}]
   ["单势阱" {:id :well :alpha 0.5 :beta 1.25 :gamma 0}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 从势能得到力\n\n质点质量为 1. 用自动微分把势能曲线的负斜率变成加速度.")

^{::clerk/visibility {:code :show :result :hide}}
(def V (partial m/potential 'alpha 'beta 'gamma))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (V 'x)))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (e/simplify (e/- ((e/D V) 'x)))))

(clerk/md "## 相图的转折点\n\n速度的平方等于两倍的总能量减势能差. 当 V(x) = E 时速度为零, 上下两支在这里相接.")

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (e/sqrt (e/* 2 (e/- 'E (V 'x))))))

^{::clerk/visibility {:code :show :result :show}}
(let [{:keys [alpha beta gamma x0] :or {alpha 0.5 beta -1.25 gamma 0.15 x0 -1.15}} @!scene
      potential (partial m/potential alpha beta gamma)]
  {:V (potential x0) :F (e/- ((e/D potential) x0))})
