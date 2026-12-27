^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c14s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c14s09")

(v/overview "c14s09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c14s09"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p14 (atom (v/initial (get-in m/units ["c14" :models 14]))))

(v/parameters #'!p14 "c14-015" (get-in m/units ["c14" :models 14]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r14 (v/solve (get-in m/units ["c14" :models 14]) @!p14))

(v/graph "c14-015" r14)

(v/calculation "c14-015" "networks" "c14" 14 (get-in m/units ["c14" :models 14]) r14)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p15 (atom (v/initial (get-in m/units ["c14" :models 15]))))

(v/parameters #'!p15 "c14-016" (get-in m/units ["c14" :models 15]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r15 (v/solve (get-in m/units ["c14" :models 15]) @!p15))

(v/graph "c14-016" r15)

(v/calculation "c14-016" "networks" "c14" 15 (get-in m/units ["c14" :models 15]) r15)

(v/note "c14s09")

(v/nav "c14s09")
