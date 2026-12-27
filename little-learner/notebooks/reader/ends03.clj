^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.ends03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "ends03")

(v/overview "ends03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "ends03"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["end" :models 7]))))

(v/parameters #'!p7 "end-008" (get-in m/units ["end" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["end" :models 7]) @!p7))

(v/graph "end-008" r7)

(v/calculation "end-008" "appendix" "end" 7 (get-in m/units ["end" :models 7]) r7)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["end" :models 8]))))

(v/parameters #'!p8 "end-009" (get-in m/units ["end" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["end" :models 8]) @!p8))

(v/graph "end-009" r8)

(v/calculation "end-009" "appendix" "end" 8 (get-in m/units ["end" :models 8]) r8)

(v/note "ends03")

(v/nav "ends03")
