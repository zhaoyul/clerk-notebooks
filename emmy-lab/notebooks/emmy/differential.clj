^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.differential
  "沿着切线求导. 运行 (nextjournal.clerk/show! \"notebooks/emmy/differential.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.env :as e]
            [emmy.dual :as dual]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 沿着切线求导

把输入写成 x + ε, 令 ε² = 0. 下面的函数每经过一次乘法或正弦运算, 都会更新函数值和 ε 的系数. 拖动采样点, 观察切线斜率的变化.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["原点右侧" {:id :dual :choice 0 :x 0.94}]
   ["原点左侧" {:id :dual :choice 0 :x -0.94}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 一次前向传播\n\n先算平方, 再取正弦. 初始切向量是 1. 第一列记录普通实数, 第二列记录一阶微扰.")

^{::clerk/visibility {:code :show :result :hide}}
(def seed (dual/bundle-element (:x @!scene 0.94)))

^{::clerk/visibility {:code :show :result :show}}
(clerk/table
 (into [["步骤" "实部" "微扰系数"]]
       (for [[label y] [["x" seed] ["x²" (e/square seed)]
                        ["sin(x²)" (e/sin (e/square seed))]]]
         (into [label] (dual/primal-tangent-pair y)))))

(clerk/md "## 同一道题的两种算法\n\n在本项目使用的 Emmy 0.32.0 中, D 是 D-reverse 的别名. 演示对偶数时显式选用 D-forward. 对这个标量函数, 两种算法得到相同的导数.")

^{::clerk/visibility {:code :show :result :hide}}
(defn wave [x] (e/sin (e/square x)))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (e/simplify ((e/D-forward wave) 'x))))

^{::clerk/visibility {:code :show :result :show}}
(mapv #((% wave) (:x @!scene 0.94)) [e/D-forward e/D-reverse])
