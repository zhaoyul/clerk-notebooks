^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.frenet-serret
  "沿曲线移动的正交标架. 运行 (nextjournal.clerk/show! \"notebooks/emmy/frenet_serret.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.env :as e]
            [emmy.models :as m]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 沿曲线移动的正交标架

从任意一条光滑空间曲线开始. 沿速度方向放置 T, 沿切向量变化的方向放置 N, 再用叉乘得到 B. 暂停并旋转视角检查三根箭头.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["三叶结标架" {:id :frenet :p 3 :q 2 :offset 0.12}]
   ["五叶结标架" {:id :frenet :p 5 :q 2 :offset 1.2}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 先看一个圆\n\n单位圆的法向量指向圆心, 副法向量沿 z 轴. 对曲率非零的点, 三个向量组成一个右手正交标架.")

^{::clerk/visibility {:code :show :result :hide}}
(defn circle [t] (e/up (e/cos t) (e/sin t) 0))

^{::clerk/visibility {:code :show :result :hide}}
(def frame (m/->TNB circle))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (e/simplify (apply e/matrix-by-rows (frame 't)))))

(clerk/md "## 把圆换成一条纽结\n\n三个向量两两点乘, 得到的矩阵应当接近单位矩阵. 若曲率为零, 主法向量没有唯一定义.")

^{::clerk/visibility {:code :show :result :show}}
(let [basis ((m/->TNB (m/knot (:p @!scene 3) (:q @!scene 2))) (:offset @!scene 0.12))]
  (clerk/table (mapv (fn [u] (mapv #(e/dot-product u %) basis)) basis)))
