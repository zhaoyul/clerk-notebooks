^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c02s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c02s03")

(v/overview "c02s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c02s03"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["c02" :models 4]))))

(v/parameters #'!p4 "c02-005" (get-in m/units ["c02" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["c02" :models 4]) @!p4))

(v/graph "c02-005" r4)

(v/calculation "c02-005" "foundations" "c02" 4 (get-in m/units ["c02" :models 4]) r4)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["c02" :models 5]))))

(v/parameters #'!p5 "c02-006" (get-in m/units ["c02" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["c02" :models 5]) @!p5))

(v/graph "c02-006" r5)

(v/calculation "c02-006" "foundations" "c02" 5 (get-in m/units ["c02" :models 5]) r5)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/note "c02s03")

(v/nav "c02s03")
