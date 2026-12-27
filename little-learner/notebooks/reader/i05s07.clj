^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i05s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "i05s07")

(v/overview "i05s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i05s07"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["i05" :models 10]))))

(v/parameters #'!p10 "i05-011" (get-in m/units ["i05" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["i05" :models 10]) @!p10))

(v/graph "i05-011" r10)

(v/calculation "i05-011" "optimizers" "i05" 10 (get-in m/units ["i05" :models 10]) r10)

(v/note "i05s07")

(v/nav "i05s07")
