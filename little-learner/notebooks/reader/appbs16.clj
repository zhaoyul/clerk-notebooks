^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs16
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs16")

(v/overview "appbs16")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs16"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p27 (atom (v/initial (get-in m/units ["appb" :models 27]))))

(v/parameters #'!p27 "appb-028" (get-in m/units ["appb" :models 27]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r27 (v/solve (get-in m/units ["appb" :models 27]) @!p27))

(v/graph "appb-028" r27)

(v/calculation "appb-028" "appendix" "appb" 27 (get-in m/units ["appb" :models 27]) r27)

(v/fragment material 3)

(v/note "appbs16")

(v/nav "appbs16")
