^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c06s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c06s06")

(v/overview "c06s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c06s06"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["c06" :models 10]))))

(v/parameters #'!p10 "c06-011" (get-in m/units ["c06" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["c06" :models 10]) @!p10))

(v/graph "c06-011" r10)

(v/calculation "c06-011" "optimizers" "c06" 10 (get-in m/units ["c06" :models 10]) r10)

(v/note "c06s06")

(v/nav "c06s06")
