^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs06")

(v/overview "appbs06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs06"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["appb" :models 9]))))

(v/parameters #'!p9 "appb-010" (get-in m/units ["appb" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["appb" :models 9]) @!p9))

(v/graph "appb-010" r9)

(v/calculation "appb-010" "appendix" "appb" 9 (get-in m/units ["appb" :models 9]) r9)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["appb" :models 10]))))

(v/parameters #'!p10 "appb-011" (get-in m/units ["appb" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["appb" :models 10]) @!p10))

(v/graph "appb-011" r10)

(v/calculation "appb-011" "appendix" "appb" 10 (get-in m/units ["appb" :models 10]) r10)

(v/fragment material 7)

(v/note "appbs06")

(v/nav "appbs06")
