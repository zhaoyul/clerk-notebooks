^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs10")

(v/overview "appbs10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs10"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p15 (atom (v/initial (get-in m/units ["appb" :models 15]))))

(v/parameters #'!p15 "appb-016" (get-in m/units ["appb" :models 15]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r15 (v/solve (get-in m/units ["appb" :models 15]) @!p15))

(v/graph "appb-016" r15)

(v/calculation "appb-016" "appendix" "appb" 15 (get-in m/units ["appb" :models 15]) r15)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p16 (atom (v/initial (get-in m/units ["appb" :models 16]))))

(v/parameters #'!p16 "appb-017" (get-in m/units ["appb" :models 16]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r16 (v/solve (get-in m/units ["appb" :models 16]) @!p16))

(v/graph "appb-017" r16)

(v/calculation "appb-017" "appendix" "appb" 16 (get-in m/units ["appb" :models 16]) r16)

(v/fragment material 6)

(v/note "appbs10")

(v/nav "appbs10")
