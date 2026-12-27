^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c05s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c05s07")

(v/overview "c05s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c05s07"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p14 (atom (v/initial (get-in m/units ["c05" :models 14]))))

(v/parameters #'!p14 "c05-015" (get-in m/units ["c05" :models 14]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r14 (v/solve (get-in m/units ["c05" :models 14]) @!p14))

(v/graph "c05-015" r14)

(v/calculation "c05-015" "foundations" "c05" 14 (get-in m/units ["c05" :models 14]) r14)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p15 (atom (v/initial (get-in m/units ["c05" :models 15]))))

(v/parameters #'!p15 "c05-016" (get-in m/units ["c05" :models 15]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r15 (v/solve (get-in m/units ["c05" :models 15]) @!p15))

(v/graph "c05-016" r15)

(v/calculation "c05-016" "foundations" "c05" 15 (get-in m/units ["c05" :models 15]) r15)

(v/fragment material 4)

(v/fragment material 5)

(v/note "c05s07")

(v/nav "c05s07")
