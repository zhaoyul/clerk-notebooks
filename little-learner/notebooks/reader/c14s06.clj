^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c14s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c14s06")

(v/overview "c14s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c14s06"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c14" :models 9]))))

(v/parameters #'!p9 "c14-010" (get-in m/units ["c14" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c14" :models 9]) @!p9))

(v/graph "c14-010" r9)

(v/calculation "c14-010" "networks" "c14" 9 (get-in m/units ["c14" :models 9]) r9)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["c14" :models 10]))))

(v/parameters #'!p10 "c14-011" (get-in m/units ["c14" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["c14" :models 10]) @!p10))

(v/graph "c14-011" r10)

(v/calculation "c14-011" "networks" "c14" 10 (get-in m/units ["c14" :models 10]) r10)

(v/fragment material 5)

(v/note "c14s06")

(v/nav "c14s06")
