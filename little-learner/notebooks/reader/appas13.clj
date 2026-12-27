^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appas13
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appas13")

(v/overview "appas13")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appas13"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p27 (atom (v/initial (get-in m/units ["appa" :models 27]))))

(v/parameters #'!p27 "appa-028" (get-in m/units ["appa" :models 27]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r27 (v/solve (get-in m/units ["appa" :models 27]) @!p27))

(v/graph "appa-028" r27)

(v/calculation "appa-028" "appendix" "appa" 27 (get-in m/units ["appa" :models 27]) r27)

(v/note "appas13")

(v/nav "appas13")
