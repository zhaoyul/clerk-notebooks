(ns hub.guide-render
  "外部 ClojureScript Renderer 示例，由 Clerk 的 :require-cljs true 按需载入浏览器 SCI 环境。
   仅依赖 Clerk 0.18.1158 预加载的 SCI 命名空间。"
  (:require [nextjournal.clerk.render :as render]
            [reagent.core :as r]))

(defn render-tabs
  "多视图 Tab 渲染器。
   配合 clerk/mark-preserve-keys 保留 map 的键顺序与语义，
   使用 render/inspect-presented 把子节点交回 Clerk 渲染管线。"
  [value]
  (let [entries (vec value)
        labels (mapv first entries)]
    (r/with-let [!active (r/atom (first labels))]
      (let [current (if (contains? value @!active) @!active (first labels))
            selected (get value current)]
        [:div.cg-tabs
         (into [:div.cg-tab-bar {:role "tablist"}]
               (for [k labels
                     :let [label (if (keyword? k) (name k) (str k))
                           active? (= k current)]]
                 [:button.cg-tab-btn
                  {:type "button"
                   :role "tab"
                   :aria-selected active?
                   :class (when active? "is-active")
                   :on-click (fn [_] (reset! !active k))}
                  label]))
         [:div.cg-tab-body
          [render/inspect-presented selected]]]))))

(defn- draw-lissajous!
  [canvas {:keys [a b delta color label]} phase]
  (when canvas
    (let [ctx (.getContext canvas "2d")
          w (.-width canvas)
          h (.-height canvas)
          cx (* 0.5 w)
          cy (* 0.5 h)
          rx (* 0.39 w)
          ry (* 0.37 h)
          steps 420]
      (.clearRect ctx 0 0 w h)
      ;; 背景网格
      (set! (.-strokeStyle ctx) "rgba(148, 163, 184, 0.25)")
      (set! (.-lineWidth ctx) 1)
      (.beginPath ctx)
      (.moveTo ctx 0 cy)
      (.lineTo ctx w cy)
      (.moveTo ctx cx 0)
      (.lineTo ctx cx h)
      (.stroke ctx)
      ;; 轨迹曲线
      (set! (.-strokeStyle ctx) (or color "#0f766e"))
      (set! (.-lineWidth ctx) 2.6)
      (set! (.-lineJoin ctx) "round")
      (.beginPath ctx)
      (dotimes [i (inc steps)]
        (let [t (* 2 js/Math.PI (/ i steps))
              x (+ cx (* rx (js/Math.sin (+ (* a t) delta phase))))
              y (+ cy (* ry (js/Math.sin (* b t))))]
          (if (zero? i)
            (.moveTo ctx x y)
            (.lineTo ctx x y))))
      (.stroke ctx)
      ;; 当前相位追踪点
      (let [px (+ cx (* rx (js/Math.sin (+ (* a phase) delta phase))))
            py (+ cy (* ry (js/Math.sin (* b phase))))]
        (set! (.-fillStyle ctx) "#ea580c")
        (.beginPath ctx)
        (.arc ctx px py 5.5 0 (* 2 js/Math.PI))
        (.fill ctx))
      ;; 左上角标签
      (set! (.-fillStyle ctx) "#334155")
      (set! (.-font ctx) "600 12px ui-monospace, SFMono-Regular, Menlo, monospace")
      (.fillText ctx (str (or label "Lissajous") "  a=" a "  b=" b "  φ=" (.toFixed phase 2)) 12 20))))

(defn render-lissajous
  "使用 r/with-let + :ref 管理 Canvas 动画与清理生命周期。
   注意：在 Reagent 组件中用 with-let finally 清理 requestAnimationFrame，避免内存泄漏。"
  [opts]
  (r/with-let [!playing (r/atom true)
               !phase (r/atom 0.0)
               !speed (r/atom 1.0)
               !canvas (r/atom nil)
               !raf (r/atom nil)
               !last-ts (r/atom nil)
               !opts (r/atom opts)
               tick (fn tick [ts]
                      (when-let [prev @!last-ts]
                        (let [dt (min 0.05 (/ (- ts prev) 1000.0))]
                          (when @!playing
                            (swap! !phase #(mod (+ % (* dt @!speed 0.9)) (* 2 js/Math.PI))))))
                      (reset! !last-ts ts)
                      (when-let [el @!canvas]
                        (when (.-isConnected el)
                          (draw-lissajous! el @!opts @!phase)))
                      (reset! !raf (js/requestAnimationFrame tick)))]
    (reset! !opts opts)
    (when-let [el @!canvas]
      (draw-lissajous! el opts @!phase))
    [:div.cg-canvas-card
     [:canvas {:width 560 :height 250
               :style {:width "100%" :height "auto" :display "block" :border-radius "8px" :background "#f8fafc"}
               :ref (fn [el]
                      (reset! !canvas el)
                      (when (and el (nil? @!raf))
                        (reset! !last-ts nil)
                        (reset! !raf (js/requestAnimationFrame tick))))}]
     [:div.cg-canvas-bar
      [:button.cg-btn
       {:type "button"
        :on-click (fn [_] (swap! !playing not))}
       (if @!playing "暂停动画" "继续动画")]
      [:button.cg-btn.cg-btn-ghost
       {:type "button"
        :on-click (fn [_]
                    (reset! !phase 0.0)
                    (when-let [el @!canvas]
                      (draw-lissajous! el @!opts 0.0)))}
       "相位归零"]
      [:label.cg-speed
       "速度 "
       [:input {:type "range" :min 0.2 :max 2.5 :step 0.1 :value @!speed
                :on-change (fn [e] (reset! !speed (js/parseFloat (.. e -target -value))))}]
       [:code (str @!speed "x")]]]]
    (finally
      (when-let [id @!raf]
        (js/cancelAnimationFrame id)))))
