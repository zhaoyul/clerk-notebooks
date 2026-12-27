^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c04s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c04s07")

(v/overview "c04s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c04s07"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p13 (atom (v/initial (get-in m/units ["c04" :models 13]))))

(v/parameters #'!p13 "c04-014" (get-in m/units ["c04" :models 13]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r13 (v/solve (get-in m/units ["c04" :models 13]) @!p13))

(v/graph "c04-014" r13)

(v/calculation "c04-014" "foundations" "c04" 13 (get-in m/units ["c04" :models 13]) r13)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

(v/note "c04s07")

(v/nav "c04s07")
