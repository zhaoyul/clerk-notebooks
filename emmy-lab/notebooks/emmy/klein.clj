^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.klein
  "扭转、粘合与自交. 运行 (nextjournal.clerk/show! \"notebooks/emmy/klein.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.env :as e]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 扭转、粘合与自交

从实验目录切换莫比乌斯带、克莱因环、克莱因瓶和普吕克锥面. 四个曲面共用同一个参数网格. 拖动模型或降低曲面强度, 检查接缝和自交.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["克莱因瓶" {:id :klein :width 0.9 :density 32}]
   ["莫比乌斯带" {:id :mobius}]
   ["克莱因环" {:id :bagel}]
   ["普吕克锥面" {:id :conoid}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 莫比乌斯带的两条边怎样连接\n\n把参数 u 走过一整圈, 宽度方向 v 的符号翻转. 比较下面的两组端点.")

^{::clerk/visibility {:code :show :result :hide}}
(defn band [u v]
  (let [r (e/+ 1.8 (e/* v (e/cos (e// u 2))))]
    (e/up (e/* r (e/cos u)) (e/* r (e/sin u)) (e/* v (e/sin (e// u 2))))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (band 'u 'v)))

^{::clerk/visibility {:code :show :result :show}}
(e/magnitude (e/- (band (* 2 Math/PI) 0.9) (band 0 -0.9)))

(clerk/md "## 从边界到自交\n\n克莱因环将 8 字形截面扭转半圈. 克莱因瓶使用两段曲面将颈部接回底部. 普吕克锥面由沿高度方向起伏的水平直线扫过. 比较它们的自交点, 不要把投影中的遮挡当作自交.")

^{::clerk/visibility {:code :show :result :show}}
(clerk/table
 [["曲面" "参数变化" "观察位置"]
  ["莫比乌斯带" "半扭转" "唯一的边界"]
  ["克莱因环" "扭转 8 字截面" "中心自交曲线"]
  ["克莱因瓶" "颈部反接" "穿过瓶身的区域"]
  ["普吕克锥面" "高度随二倍角变化" "竖直中心轴"]])
