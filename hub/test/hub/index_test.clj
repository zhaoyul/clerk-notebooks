(ns hub.index-test
  "校验统一索引页能够被 Clerk 正常求值, 且目录与端口无冲突."
  (:require [clojure.java.io :as io]
            [clojure.test :refer [deftest is run-tests]]
            [nextjournal.clerk :as clerk]
            [nextjournal.clerk.webserver :as ws]))

(deftest index-evaluates-cleanly
  (clerk/show! "notebooks/index.clj")
  (let [doc @ws/!doc
        catalog (var-get (find-var 'hub.index/catalog))]
    (is (nil? (:error doc)) (str "Clerk error: " (pr-str (:error doc))))
    (is (= 6 (count catalog)))
    (is (= 6 (count (set (map :id catalog)))) "ID 必须唯一")
    (is (= 6 (count (set (map :port catalog)))) "HTTP 端口必须唯一")
    (is (= 6 (count (set (map :nrepl-port catalog)))) "nREPL 端口必须唯一")
    (is (not-any? #{7770 7870} (concat (map :port catalog) (map :nrepl-port catalog)))
        "子模块端口不得与 hub 冲突")
    (doseq [{:keys [id dir]} catalog]
      (is (.isFile (io/file ".." dir "deps.edn"))
          (str "缺少模块 deps.edn: " id " -> ../" dir "/deps.edn")))))

(defn -main [& _]
  (try
    (let [{:keys [fail error]} (run-tests 'hub.index-test)]
      (when (pos? (+ fail error))
        (System/exit 1)))
    (finally
      (shutdown-agents))))
