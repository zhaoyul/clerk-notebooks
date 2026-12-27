^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c14s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c14s10")

(v/overview "c14s10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c14s10"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p16 (atom (v/initial (get-in m/units ["c14" :models 16]))))

(v/parameters #'!p16 "c14-017" (get-in m/units ["c14" :models 16]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r16 (v/solve (get-in m/units ["c14" :models 16]) @!p16))

(v/graph "c14-017" r16)

(v/calculation "c14-017" "networks" "c14" 16 (get-in m/units ["c14" :models 16]) r16)

(v/fragment material 4)

(v/note "c14s10")

(v/nav "c14s10")
