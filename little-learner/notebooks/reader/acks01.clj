^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.acks01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]))

(v/setup)

(v/nav "acks01")

(v/overview "acks01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "acks01"))

(v/fragment material 0)

(v/note "acks01")

(v/nav "acks01")
