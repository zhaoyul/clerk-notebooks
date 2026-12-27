^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c11s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c11s06")

(v/overview "c11s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c11s06"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c11" :models 9]))))

(v/parameters #'!p9 "c11-010" (get-in m/units ["c11" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c11" :models 9]) @!p9))

(v/graph "c11-010" r9)

(v/calculation "c11-010" "optimizers" "c11" 9 (get-in m/units ["c11" :models 9]) r9)

(v/fragment material 4)

(v/note "c11s06")

(v/nav "c11s06")
