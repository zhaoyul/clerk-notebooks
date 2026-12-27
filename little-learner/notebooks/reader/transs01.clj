^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.transs01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "transs01")

(v/overview "transs01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "transs01"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["trans" :models 0]))))

(v/parameters #'!p0 "trans-001" (get-in m/units ["trans" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["trans" :models 0]) @!p0))

(v/graph "trans-001" r0)

(v/calculation "trans-001" "appendix" "trans" 0 (get-in m/units ["trans" :models 0]) r0)

(v/note "transs01")

(v/nav "transs01")
