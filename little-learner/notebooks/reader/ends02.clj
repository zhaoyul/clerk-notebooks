^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.ends02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "ends02")

(v/overview "ends02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "ends02"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["end" :models 3]))))

(v/parameters #'!p3 "end-004" (get-in m/units ["end" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["end" :models 3]) @!p3))

(v/graph "end-004" r3)

(v/calculation "end-004" "appendix" "end" 3 (get-in m/units ["end" :models 3]) r3)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["end" :models 4]))))

(v/parameters #'!p4 "end-005" (get-in m/units ["end" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["end" :models 4]) @!p4))

(v/graph "end-005" r4)

(v/calculation "end-005" "appendix" "end" 4 (get-in m/units ["end" :models 4]) r4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["end" :models 5]))))

(v/parameters #'!p5 "end-006" (get-in m/units ["end" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["end" :models 5]) @!p5))

(v/graph "end-006" r5)

(v/calculation "end-006" "appendix" "end" 5 (get-in m/units ["end" :models 5]) r5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["end" :models 6]))))

(v/parameters #'!p6 "end-007" (get-in m/units ["end" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["end" :models 6]) @!p6))

(v/graph "end-007" r6)

(v/calculation "end-007" "appendix" "end" 6 (get-in m/units ["end" :models 6]) r6)

(v/note "ends02")

(v/nav "ends02")
