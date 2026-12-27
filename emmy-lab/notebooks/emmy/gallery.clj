^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc false}
(ns emmy.gallery
  "Emmy 数学实验室. 在 REPL 中执行 (nextjournal.clerk/show! \"notebooks/emmy/gallery.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["双质点" {:id :coupled :stiffness 3.2}]
   ["混沌双摆" {:id :double :delta 0.012}]
   ["五叶结" {:id :knot :p 5 :q 2}]
   ["泰勒九阶" {:id :taylor :order 9}]
   ["规则 90" {:id :rule :rule 90 :depth 64}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

^{::clerk/visibility {:code :show :result :show}}
@!scene
