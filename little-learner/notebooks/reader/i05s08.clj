^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i05s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "i05s08")

(v/overview "i05s08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i05s08"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["i05" :models 11]))))

(v/parameters #'!p11 "i05-012" (get-in m/units ["i05" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["i05" :models 11]) @!p11))

(v/graph "i05-012" r11)

(v/calculation "i05-012" "optimizers" "i05" 11 (get-in m/units ["i05" :models 11]) r11)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["i05" :models 12]))))

(v/parameters #'!p12 "i05-013" (get-in m/units ["i05" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["i05" :models 12]) @!p12))

(v/graph "i05-013" r12)

(v/calculation "i05-013" "optimizers" "i05" 12 (get-in m/units ["i05" :models 12]) r12)

(v/fragment material 4)

(v/note "i05s08")

(v/nav "i05s08")
