^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.phase-portrait
  "单摆的相图. 运行 (nextjournal.clerk/show! \"notebooks/emmy/phase_portrait.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.env :as e]
            [emmy.mechanics.lagrange :as l]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 单摆的相图

相图把角度和角速度组成一个点. 同一时刻左侧的摆和右侧的点表示相同状态. 在振荡与连续旋转之间切换, 找到经过最高点的临界能量.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["振荡" {:id :pendulum :theta 1.83 :omega 1.2 :gravity 9.8 :length 1}]
   ["连续旋转" {:id :pendulum :theta 0 :omega 8 :gravity 9.8 :length 1}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 临界速度\n\n以最低点为势能零点, 到达最高点需要的能量是 2mgℓ. 从最低点出发, 临界角速度的大小为 2√(g/ℓ).")

^{::clerk/visibility {:code :show :result :hide}}
(def pendulum (l/L-pendulum 'g 'm 'ell))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (e/simplify ((l/Lagrangian->acceleration pendulum)
                                    (e/up 't 'theta 'omega)))))

^{::clerk/visibility {:code :show :result :hide}}
(defn critical-speed [gravity length] (e/* 2 (e/sqrt (e// gravity length))))

^{::clerk/visibility {:code :show :result :show}}
(critical-speed (:gravity @!scene 9.8) (:length @!scene 1))
