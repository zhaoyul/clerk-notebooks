^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appas08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appas08")

(v/overview "appas08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appas08"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p15 (atom (v/initial (get-in m/units ["appa" :models 15]))))

(v/parameters #'!p15 "appa-016" (get-in m/units ["appa" :models 15]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r15 (v/solve (get-in m/units ["appa" :models 15]) @!p15))

(v/graph "appa-016" r15)

(v/calculation "appa-016" "appendix" "appa" 15 (get-in m/units ["appa" :models 15]) r15)

(v/fragment material 6)

(v/fragment material 7)

(v/fragment material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p16 (atom (v/initial (get-in m/units ["appa" :models 16]))))

(v/parameters #'!p16 "appa-017" (get-in m/units ["appa" :models 16]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r16 (v/solve (get-in m/units ["appa" :models 16]) @!p16))

(v/graph "appa-017" r16)

(v/calculation "appa-017" "appendix" "appa" 16 (get-in m/units ["appa" :models 16]) r16)

(v/fragment material 9)

(v/fragment material 10)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p17 (atom (v/initial (get-in m/units ["appa" :models 17]))))

(v/parameters #'!p17 "appa-018" (get-in m/units ["appa" :models 17]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r17 (v/solve (get-in m/units ["appa" :models 17]) @!p17))

(v/graph "appa-018" r17)

(v/calculation "appa-018" "appendix" "appa" 17 (get-in m/units ["appa" :models 17]) r17)

(v/note "appas08")

(v/nav "appas08")
