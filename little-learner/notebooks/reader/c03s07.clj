^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c03s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c03s07")

(v/overview "c03s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c03s07"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p14 (atom (v/initial (get-in m/units ["c03" :models 14]))))

(v/parameters #'!p14 "c03-015" (get-in m/units ["c03" :models 14]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r14 (v/solve (get-in m/units ["c03" :models 14]) @!p14))

(v/graph "c03-015" r14)

(v/calculation "c03-015" "foundations" "c03" 14 (get-in m/units ["c03" :models 14]) r14)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p15 (atom (v/initial (get-in m/units ["c03" :models 15]))))

(v/parameters #'!p15 "c03-016" (get-in m/units ["c03" :models 15]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r15 (v/solve (get-in m/units ["c03" :models 15]) @!p15))

(v/graph "c03-016" r15)

(v/calculation "c03-016" "foundations" "c03" 15 (get-in m/units ["c03" :models 15]) r15)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p16 (atom (v/initial (get-in m/units ["c03" :models 16]))))

(v/parameters #'!p16 "c03-017" (get-in m/units ["c03" :models 16]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r16 (v/solve (get-in m/units ["c03" :models 16]) @!p16))

(v/graph "c03-017" r16)

(v/calculation "c03-017" "foundations" "c03" 16 (get-in m/units ["c03" :models 16]) r16)

(v/fragment material 5)

(v/fragment material 6)

(v/note "c03s07")

(v/nav "c03s07")
