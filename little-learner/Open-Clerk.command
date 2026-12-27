#!/bin/bash
cd "$(dirname "$0")" || exit 1
export PATH="/opt/homebrew/bin:/usr/local/bin:$PATH"
if ! command -v clojure >/dev/null || ! command -v java >/dev/null; then
  echo '请安装 JDK 17 或以上和 Clojure CLI.'
  read -r -p "按 Enter 退出"
  exit 1
fi
exec clojure -M:start "$@"
