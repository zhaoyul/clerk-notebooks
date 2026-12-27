^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.covers01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]))

(v/setup)

(v/nav "covers01")

(v/overview "covers01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "covers01"))

(v/fragment material 0)

(v/note "covers01")

(v/nav "covers01")
