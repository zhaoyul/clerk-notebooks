^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i05s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "i05s06")

(v/overview "i05s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i05s06"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["i05" :models 8]))))

(v/parameters #'!p8 "i05-009" (get-in m/units ["i05" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["i05" :models 8]) @!p8))

(v/graph "i05-009" r8)

(v/calculation "i05-009" "optimizers" "i05" 8 (get-in m/units ["i05" :models 8]) r8)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["i05" :models 9]))))

(v/parameters #'!p9 "i05-010" (get-in m/units ["i05" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["i05" :models 9]) @!p9))

(v/graph "i05-010" r9)

(v/calculation "i05-010" "optimizers" "i05" 9 (get-in m/units ["i05" :models 9]) r9)

(v/note "i05s06")

(v/nav "i05s06")
