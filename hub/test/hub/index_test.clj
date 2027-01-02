(ns hub.index-test
  "校验统一索引页能够被 Clerk 正常求值, 且目录与端口无冲突."
  (:require [clojure.java.io :as io]
            [clojure.test :refer [deftest is run-tests]]
            [nextjournal.clerk :as clerk]
            [nextjournal.clerk.viewer :as v]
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

(deftest clerk-guide-evaluates-cleanly
  (let [cljs-file (io/file "src/hub/guide_render.cljs")]
    (is (.isFile cljs-file) "缺少外部 CLJS 渲染器文件")
    (with-open [rdr (java.io.PushbackReader. (io/reader cljs-file :encoding "UTF-8"))]
      (binding [*read-eval* false]
        (let [forms (take-while #(not= ::eof %) (repeatedly #(read {:eof ::eof :read-cond :allow :features #{:cljs}} rdr)))]
          (is (>= (count forms) 3) "guide_render.cljs 应包含 ns、render-tabs 与 render-lissajous")))))
  (clerk/show! "notebooks/clerk_guide.clj")
  (let [doc @ws/!doc
        sync-vars (set (map #(if (var? %) (symbol %) (symbol (name (or (:ns %) "")) (name (:name %))))
                            (v/extract-sync-atom-vars doc)))]
    (is (nil? (:error doc)) (str "Clerk error: " (pr-str (:error doc))))
    (is (contains? sync-vars 'hub.clerk-guide/!wave)
        (str "未检测到同步 atom hub.clerk-guide/!wave，实际: " (pr-str (v/extract-sync-atom-vars doc))))
    (let [wave-atom (var-get (find-var 'hub.clerk-guide/!wave))
          wave-samples (find-var 'hub.clerk-guide/wave-samples)
          before @wave-atom]
      (is (= 101 (count (wave-samples before))))
      (try
        (reset! wave-atom {:freq 4.2 :damping 0.08 :phase 0.6})
        (is (nil? (:error @ws/!doc)) (str "同步状态重算出错: " (pr-str (:error @ws/!doc))))
        (finally
          (reset! wave-atom before))))))

(defn -main [& _]
  (try
    (let [{:keys [fail error]} (run-tests 'hub.index-test)]
      (when (pos? (+ fail error))
        (System/exit 1)))
    (finally
      (shutdown-agents))))
