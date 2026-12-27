^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning-aux.intro
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/front-nav "intro")

;; # 学习的艺术 · 导论

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/auxiliary "intro"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(l/front-nav "intro")
