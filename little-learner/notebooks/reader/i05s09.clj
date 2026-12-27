^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i05s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "i05s09")

(v/overview "i05s09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i05s09"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p13 (atom (v/initial (get-in m/units ["i05" :models 13]))))

(v/parameters #'!p13 "i05-014" (get-in m/units ["i05" :models 13]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r13 (v/solve (get-in m/units ["i05" :models 13]) @!p13))

(v/graph "i05-014" r13)

(v/calculation "i05-014" "optimizers" "i05" 13 (get-in m/units ["i05" :models 13]) r13)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p14 (atom (v/initial (get-in m/units ["i05" :models 14]))))

(v/parameters #'!p14 "i05-015" (get-in m/units ["i05" :models 14]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r14 (v/solve (get-in m/units ["i05" :models 14]) @!p14))

(v/graph "i05-015" r14)

(v/calculation "i05-015" "optimizers" "i05" 14 (get-in m/units ["i05" :models 14]) r14)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p15 (atom (v/initial (get-in m/units ["i05" :models 15]))))

(v/parameters #'!p15 "i05-016" (get-in m/units ["i05" :models 15]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r15 (v/solve (get-in m/units ["i05" :models 15]) @!p15))

(v/graph "i05-016" r15)

(v/calculation "i05-016" "optimizers" "i05" 15 (get-in m/units ["i05" :models 15]) r15)

(v/fragment material 5)

(v/fragment material 6)

(v/note "i05s09")

(v/nav "i05s09")
