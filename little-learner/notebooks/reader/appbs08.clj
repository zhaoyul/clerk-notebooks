^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs08")

(v/overview "appbs08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs08"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p13 (atom (v/initial (get-in m/units ["appb" :models 13]))))

(v/parameters #'!p13 "appb-014" (get-in m/units ["appb" :models 13]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r13 (v/solve (get-in m/units ["appb" :models 13]) @!p13))

(v/graph "appb-014" r13)

(v/calculation "appb-014" "appendix" "appb" 13 (get-in m/units ["appb" :models 13]) r13)

(v/note "appbs08")

(v/nav "appbs08")
