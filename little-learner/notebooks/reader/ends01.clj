^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.ends01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "ends01")

(v/overview "ends01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "ends01"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["end" :models 0]))))

(v/parameters #'!p0 "end-001" (get-in m/units ["end" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["end" :models 0]) @!p0))

(v/graph "end-001" r0)

(v/calculation "end-001" "appendix" "end" 0 (get-in m/units ["end" :models 0]) r0)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["end" :models 1]))))

(v/parameters #'!p1 "end-002" (get-in m/units ["end" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["end" :models 1]) @!p1))

(v/graph "end-002" r1)

(v/calculation "end-002" "appendix" "end" 1 (get-in m/units ["end" :models 1]) r1)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["end" :models 2]))))

(v/parameters #'!p2 "end-003" (get-in m/units ["end" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["end" :models 2]) @!p2))

(v/graph "end-003" r2)

(v/calculation "end-003" "appendix" "end" 2 (get-in m/units ["end" :models 2]) r2)

(v/note "ends01")

(v/nav "ends01")
