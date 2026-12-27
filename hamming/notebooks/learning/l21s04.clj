^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l21s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l21 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L21.04")

;; # 21.4 模式, 熔接和光放大

(l/overview "L21.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L21.04"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b014 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b014 "L21-014" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r014 (p/solve (nth m/models 6) @!b014))

(l/graph "L21-014" r014)

(l/calculation "L21-014" 6 r014)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b015 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b015 "L21-015" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r015 (p/solve (nth m/models 7) @!b015))

(l/graph "L21-015" r015)

(l/calculation "L21-015" 7 r015)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b016 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b016 "L21-016" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r016 (p/solve (nth m/models 8) @!b016))

(l/graph "L21-016" r016)

(l/calculation "L21-016" 8 r016)

(p/prose material 4)

(l/note "L21.04")

(l/nav "L21.04")
