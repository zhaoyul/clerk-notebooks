^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.ellipsoid
  "三轴椭球上的自由质点. 运行 (nextjournal.clerk/show! \"notebooks/emmy/ellipsoid.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.env :as e]
            [emmy.models :as m]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 三轴椭球上的自由质点

选球面大圆, 把重力设为零并让三根半轴等长. 再独立改变其中一项. 虽然粒子始终留在曲面上, 轨迹却不一定闭合.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["三轴椭球" {:id :ellipsoid :gravity 1.8 :speed 2.25}]
   ["球面大圆" {:id :ellipsoid :a 1.8 :b 1.8 :c 1.8 :gravity 0}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 由经纬角到空间位置\n\nu 是经度, v 是纬度. 使用 F->C 把位置映射提升到速度, 再代入动能减去重力势能的表达式.")

^{::clerk/visibility {:code :show :result :hide}}
(def local-state (e/up 't (e/up 'u 'v) (e/up 'du 'dv)))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX ((m/ellipsoid 'a 'b 'c) local-state)))

^{::clerk/visibility {:code :show :result :hide}}
(def L (m/L-ellipsoid 'm 'g 'a 'b 'c))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (L local-state)))

(clerk/md "## 检查球面对称性\n\n当三轴相等, 结果应与经度无关. 实时计算使用直角坐标的 RATTLE 约束积分, 避免极点附近经度不唯一.")

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (e/simplify ((m/L-ellipsoid 'm 'g 'r 'r 'r) local-state))))

^{::clerk/visibility {:code :show :result :show}}
(let [{:keys [a b c] :or {a 2.6 b 1.85 c 1.48}} @!scene]
  (clerk/tex (e/->TeX ((m/ellipsoid a b c) local-state))))
