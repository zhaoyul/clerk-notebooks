^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.function-algebra
  "函数的代数. 运行 (nextjournal.clerk/show! \"notebooks/emmy/function_algebra.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.env :as e]
            [emmy.multiviewer :as mv]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 函数的代数

三阶导数曲面由两部分相加而成. 沿 x 方向观察 tanh 的三阶导数, 沿 y 方向观察正弦波. 切到二维不等式, 拖动粉色点平移曲线.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["曲面" {:id :algebra :mode 0 :phase 0.7}]
   ["不等式" {:id :algebra :mode 1 :phase 0.7}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 对算子求三次幂\n\n先把 D 连续作用三次, 再传入 x. 四种视图可以分别检查符号树及排版.")

^{::clerk/visibility {:code :show :result :hide}}
(def third-derivative ((e/cube e/D) e/tanh))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer mv/multiviewer (third-derivative 'x))

^{::clerk/visibility {:code :show :result :hide}}
(defn z [x y phase]
  (e/+ (third-derivative x) (e/sin (e/- y phase))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (z 'x 'y 'phi)))

^{::clerk/visibility {:code :show :result :show}}
(let [phase (:phase @!scene 0.7)]
  (clerk/table [["x" "y" "φ" "高度"] [0 0 0 (z 0 0 0)] [0 0 phase (z 0 0 phase)]]))
