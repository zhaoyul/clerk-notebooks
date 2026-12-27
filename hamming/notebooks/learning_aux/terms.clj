^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning-aux.terms
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/front-nav "terms")

;; # 学习的艺术 · 索引

;; 按原书索引顺序排列, 括号内是原书页码. 点击条目右侧的小节即可跳到译文中的相应段落.

(l/term-index)

(l/front-nav "terms")
