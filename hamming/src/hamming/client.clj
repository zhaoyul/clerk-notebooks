(ns hamming.client
  "Each form is evaluated in Clerk's SCI runtime. The formula and JVM cells use Clerk directly."
  (:require [hamming.book :as book]
            [clojure.string :as str]))

(def script
  (str "(() => { 'use strict';\n"
       (str/join "\n;\n" (map book/resource ["plots.js" "l1.js" "l11.js" "l21.js" "p.js" "reader.js" "probability.js" "learning.js"]))
       "\n})();"))

(def setup
  '(fn [{:keys [source revision css]}]
     [:div.ha-bootstrap
      {:ref (fn [node]
              (when (and node (not= revision (aget js/window "haRevision")))
                (let [s (.createElement js/document "script")]
                  (set! (.-textContent s) source)
                  (.appendChild node s)
                  (.remove s)
                  (aset js/window "haRevision" revision)))
              nil)}
      [:style css]]))

(defn attach [state-var form]
  (list 'fn '[data] (list form (symbol state-var) 'data)))

(def controls
  '(fn [state {:keys [id params compare]}]
     (let [values @state]
       [:div.ha-controls
        {:ref (fn [node]
                (when node
                  (js/requestAnimationFrame
                   (fn []
                     (when (and (.-isConnected node) (= values @state))
                       (.controls (aget js/window "HammingLab") node id (clj->js params)
                                  (clj->js compare) (clj->js values)
                                  (fn [a] (reset! state (js->clj a))))))))
                nil)}])))

(def display
  '(fn [state {:keys [id part]}]
     (let [values @state]
       [:div {:id (str id "-" part) :class (str "ha-" part)
              :ref (fn [node]
                     (when node
                       (js/requestAnimationFrame
                        (fn []
                          (when (and (.-isConnected node) (= values @state))
                            (.paint (aget js/window "HammingLab") id (clj->js values) part node)))))
                     nil)}])))

(def reading
  '(fn [{:keys [id content]}]
     [:div.ha-reader
      {:ref (fn [node]
              (when node
                (js/requestAnimationFrame
                 (fn [] (when (.-isConnected node)
                          (.reader (aget js/window "HammingLab") node id content)))))
              nil)}]))

(def notebook
  '(fn [{:keys [id note]}]
     [:div.ha-journal
      {:ref (fn [node]
              (when node
                (js/requestAnimationFrame
                 (fn [] (when (.-isConnected node)
                          (.journal (aget js/window "HammingLab") node id note)))))
              nil)}]))

(def backup
  '(fn [chapters]
     [:div.ha-actions
      [:button {:type "button"
                :on-click (fn [_] (.exportNotes (aget js/window "HammingLab") (clj->js chapters)))}
       "导出两本书的笔记 (.md)"]]))
