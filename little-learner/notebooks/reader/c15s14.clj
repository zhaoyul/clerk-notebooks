^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s14
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s14")

(v/overview "c15s14")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s14"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p26 (atom (v/initial (get-in m/units ["c15" :models 26]))))

(v/parameters #'!p26 "c15-027" (get-in m/units ["c15" :models 26]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r26 (v/solve (get-in m/units ["c15" :models 26]) @!p26))

(v/graph "c15-027" r26)

(v/calculation "c15-027" "networks" "c15" 26 (get-in m/units ["c15" :models 26]) r26)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p27 (atom (v/initial (get-in m/units ["c15" :models 27]))))

(v/parameters #'!p27 "c15-028" (get-in m/units ["c15" :models 27]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r27 (v/solve (get-in m/units ["c15" :models 27]) @!p27))

(v/graph "c15-028" r27)

(v/calculation "c15-028" "networks" "c15" 27 (get-in m/units ["c15" :models 27]) r27)

(v/note "c15s14")

(v/nav "c15s14")
