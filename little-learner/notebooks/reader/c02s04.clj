^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c02s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c02s04")

(v/overview "c02s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c02s04"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["c02" :models 6]))))

(v/parameters #'!p6 "c02-007" (get-in m/units ["c02" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["c02" :models 6]) @!p6))

(v/graph "c02-007" r6)

(v/calculation "c02-007" "foundations" "c02" 6 (get-in m/units ["c02" :models 6]) r6)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c02" :models 7]))))

(v/parameters #'!p7 "c02-008" (get-in m/units ["c02" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c02" :models 7]) @!p7))

(v/graph "c02-008" r7)

(v/calculation "c02-008" "foundations" "c02" 7 (get-in m/units ["c02" :models 7]) r7)

(v/fragment material 5)

(v/note "c02s04")

(v/nav "c02s04")
