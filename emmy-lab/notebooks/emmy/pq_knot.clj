^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.pq-knot
  "把曲线织成管道. 运行 (nextjournal.clerk/show! \"notebooks/emmy/pq_knot.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.env :as e]
            [emmy.models :as m]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 把曲线织成管道

截面圆沿着纽结移动, 始终垂直于中心线. 改变 p 和 q, 观察曲线在环面两个方向上的绕行次数.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["三叶结" {:id :knot :p 3 :q 2 :width 0.18}]
   ["五叶结" {:id :knot :p 5 :q 2 :width 0.14}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 先定义中心线\n\n默认选三叶结, 主半径为 2, 管中心到环面中心圆的距离为 4/5.")

^{::clerk/visibility {:code :show :result :hide}}
(def center (m/knot (:p @!scene 3) (:q @!scene 2)))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (center 't)))

(clerk/md "## 扫掠截面\n\n用余弦和正弦组合 N 和 B, 使截面上每一点与中心线保持固定距离. 当半径过大或曲率过高时, 管面可能自交.")

^{::clerk/visibility {:code :show :result :hide}}
(defn path->tube [path radius]
  (let [basis (m/->TNB path)]
    (fn [t phi]
      (let [[_ n b] (basis t)]
        (e/+ (path t)
             (e/* radius (e/+ (e/* n (e/cos phi)) (e/* b (e/sin phi)))))))))

^{::clerk/visibility {:code :show :result :show}}
(let [tube (path->tube center (:width @!scene 0.18))]
  (mapv #(e/magnitude (e/- (tube 0.67 %) (center 0.67))) [0.0 1.0 2.0 3.0]))
