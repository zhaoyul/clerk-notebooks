^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c00s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c00s03")

(v/overview "c00s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c00s03"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["c00" :models 3]))))

(v/parameters #'!p3 "c00-004" (get-in m/units ["c00" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["c00" :models 3]) @!p3))

(v/graph "c00-004" r3)

(v/calculation "c00-004" "foundations" "c00" 3 (get-in m/units ["c00" :models 3]) r3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["c00" :models 4]))))

(v/parameters #'!p4 "c00-005" (get-in m/units ["c00" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["c00" :models 4]) @!p4))

(v/graph "c00-005" r4)

(v/calculation "c00-005" "foundations" "c00" 4 (get-in m/units ["c00" :models 4]) r4)

(v/note "c00s03")

(v/nav "c00s03")
