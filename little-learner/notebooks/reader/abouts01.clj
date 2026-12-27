^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.abouts01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]))

(v/setup)

(v/nav "abouts01")

(v/overview "abouts01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "abouts01"))

(v/fragment material 0)

(v/note "abouts01")

(v/nav "abouts01")
