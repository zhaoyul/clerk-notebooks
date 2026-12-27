(ns hamming.learn.core
  "Chapter data form the table of contents and bind each interactive example to one source block.")
(defn lab [after title hint params f]
  {:after after :title title :hint hint :kind :lab :params params
   :run (fn [args]
          (f (mapv (fn [[_ lo hi step init] x]
                     (let [z (max lo (min hi x))]
                       (if (every? integer? [lo hi step init])
                         (Math/round (double z)) (double z))))
                   params args)))})
(defn scenario [after title hint prompt choices]
  {:after after :title title :hint hint :kind :scenario :prompt prompt :choices choices
   :params [[prompt 0 (dec (count choices)) 1 0]]
   :run (fn [[idx]]
          (let [i (int idx) [name action effect why] (nth choices i)]
            {:selected i :choice name :action action
             :steps [["推演后果" effect] ["检验依据与局限" why]]
             :alternatives (mapv (fn [[n a e _]] [n a e]) choices)}))})
(defn id [chapter block]
  (str chapter "-" (format "%03d" (long block))))
