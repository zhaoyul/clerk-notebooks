^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c07s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c07s07")

(v/overview "c07s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c07s07"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["c07" :models 10]))))

(v/parameters #'!p10 "c07-011" (get-in m/units ["c07" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["c07" :models 10]) @!p10))

(v/graph "c07-011" r10)

(v/calculation "c07-011" "optimizers" "c07" 10 (get-in m/units ["c07" :models 10]) r10)

(v/fragment material 6)

(v/fragment material 7)

(v/note "c07s07")

(v/nav "c07s07")
