(ns emmy.paint
  "二维画布上的公共笔触, 坐标轴和读数."
  (:require [emmy.geometry :as g]))

(def mint "#54f2cf")
(def ice "#8adfff")
(def gold "#ffb76b")
(def rose "#ff799f")
(def violet "#b196ff")
(def paper "#eaf6f9")
(def muted "#89a4b7")
(def grid "rgba(138,184,208,.14)")
(def mono "ui-monospace, Menlo, Consolas, monospace")
(def sans "'PingFang SC', 'Hiragino Sans GB', 'Heiti TC', 'Menlo', 'Microsoft YaHei', 'Noto Sans CJK SC', sans-serif")

(defn fmt
  ([x] (fmt x 2))
  ([x n] (if (js/Number.isFinite x) (.toFixed x n) "—")))

(defn path!
  ([ctx pts color width] (path! ctx pts color width nil))
  ([ctx pts color width fill]
   (when (seq pts)
     (.beginPath ctx)
     (.moveTo ctx (ffirst pts) (second (first pts)))
     (doseq [[x y] (rest pts)] (.lineTo ctx x y))
     (when fill
       (.closePath ctx)
       (set! (.-fillStyle ctx) fill)
       (.fill ctx))
     (when (pos? width)
       (set! (.-strokeStyle ctx) color)
       (set! (.-lineWidth ctx) width)
       (.stroke ctx)))))

(defn line! [ctx p q color width]
  (.beginPath ctx)
  (.moveTo ctx (first p) (second p))
  (.lineTo ctx (first q) (second q))
  (set! (.-strokeStyle ctx) color)
  (set! (.-lineWidth ctx) width)
  (.stroke ctx))

(defn rect! [ctx x y w h color]
  (set! (.-fillStyle ctx) color)
  (.fillRect ctx x y w h))

(defn circle! [ctx [x y] r color]
  (.beginPath ctx)
  (.arc ctx x y r 0 g/tau)
  (set! (.-fillStyle ctx) color)
  (.fill ctx))

(defn text!
  ([ctx s x y color] (text! ctx s x y color 12 "left" mono))
  ([ctx s x y color px align font]
   (set! (.-textAlign ctx) align)
   (set! (.-textBaseline ctx) "middle")
   (set! (.-font ctx) (str px "px " font))
   (set! (.-fillStyle ctx) color)
   (.fillText ctx (str s) x y)))

(defn label! [ctx s x y color]
  (text! ctx s x y color 12 "left" sans))

(defn glow! [ctx [x y] radius color]
  (let [gradient (.createRadialGradient ctx x y 0 x y radius)]
    (.addColorStop gradient 0 (str color "57"))
    (.addColorStop gradient 0.34 (str color "1b"))
    (.addColorStop gradient 1 (str color "00"))
    (circle! ctx [x y] radius gradient)))

(defn ball! [ctx [x y :as pos] r color]
  (let [gradient (.createRadialGradient ctx (- x (* 0.27 r)) (- y (* 0.36 r)) 0 x y r)]
    (.addColorStop gradient 0 "#ffffff")
    (.addColorStop gradient 0.4 color)
    (.addColorStop gradient 0.92 (str color "b0"))
    (.addColorStop gradient 1 "#eaf9ff")
    (glow! ctx pos (* 4.9 r) color)
    (circle! ctx pos r gradient)))

(defn trail!
  "分段渐隐, 跳过周期坐标跨边界的线段."
  [ctx points color width max-jump]
  (let [n (count points)]
    (doseq [i (range 1 n)
            :let [[x y :as a] (nth points (dec i))
                  [u v :as b] (nth points i)
                  t (/ i n)]
            :when (and (< (g/abs (- x u)) max-jump) (< (g/abs (- y v)) max-jump))]
      (set! (.-globalAlpha ctx) (* t t))
      (line! ctx a b color (+ 0.4 (* t width))))
    (set! (.-globalAlpha ctx) 1)))

(defn clip! [ctx [x y w h] f]
  (.save ctx)
  (.beginPath ctx)
  (.rect ctx x y w h)
  (.clip ctx)
  (f)
  (.restore ctx))

(defn backdrop! [ctx w h]
  (let [l (max w h)
        bg (.createRadialGradient ctx (* w 0.44) (* h 0.4) 0 (* w 0.47) (* h 0.5) (* 0.69 l))]
    (.addColorStop bg 0 "#132d40")
    (.addColorStop bg 0.63 "#0a1828")
    (.addColorStop bg 1 "#081320")
    (rect! ctx 0 0 w h bg))
  (doseq [x (range 12 w 24) y (range 12 h 24)]
    (rect! ctx x y 1 1 "rgba(128,175,198,.18)")))

(defn configure! [canvas width height dpr]
  (let [ctx (.getContext canvas "2d")
        w (js/Math.round (* dpr width)) h (js/Math.round (* dpr height))]
    (when (or (not= w (.-width canvas)) (not= h (.-height canvas)))
      (set! (.-width canvas) w)
      (set! (.-height canvas) h))
    (.setTransform ctx dpr 0 0 dpr 0 0)
    (set! (.-lineCap ctx) "round")
    (set! (.-lineJoin ctx) "round")
    ctx))

(defn arrow! [ctx [x y :as p] [u v :as end] color label]
  (let [a (js/Math.atan2 (- v y) (- u x))
        tip (fn [offset length]
              [(- u (* length (g/cos (+ a offset)))) (- v (* length (g/sin (+ a offset))))])]
    (line! ctx p end color 2.4)
    (path! ctx [end (tip 0.45 10) (tip -0.45 10)] color 1 color)
    (text! ctx label (+ u (* 14 (g/cos a))) (+ v (* 14 (g/sin a))) color 14 "center" mono)))
