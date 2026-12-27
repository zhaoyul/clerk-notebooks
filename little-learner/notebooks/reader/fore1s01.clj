^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.fore1s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]))

(v/setup)

(v/nav "fore1s01")

(v/overview "fore1s01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "fore1s01"))

(v/fragment material 0)

(v/note "fore1s01")

(v/nav "fore1s01")
