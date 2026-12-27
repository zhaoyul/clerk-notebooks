^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.toroid
  "环面上的测地线. 运行 (nextjournal.clerk/show! \"notebooks/emmy/toroid.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.models :as m]
            [emmy.env :as e]
            [emmy.mechanics.lagrange :as l]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 环面上的测地线

环形轨道上没有重力, 质点也只受到垂直曲面的约束力. 比较外缘圆和穿越内缘两种初始条件, 观察轴向角动量.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["斜向出发" {:id :torus :R 1.85 :r 0.82 :latitude 1.1}]
   ["外缘圆" {:id :torus :latitude 0 :latitude-speed 0}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 经度是循环坐标\n\n环面动能不显含经度 u, 对应的广义动量守恒. R 必须大于 r, 这样内缘不会退化.")

^{::clerk/visibility {:code :show :result :hide}}
(def state (e/up 't (e/up 'u 'v) (e/up 'du 'dv)))

^{::clerk/visibility {:code :show :result :hide}}
(def L (m/L-torus 'R 'r))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (L state)))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (((e/partial 2 0) L) state)))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (e/simplify ((l/Lagrangian->acceleration L) state))))

^{::clerk/visibility {:code :show :result :show}}
(let [{:keys [R r latitude longitude-speed latitude-speed]
       :or {R 1.85 r 0.82 latitude 1.1 longitude-speed 0.63 latitude-speed 1.85}} @!scene]
  ((m/L-torus R r) (e/up 0 (e/up 0 latitude) (e/up longitude-speed latitude-speed))))
