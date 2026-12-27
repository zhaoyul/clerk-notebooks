^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.oscillator
  "三维谐振子. 运行 (nextjournal.clerk/show! \"notebooks/emmy/oscillator.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.env :as e]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 三维谐振子

三根轴分别做简谐振动. 把角频率设为 2, 3, 5, 等待一个完整的 2π 周期. 再把 3 改成 3.1, 轨迹需要更久才能闭合.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["闭合轨道" {:id :oscillator :wx 2 :wy 3 :wz 5}]
   ["失谐" {:id :oscillator :wx 2 :wy 3.1 :wz 5}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 同步的三个振子\n\n用解析解画出每个时刻的三维位置. 对位置求两次导数, 验证每个方向都满足简谐振动方程.")

^{::clerk/visibility {:code :show :result :hide}}
(def angular-speeds [(:wx @!scene 2) (:wy @!scene 3) (:wz @!scene 5)])

^{::clerk/visibility {:code :show :result :hide}}
(defn position [t]
  (e/up (e/* 1.84 (e/cos (e/* (angular-speeds 0) t)))
        (e/* 1.55 (e/cos (e/+ (e/* (angular-speeds 1) t) 0.83)))
        (e/* 1.25 (e/cos (e/+ (e/* (angular-speeds 2) t) 1.41)))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (position 't)))

^{::clerk/visibility {:code :show :result :show}}
(let [q (position 0.4)
      a ((e/D (e/D position)) 0.4)]
  (mapv (fn [x acc w] (+ acc (* w w x))) q a angular-speeds))
