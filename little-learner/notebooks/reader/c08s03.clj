^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c08s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c08s03")

(v/overview "c08s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c08s03"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["c08" :models 3]))))

(v/parameters #'!p3 "c08-004" (get-in m/units ["c08" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["c08" :models 3]) @!p3))

(v/graph "c08-004" r3)

(v/calculation "c08-004" "optimizers" "c08" 3 (get-in m/units ["c08" :models 3]) r3)

(v/fragment material 5)

(v/note "c08s03")

(v/nav "c08s03")
