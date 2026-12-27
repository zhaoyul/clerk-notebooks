^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i02s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "i02s03")

(v/overview "i02s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i02s03"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["i02" :models 3]))))

(v/parameters #'!p3 "i02-004" (get-in m/units ["i02" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["i02" :models 3]) @!p3))

(v/graph "i02-004" r3)

(v/calculation "i02-004" "foundations" "i02" 3 (get-in m/units ["i02" :models 3]) r3)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["i02" :models 4]))))

(v/parameters #'!p4 "i02-005" (get-in m/units ["i02" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["i02" :models 4]) @!p4))

(v/graph "i02-005" r4)

(v/calculation "i02-005" "foundations" "i02" 4 (get-in m/units ["i02" :models 4]) r4)

(v/fragment material 5)

(v/note "i02s03")

(v/nav "i02s03")
