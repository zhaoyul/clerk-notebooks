^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c10s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c10s06")

(v/overview "c10s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c10s06"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c10" :models 9]))))

(v/parameters #'!p9 "c10-010" (get-in m/units ["c10" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c10" :models 9]) @!p9))

(v/graph "c10-010" r9)

(v/calculation "c10-010" "optimizers" "c10" 9 (get-in m/units ["c10" :models 9]) r9)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["c10" :models 10]))))

(v/parameters #'!p10 "c10-011" (get-in m/units ["c10" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["c10" :models 10]) @!p10))

(v/graph "c10-011" r10)

(v/calculation "c10-011" "optimizers" "c10" 10 (get-in m/units ["c10" :models 10]) r10)

(v/note "c10s06")

(v/nav "c10s06")
