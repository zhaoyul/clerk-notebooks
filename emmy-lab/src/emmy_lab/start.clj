(ns emmy-lab.start
  "在本机启动 Emmy 数学实验室 Clerk 与 nREPL."
  (:require [emmy.env]
            [nextjournal.clerk :as clerk]
            [nrepl.server :as nrepl]))

(defn -main
  "可选传入 Clerk HTTP 端口与 nREPL 端口, 默认为 7784 和 7884."
  [& [http-port repl-port]]
  (let [http (parse-long (or http-port "7784"))
        port (parse-long (or repl-port "7884"))
        index "notebooks/emmy/gallery.clj"
        url (str "http://127.0.0.1:" http "/")]
    (clerk/serve! {:host "127.0.0.1" :port http :browse? false
                   :index index :watch-paths ["notebooks/emmy"]})
    (clerk/show! index)
    (nrepl/start-server :bind "127.0.0.1" :port port)
    (println "Emmy Lab  " url "  ·  nREPL  127.0.0.1:" port)
    @(promise)))
