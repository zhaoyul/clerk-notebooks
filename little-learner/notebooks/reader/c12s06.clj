^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c12s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c12s06")

(v/overview "c12s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c12s06"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["c12" :models 10]))))

(v/parameters #'!p10 "c12-011" (get-in m/units ["c12" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["c12" :models 10]) @!p10))

(v/graph "c12-011" r10)

(v/calculation "c12-011" "optimizers" "c12" 10 (get-in m/units ["c12" :models 10]) r10)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/note "c12s06")

(v/nav "c12s06")
