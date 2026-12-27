^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i03s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "i03s02")

(v/overview "i03s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i03s02"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["i03" :models 1]))))

(v/parameters #'!p1 "i03-002" (get-in m/units ["i03" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["i03" :models 1]) @!p1))

(v/graph "i03-002" r1)

(v/calculation "i03-002" "foundations" "i03" 1 (get-in m/units ["i03" :models 1]) r1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["i03" :models 2]))))

(v/parameters #'!p2 "i03-003" (get-in m/units ["i03" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["i03" :models 2]) @!p2))

(v/graph "i03-003" r2)

(v/calculation "i03-003" "foundations" "i03" 2 (get-in m/units ["i03" :models 2]) r2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["i03" :models 3]))))

(v/parameters #'!p3 "i03-004" (get-in m/units ["i03" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["i03" :models 3]) @!p3))

(v/graph "i03-004" r3)

(v/calculation "i03-004" "foundations" "i03" 3 (get-in m/units ["i03" :models 3]) r3)

(v/note "i03s02")

(v/nav "i03s02")
