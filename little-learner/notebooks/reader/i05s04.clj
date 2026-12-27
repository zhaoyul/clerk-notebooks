^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i05s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "i05s04")

(v/overview "i05s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i05s04"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["i05" :models 5]))))

(v/parameters #'!p5 "i05-006" (get-in m/units ["i05" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["i05" :models 5]) @!p5))

(v/graph "i05-006" r5)

(v/calculation "i05-006" "optimizers" "i05" 5 (get-in m/units ["i05" :models 5]) r5)

(v/note "i05s04")

(v/nav "i05s04")
