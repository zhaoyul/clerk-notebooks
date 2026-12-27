^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.ends04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "ends04")

(v/overview "ends04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "ends04"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["end" :models 9]))))

(v/parameters #'!p9 "end-010" (get-in m/units ["end" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["end" :models 9]) @!p9))

(v/graph "end-010" r9)

(v/calculation "end-010" "appendix" "end" 9 (get-in m/units ["end" :models 9]) r9)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["end" :models 10]))))

(v/parameters #'!p10 "end-011" (get-in m/units ["end" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["end" :models 10]) @!p10))

(v/graph "end-011" r10)

(v/calculation "end-011" "appendix" "end" 10 (get-in m/units ["end" :models 10]) r10)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["end" :models 11]))))

(v/parameters #'!p11 "end-012" (get-in m/units ["end" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["end" :models 11]) @!p11))

(v/graph "end-012" r11)

(v/calculation "end-012" "appendix" "end" 11 (get-in m/units ["end" :models 11]) r11)

(v/note "ends04")

(v/nav "ends04")
