(ns hamming.start
  (:require [nextjournal.clerk :as clerk]
            [hamming.book :as book]
            [clojure.java.browse :as browse]
            [nrepl.server :as repl]))

(defn -main [& [web-port repl-port]]
  (let [web (parse-long (or web-port "7782"))
        port (parse-long (or repl-port "7882"))
        url (str "http://127.0.0.1:" web "/")]
    (clerk/serve! {:host "127.0.0.1" :port web :browse? false
                   :index book/index :paths book/paths
                   :watch-paths ["notebooks" "src" "resources/hamming"]})
    (clerk/show! book/index)
    (repl/start-server :bind "127.0.0.1" :port port)
    (println "Hamming · Clerk" url "   nREPL" port)
    (try (browse/browse-url url) (catch Exception _ (println "请在浏览器打开" url)))
    @(promise)))
