^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.refss01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]))

(v/setup)

(v/nav "refss01")

(v/overview "refss01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "refss01"))

(v/fragment material 0)

(v/note "refss01")

(v/nav "refss01")
