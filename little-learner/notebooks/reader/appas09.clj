^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appas09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appas09")

(v/overview "appas09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appas09"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p18 (atom (v/initial (get-in m/units ["appa" :models 18]))))

(v/parameters #'!p18 "appa-019" (get-in m/units ["appa" :models 18]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r18 (v/solve (get-in m/units ["appa" :models 18]) @!p18))

(v/graph "appa-019" r18)

(v/calculation "appa-019" "appendix" "appa" 18 (get-in m/units ["appa" :models 18]) r18)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p19 (atom (v/initial (get-in m/units ["appa" :models 19]))))

(v/parameters #'!p19 "appa-020" (get-in m/units ["appa" :models 19]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r19 (v/solve (get-in m/units ["appa" :models 19]) @!p19))

(v/graph "appa-020" r19)

(v/calculation "appa-020" "appendix" "appa" 19 (get-in m/units ["appa" :models 19]) r19)

(v/fragment material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p20 (atom (v/initial (get-in m/units ["appa" :models 20]))))

(v/parameters #'!p20 "appa-021" (get-in m/units ["appa" :models 20]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r20 (v/solve (get-in m/units ["appa" :models 20]) @!p20))

(v/graph "appa-021" r20)

(v/calculation "appa-021" "appendix" "appa" 20 (get-in m/units ["appa" :models 20]) r20)

(v/note "appas09")

(v/nav "appas09")
