^{:nextjournal.clerk/visibility {:code :hide :result :hide}}
(ns emmy.multiviewer
  "在原式和化简结果之间切换."
  (:require [emmy.lab :as lab]
            [emmy.env :as e]
            [emmy.expression :as expression]
            [nextjournal.clerk :as clerk]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

^{::clerk/visibility {:result :show}}
(clerk/md "# 同一个表达式, 四种读法

运行 `(nextjournal.clerk/show! \"notebooks/emmy/multiviewer.clj\")`.
先选 original 看构造出的表达式, 再选 TeX 看数学写法.
另外两个标签展示 Emmy 化简后的结果. 每个例子都能单独切换.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["三角恒等式" {:id :views :choice 0 :view 2}]
   ["乘积求导" {:id :views :choice 1 :view 0}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(defn representations
  "保留输入的符号结构, 每个表达式只化简一次."
  [expr]
  (let [simple (e/simplify expr)]
    (array-map :simplified_TeX (clerk/tex (e/->TeX simple))
               :simplified (clerk/code (pr-str (e/freeze simple)))
               :TeX (clerk/tex (e/->TeX expr))
               :original (clerk/code (pr-str (e/freeze expr))))))

(def multiviewer
  {:pred expression/literal?
   :transform-fn (comp clerk/mark-preserve-keys
                       (clerk/update-val representations))
   :require-cljs true
   :render-fn 'emmy/render-literal})

^{::clerk/visibility {:result :show}}
(clerk/md "## 单位圆上的恒等式

原式有两项. 化简后还依赖角度吗?")

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer multiviewer
  (e/+ (e/square (e/sin 'x)) (e/square (e/cos 'x))))

^{::clerk/visibility {:result :show}}
(clerk/md "## 乘积求导

比较乘积法则产生的各项与合并同类项后的多项式.")

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer multiviewer
  ((e/D (fn [x] (e/* (e/+ x 1) (e/+ x 2)))) 'x))
