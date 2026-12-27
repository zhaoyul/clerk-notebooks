^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c14s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c14s08")

(v/overview "c14s08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c14s08"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p13 (atom (v/initial (get-in m/units ["c14" :models 13]))))

(v/parameters #'!p13 "c14-014" (get-in m/units ["c14" :models 13]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r13 (v/solve (get-in m/units ["c14" :models 13]) @!p13))

(v/graph "c14-014" r13)

(v/calculation "c14-014" "networks" "c14" 13 (get-in m/units ["c14" :models 13]) r13)

(v/fragment material 5)

(v/note "c14s08")

(v/nav "c14s08")
