^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c13s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c13s08")

(v/overview "c13s08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c13s08"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p14 (atom (v/initial (get-in m/units ["c13" :models 14]))))

(v/parameters #'!p14 "c13-015" (get-in m/units ["c13" :models 14]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r14 (v/solve (get-in m/units ["c13" :models 14]) @!p14))

(v/graph "c13-015" r14)

(v/calculation "c13-015" "networks" "c13" 14 (get-in m/units ["c13" :models 14]) r14)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p15 (atom (v/initial (get-in m/units ["c13" :models 15]))))

(v/parameters #'!p15 "c13-016" (get-in m/units ["c13" :models 15]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r15 (v/solve (get-in m/units ["c13" :models 15]) @!p15))

(v/graph "c13-016" r15)

(v/calculation "c13-016" "networks" "c13" 15 (get-in m/units ["c13" :models 15]) r15)

(v/note "c13s08")

(v/nav "c13s08")
