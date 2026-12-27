^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c10s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c10s07")

(v/overview "c10s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c10s07"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["c10" :models 11]))))

(v/parameters #'!p11 "c10-012" (get-in m/units ["c10" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["c10" :models 11]) @!p11))

(v/graph "c10-012" r11)

(v/calculation "c10-012" "optimizers" "c10" 11 (get-in m/units ["c10" :models 11]) r11)

(v/fragment material 2)

(v/fragment material 3)

(v/note "c10s07")

(v/nav "c10s07")
