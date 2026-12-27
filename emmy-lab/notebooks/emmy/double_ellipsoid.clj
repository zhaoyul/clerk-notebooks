^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.double-ellipsoid
  "椭球上的弹簧耦合. 运行 (nextjournal.clerk/show! \"notebooks/emmy/double_ellipsoid.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.env :as e]
            [emmy.models :as m]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 椭球上的弹簧耦合

两颗珠子在同一椭球面滑动. 先解除耦合, 再使用强耦合. 观察珠子距离、弹簧方向与总能量.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["弹簧耦合" {:id :coupled :stiffness 3.2 :rest 1.85}]
   ["无弹簧" {:id :coupled :stiffness 0}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 弹簧怎样耦合两个系统\n\n用两点在三维空间的直线距离 d 计算伸长量. 沿两点连线的力大小来自弹性势能对 d 的导数.")

^{::clerk/visibility {:code :show :result :hide}}
(def U (partial m/spring-energy 'k 'ell_0))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (U 'd)))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (e/simplify ((e/D U) 'd))))

^{::clerk/visibility {:code :show :result :hide}}
(defn coupled-L [mass gravity a b c k length]
  (let [L (m/L-ellipsoid mass gravity a b c)
        position (m/ellipsoid a b c)]
    (fn [[t [q1 q2] [v1 v2]]]
      (let [s1 (e/up t q1 v1) s2 (e/up t q2 v2)
            d (e/magnitude (e/- (position s2) (position s1)))]
        (e/- (e/+ (L s1) (L s2)) (m/spring-energy k length d))))))

^{::clerk/visibility {:code :show :result :show}}
((coupled-L (:mass @!scene 1) (:gravity @!scene 1.8)
            (:a @!scene 2.6) (:b @!scene 1.85) (:c @!scene 1.48)
            (:stiffness @!scene 3.2) (:rest @!scene 1.85))
 (e/up 0 (e/up (e/up -0.94 0.42) (e/up 2.8 -0.24))
       (e/up (e/up 0 0) (e/up 0 0))))

(clerk/md "## 约束如何保持\n\n上面的数值例子让两颗珠子从静止出发. 动画可以设置非零初速. 每个 RATTLE 子步先修正位置到椭球面, 再把速度投影到切平面. 双质点模型的总能量包含两个动能、重力势能和一份弹簧势能.")
