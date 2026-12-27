^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appas02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appas02")

(v/overview "appas02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appas02"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["appa" :models 1]))))

(v/parameters #'!p1 "appa-002" (get-in m/units ["appa" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["appa" :models 1]) @!p1))

(v/graph "appa-002" r1)

(v/calculation "appa-002" "appendix" "appa" 1 (get-in m/units ["appa" :models 1]) r1)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["appa" :models 2]))))

(v/parameters #'!p2 "appa-003" (get-in m/units ["appa" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["appa" :models 2]) @!p2))

(v/graph "appa-003" r2)

(v/calculation "appa-003" "appendix" "appa" 2 (get-in m/units ["appa" :models 2]) r2)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["appa" :models 3]))))

(v/parameters #'!p3 "appa-004" (get-in m/units ["appa" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["appa" :models 3]) @!p3))

(v/graph "appa-004" r3)

(v/calculation "appa-004" "appendix" "appa" 3 (get-in m/units ["appa" :models 3]) r3)

(v/fragment material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["appa" :models 4]))))

(v/parameters #'!p4 "appa-005" (get-in m/units ["appa" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["appa" :models 4]) @!p4))

(v/graph "appa-005" r4)

(v/calculation "appa-005" "appendix" "appa" 4 (get-in m/units ["appa" :models 4]) r4)

(v/note "appas02")

(v/nav "appas02")
