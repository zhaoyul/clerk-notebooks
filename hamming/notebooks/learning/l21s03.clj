^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l21s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l21 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L21.03")

;; # 21.3 光路, 包层与渐变折射率

(l/overview "L21.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L21.03"))

(p/prose material 0)

(l/source material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b008 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b008 "L21-008" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r008 (p/solve (nth m/models 3) @!b008))

(l/graph "L21-008" r008)

(l/calculation "L21-008" 3 r008)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b010 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b010 "L21-010" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r010 (p/solve (nth m/models 4) @!b010))

(l/graph "L21-010" r010)

(l/calculation "L21-010" 4 r010)

(p/prose material 4)

(l/source material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b012 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b012 "L21-012" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r012 (p/solve (nth m/models 5) @!b012))

(l/graph "L21-012" r012)

(l/calculation "L21-012" 5 r012)

(l/note "L21.03")

(l/nav "L21.03")
