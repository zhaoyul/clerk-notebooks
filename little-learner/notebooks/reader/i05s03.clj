^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i05s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "i05s03")

(v/overview "i05s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i05s03"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["i05" :models 4]))))

(v/parameters #'!p4 "i05-005" (get-in m/units ["i05" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["i05" :models 4]) @!p4))

(v/graph "i05-005" r4)

(v/calculation "i05-005" "optimizers" "i05" 4 (get-in m/units ["i05" :models 4]) r4)

(v/fragment material 4)

(v/note "i05s03")

(v/nav "i05s03")
