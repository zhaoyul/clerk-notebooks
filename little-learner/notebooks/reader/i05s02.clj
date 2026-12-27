^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i05s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "i05s02")

(v/overview "i05s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i05s02"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["i05" :models 2]))))

(v/parameters #'!p2 "i05-003" (get-in m/units ["i05" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["i05" :models 2]) @!p2))

(v/graph "i05-003" r2)

(v/calculation "i05-003" "optimizers" "i05" 2 (get-in m/units ["i05" :models 2]) r2)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["i05" :models 3]))))

(v/parameters #'!p3 "i05-004" (get-in m/units ["i05" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["i05" :models 3]) @!p3))

(v/graph "i05-004" r3)

(v/calculation "i05-004" "optimizers" "i05" 3 (get-in m/units ["i05" :models 3]) r3)

(v/fragment material 6)

(v/note "i05s02")

(v/nav "i05s02")
