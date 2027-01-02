(ns hub.start
  "在本机启动 Clerk Notebooks 统一索引页与 nREPL."
  (:require [nextjournal.clerk :as clerk]
            [nrepl.server :as nrepl]))

(defn -main
  "可选传入 Clerk HTTP 端口与 nREPL 端口, 默认为 7770 和 7870."
  [& [http-port repl-port]]
  (let [http (parse-long (or http-port "7770"))
        port (parse-long (or repl-port "7870"))
        index "notebooks/index.clj"
        url (str "http://127.0.0.1:" http "/")]
    (clerk/serve! {:host "127.0.0.1" :port http :browse? false
                   :index index :paths [index "notebooks/clerk_guide.clj"]
                   :watch-paths ["notebooks" "src"]})
    (clerk/show! index)
    (nrepl/start-server :bind "127.0.0.1" :port port)
    (println "Clerk Hub  " url "  ·  nREPL  127.0.0.1:" port)
    @(promise)))
