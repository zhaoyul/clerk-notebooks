(ns hamming.sim
  "重复同一串均匀变量, 单独考察径向采样对三角形面积的影响.")

(defn triangles [n seed area-uniform?]
  (let [m 2147483647
        stream (rest (iterate #(mod (* 48271 %) m) (long seed)))
        point (fn [[u v]]
                (let [z (/ u (double m)) angle (* 2.0 Math/PI (/ v (double m)))
                      r (if area-uniform? (Math/sqrt z) z)]
                  [(* r (Math/cos angle)) (* r (Math/sin angle))]))]
    (->> stream
         (partition 2)
         (map point)
         (partition 3)
         (take n)
         (map (fn [[[x y] [a b] [c d]]]
                (* 0.5 (abs (- (* (- a x) (- d y))
                               (* (- b y) (- c x))))))))))
