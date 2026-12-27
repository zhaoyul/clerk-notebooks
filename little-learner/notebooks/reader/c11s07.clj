^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c11s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c11s07")

(v/overview "c11s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c11s07"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["c11" :models 10]))))

(v/parameters #'!p10 "c11-011" (get-in m/units ["c11" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["c11" :models 10]) @!p10))

(v/graph "c11-011" r10)

(v/calculation "c11-011" "optimizers" "c11" 10 (get-in m/units ["c11" :models 10]) r10)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["c11" :models 11]))))

(v/parameters #'!p11 "c11-012" (get-in m/units ["c11" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["c11" :models 11]) @!p11))

(v/graph "c11-012" r11)

(v/calculation "c11-012" "optimizers" "c11" 11 (get-in m/units ["c11" :models 11]) r11)

(v/note "c11s07")

(v/nav "c11s07")
