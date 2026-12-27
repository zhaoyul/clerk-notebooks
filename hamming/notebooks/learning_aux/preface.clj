^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning-aux.preface
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/front-nav "preface")

;; # 学习的艺术 · 前言

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/auxiliary "preface"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

(p/prose material 7)

(p/prose material 8)

(p/prose material 9)

(p/prose material 10)

(l/front-nav "preface")
