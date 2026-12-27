^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.rule-30
  "元胞自动机 Rule 30. 运行 (nextjournal.clerk/show! \"notebooks/emmy/rule_30.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 元胞自动机 Rule 30

每个格子的下一状态只取决于它和左右相邻的两个格子. 改变种子或者直接反转一条规则的输出, 观察整个图形如何改变.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["单点 · 30" {:id :rule :rule 30 :depth 48}]
   ["双种子 · 90" {:id :rule :rule 90 :depth 48 :seeds [40 56]}]
   ["深度 72 · 110" {:id :rule :rule 110 :depth 72}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 把局部邻域编码成整数\n\n左、中、右三个格子的权重为 4, 2, 1. 每次读出规则编号的对应位, 边界外的格子按 0 处理.")

^{::clerk/visibility {:code :show :result :hide}}
(defn next-row [rule row]
  (mapv (fn [i]
          (let [code (+ (* 4 (get row (dec i) 0))
                        (* 2 (row i))
                        (get row (inc i) 0))]
            (if (bit-test rule code) 1 0)))
        (range (count row))))

^{::clerk/visibility {:code :show :result :hide}}
(def cells
  (let [{:keys [rule depth seeds] :or {rule 30 depth 48}} @!scene
        row (vec (repeat (inc (* 2 depth)) 0))
        start (reduce #(assoc %1 %2 1) row (or seeds [depth]))]
    (vec (take depth (iterate (partial next-row rule) start)))))

(clerk/md "## 给相同的数据换个查看器\n\n算法只产生 0 和 1. Clerk 把每一个值映射为一种颜色, 不需要在算法里插入绘图代码.")

^{::clerk/visibility {:code :show :result :hide}}
(def cell-viewer
  {:transform-fn clerk/mark-presented
   :render-fn '(fn [rows]
                 [:svg {:viewBox (str "0 0 " (count (first rows)) " " (count rows))
                        :width "100%" :style {:background "#102030"}}
                  [:path {:fill "#54f2cf"
                          :d (apply str (for [[j row] (map-indexed vector rows)
                                              [i cell] (map-indexed vector row)
                                              :when (= 1 cell)]
                                          (str "M" i " " j "h.95v.95h-.95Z")))}]])})

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer cell-viewer cells)

^{::clerk/visibility {:code :show :result :show}}
@!scene
