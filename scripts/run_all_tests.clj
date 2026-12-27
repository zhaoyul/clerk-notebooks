(ns run-all-tests
  "汇总执行各子模块的 Clojure、ClojureScript 与 Node 测试."
  (:require [babashka.process :as p]
            [clojure.string :as str]))

(def suites
  [{:id "hub"
    :dir "hub"
    :steps [["clojure" "-M:test"]]}
   {:id "emmy-lab"
    :dir "emmy-lab"
    :steps [["clojure" "-M:test"]
            ["clojure" "-M:lab"]
            ["node" "test/emmy_lab_test.cjs" "build/emmy-lab.html"]
            ["node" "test/emmy_browser_check.cjs" "build/emmy-lab.html" "build/Emmy-Browser-Check.html"]]}
   {:id "sicm-emmy"
    :dir "sicm-emmy"
    :steps [["clojure" "-M:test"]
            ["node" "test/numeric.cjs"]]}
   {:id "hamming"
    :dir "hamming"
    :steps [["clojure" "-M:test"]]}
   {:id "little-learner"
    :dir "little-learner"
    :steps [["clojure" "-M:test"]]}
   {:id "nature-of-code"
    :dir "nature-of-code"
    :steps [["clojure" "-M:test"]
            ["./scripts/check-models"]]}])

(defn run-suite [{:keys [id dir steps]}]
  (println (str "\n========================================"))
  (println (str "▶ Testing suite: " id " (" dir ")"))
  (println (str "========================================"))
  (let [t0 (System/nanoTime)
        res (loop [[step & more] steps]
              (if-not step
                {:ok true}
                (do
                  (println (str "\n--- [" id "] $ " (str/join " " step)))
                  (flush)
                  (let [proc (p/process step {:dir dir :inherit true})
                        exit (:exit @proc)]
                    (if (zero? exit)
                      (recur more)
                      {:ok false :failed-step (str/join " " step) :exit exit})))))
        secs (/ (- (System/nanoTime) t0) 1e9)]
    (merge {:id id :dir dir :secs secs} res)))

(defn -main [args]
  (let [selected (if (seq args)
                   (let [wanted (set args)
                         known (set (map :id suites))
                         unknown (remove known wanted)]
                     (when (seq unknown)
                       (binding [*out* *err*]
                         (println "未知测试模块:" (str/join ", " unknown))
                         (println "可选模块:" (str/join ", " (map :id suites))))
                       (System/exit 2))
                     (filterv #(wanted (:id %)) suites))
                   suites)
        results (mapv run-suite selected)]
    (println "\n========================================")
    (println "汇总结果")
    (println "========================================")
    (doseq [{:keys [id ok secs failed-step exit]} results]
      (if ok
        (println (format "  PASS  %-16s  (%.1fs)" id secs))
        (println (format "  FAIL  %-16s  (%.1fs)  step: %s (exit %d)" id secs failed-step exit))))
    (when (some (complement :ok) results)
      (System/exit 1))))

(-main *command-line-args*)
