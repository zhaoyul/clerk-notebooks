^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c04s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c04s08")

(v/overview "c04s08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c04s08"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p14 (atom (v/initial (get-in m/units ["c04" :models 14]))))

(v/parameters #'!p14 "c04-015" (get-in m/units ["c04" :models 14]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r14 (v/solve (get-in m/units ["c04" :models 14]) @!p14))

(v/graph "c04-015" r14)

(v/calculation "c04-015" "foundations" "c04" 14 (get-in m/units ["c04" :models 14]) r14)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p15 (atom (v/initial (get-in m/units ["c04" :models 15]))))

(v/parameters #'!p15 "c04-016" (get-in m/units ["c04" :models 15]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r15 (v/solve (get-in m/units ["c04" :models 15]) @!p15))

(v/graph "c04-016" r15)

(v/calculation "c04-016" "foundations" "c04" 15 (get-in m/units ["c04" :models 15]) r15)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p16 (atom (v/initial (get-in m/units ["c04" :models 16]))))

(v/parameters #'!p16 "c04-017" (get-in m/units ["c04" :models 16]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r16 (v/solve (get-in m/units ["c04" :models 16]) @!p16))

(v/graph "c04-017" r16)

(v/calculation "c04-017" "foundations" "c04" 16 (get-in m/units ["c04" :models 16]) r16)

(v/fragment material 5)

(v/fragment material 6)

(v/note "c04s08")

(v/nav "c04s08")
