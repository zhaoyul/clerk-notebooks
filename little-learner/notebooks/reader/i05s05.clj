^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i05s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "i05s05")

(v/overview "i05s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i05s05"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["i05" :models 6]))))

(v/parameters #'!p6 "i05-007" (get-in m/units ["i05" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["i05" :models 6]) @!p6))

(v/graph "i05-007" r6)

(v/calculation "i05-007" "optimizers" "i05" 6 (get-in m/units ["i05" :models 6]) r6)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["i05" :models 7]))))

(v/parameters #'!p7 "i05-008" (get-in m/units ["i05" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["i05" :models 7]) @!p7))

(v/graph "i05-008" r7)

(v/calculation "i05-008" "optimizers" "i05" 7 (get-in m/units ["i05" :models 7]) r7)

(v/fragment material 4)

(v/note "i05s05")

(v/nav "i05s05")
