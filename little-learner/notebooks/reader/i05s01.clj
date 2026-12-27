^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i05s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "i05s01")

(v/overview "i05s01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i05s01"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["i05" :models 0]))))

(v/parameters #'!p0 "i05-001" (get-in m/units ["i05" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["i05" :models 0]) @!p0))

(v/graph "i05-001" r0)

(v/calculation "i05-001" "optimizers" "i05" 0 (get-in m/units ["i05" :models 0]) r0)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["i05" :models 1]))))

(v/parameters #'!p1 "i05-002" (get-in m/units ["i05" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["i05" :models 1]) @!p1))

(v/graph "i05-002" r1)

(v/calculation "i05-002" "optimizers" "i05" 1 (get-in m/units ["i05" :models 1]) r1)

(v/note "i05s01")

(v/nav "i05s01")
