^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c13s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c13s10")

(v/overview "c13s10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c13s10"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p18 (atom (v/initial (get-in m/units ["c13" :models 18]))))

(v/parameters #'!p18 "c13-019" (get-in m/units ["c13" :models 18]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r18 (v/solve (get-in m/units ["c13" :models 18]) @!p18))

(v/graph "c13-019" r18)

(v/calculation "c13-019" "networks" "c13" 18 (get-in m/units ["c13" :models 18]) r18)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p19 (atom (v/initial (get-in m/units ["c13" :models 19]))))

(v/parameters #'!p19 "c13-020" (get-in m/units ["c13" :models 19]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r19 (v/solve (get-in m/units ["c13" :models 19]) @!p19))

(v/graph "c13-020" r19)

(v/calculation "c13-020" "networks" "c13" 19 (get-in m/units ["c13" :models 19]) r19)

(v/note "c13s10")

(v/nav "c13s10")
