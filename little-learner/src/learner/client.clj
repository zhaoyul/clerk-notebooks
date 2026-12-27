(ns learner.client
  "Each form is evaluated in Clerk's SCI runtime. The formula and JVM cells use Clerk directly."
  (:require [learner.book :as book]
            [clojure.string :as str]))

(def script
  (str "(() => { 'use strict';\n"
       (str/join "\n;\n" (map book/resource ["plots.js" "cells.js" "reader.js"]))
       "\n})();"))

(def setup
  '(fn [{:keys [source revision css]}]
     [:div.ha-bootstrap
      {:ref (fn [node]
              (when (and node (not= revision (aget js/window "llRevision")))
                (let [s (.createElement js/document "script")]
                  (set! (.-textContent s) source)
                  (.appendChild node s)
                  (.remove s)
                  (aset js/window "llRevision" revision)))
              nil)}
      [:style css]]))

(defn attach [state-var form]
  (list 'fn '[data] (list form (symbol state-var) 'data)))

(def notebook
  '(fn [{:keys [id note]}]
     [:div.ha-journal
      {:ref (fn [node]
              (when node
                (js/requestAnimationFrame
                 (fn [] (when (.-isConnected node)
                          (.journal (aget js/window "LittleLab") node id note)))))
              nil)}]))

(def backup
  '(fn [chapters]
     [:div.ha-actions
      [:button {:type "button"
                :on-click (fn [_] (.exportNotes (aget js/window "LittleLab") (clj->js chapters)))}
       "导出全书的笔记 (.md)"]]))
