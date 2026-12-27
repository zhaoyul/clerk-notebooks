^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c02s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c02s07")

(v/overview "c02s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c02s07"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p13 (atom (v/initial (get-in m/units ["c02" :models 13]))))

(v/parameters #'!p13 "c02-014" (get-in m/units ["c02" :models 13]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r13 (v/solve (get-in m/units ["c02" :models 13]) @!p13))

(v/graph "c02-014" r13)

(v/calculation "c02-014" "foundations" "c02" 13 (get-in m/units ["c02" :models 13]) r13)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

(v/fragment material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p14 (atom (v/initial (get-in m/units ["c02" :models 14]))))

(v/parameters #'!p14 "c02-015" (get-in m/units ["c02" :models 14]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r14 (v/solve (get-in m/units ["c02" :models 14]) @!p14))

(v/graph "c02-015" r14)

(v/calculation "c02-015" "foundations" "c02" 14 (get-in m/units ["c02" :models 14]) r14)

(v/fragment material 9)

(v/fragment material 10)

(v/fragment material 11)

(v/note "c02s07")

(v/nav "c02s07")
