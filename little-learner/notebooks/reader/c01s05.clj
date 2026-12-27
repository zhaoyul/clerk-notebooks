^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c01s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c01s05")

(v/overview "c01s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c01s05"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c01" :models 9]))))

(v/parameters #'!p9 "c01-010" (get-in m/units ["c01" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c01" :models 9]) @!p9))

(v/graph "c01-010" r9)

(v/calculation "c01-010" "foundations" "c01" 9 (get-in m/units ["c01" :models 9]) r9)

(v/fragment material 4)

(v/note "c01s05")

(v/nav "c01s05")
