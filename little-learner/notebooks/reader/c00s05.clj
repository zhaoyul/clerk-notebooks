^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c00s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c00s05")

(v/overview "c00s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c00s05"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c00" :models 7]))))

(v/parameters #'!p7 "c00-008" (get-in m/units ["c00" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c00" :models 7]) @!p7))

(v/graph "c00-008" r7)

(v/calculation "c00-008" "foundations" "c00" 7 (get-in m/units ["c00" :models 7]) r7)

(v/fragment material 6)

(v/fragment material 7)

(v/fragment material 8)

(v/note "c00s05")

(v/nav "c00s05")
