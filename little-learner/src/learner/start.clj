(ns learner.start
  (:require [nextjournal.clerk :as clerk]
            [learner.book :as book]
            [clojure.java.browse :as browse]
            [nrepl.server :as repl]))

(defn -main [& [web-port repl-port]]
  (let [web (parse-long (or web-port "7783"))
        port (parse-long (or repl-port "7883"))
        url (str "http://127.0.0.1:" web "/")]
    (clerk/serve! {:host "127.0.0.1" :port web :browse? false
                   :index book/index :paths book/paths
                   :watch-paths ["notebooks" "src" "resources/learner"]})
    (clerk/show! book/index)
    (repl/start-server :bind "127.0.0.1" :port port)
    (println "The Little Learner · Clerk" url "   nREPL" port)
    (try (browse/browse-url url) (catch Exception _ (println "请在浏览器打开" url)))
    @(promise)))
