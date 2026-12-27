^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l03s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l03 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L03.08")

;; # 3.8 从逻辑门到取指循环

(l/overview "L03.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L03.08"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b043 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b043 "L03-043" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r043 (p/solve (nth m/models 14) @!b043))

(l/graph "L03-043" r043)

(l/calculation "L03-043" 14 r043)

(p/prose material 2)

(l/source material 3)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

(p/prose material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b049 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b049 "L03-049" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r049 (p/solve (nth m/models 15) @!b049))

(l/graph "L03-049" r049)

(l/calculation "L03-049" 15 r049)

(l/note "L03.08")

(l/nav "L03.08")
