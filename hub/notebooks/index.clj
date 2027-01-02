^{:nextjournal.clerk/visibility {:code :hide :result :hide}
  :nextjournal.clerk/toc false}
(ns hub.index
  "统一索引最近两天在 GitHub 更新的 5 套 Clerk Notebook."
  (:require [clojure.java.io :as io]
            [nextjournal.clerk :as clerk]))

^{::clerk/visibility {:code :hide :result :hide}}
(def catalog
  [{:id "emmy-lab"
    :dir "emmy-lab"
    :title "Emmy 数学实验室"
    :subtitle "20 个交互实验 / 17 份 Clerk 笔记 + Emmy 基础教程"
    :port 7784
    :nrepl-port 7884
    :command "bb start emmy-lab"
    :upstream "zhaoyul/webdev-tutorials @ a85360a"
    :highlights "Clerk 同步状态驱动 WebGL2/Canvas 3D 曲面、混沌双摆、四次方势阱、泰勒级数、自动微分与 Rule 30；支持离线单页 HTML 导出。"}
   {:id "nature-of-code"
    :dir "nature-of-code"
    :title "The Nature of Code 中文实验书"
    :subtitle "全书练习与生态项目解答 + Quil 交互实验"
    :port 7779
    :nrepl-port 7878
    :command "bb start nature-of-code"
    :upstream "zhaoyul/nature-of-code-clj @ 55248ae"
    :highlights "152 道练习与 12 个生态项目的可求值答案、力学对照实验、离线阅读导出与模型验证脚本。"}
   {:id "sicm"
    :dir "sicm-emmy"
    :title "SICM 双版可视化读本"
    :subtitle "63 个经典力学实验 · 138 条独立导读"
    :port 7780
    :nrepl-port 7880
    :command "bb start sicm"
    :upstream "zhaoyul/sicm-emmy @ b07edde"
    :highlights "覆盖六章版与第二版主题对照，18 组独立 Clerk 同步实验单元，含双摆、自由刚体、庞加莱截面与辛变换；可选本机挂载个人译稿。"}
   {:id "emmy-course"
    :dir "sicm-emmy"
    :title "用 Clojure 学 Emmy"
    :subtitle "12 课中文 Clerk 教程 · 36 个交互实验"
    :port 7781
    :nrepl-port 7881
    :command "bb start emmy-course"
    :upstream "zhaoyul/sicm-emmy @ b07edde"
    :highlights "从数与符号、函数代数、自动微分、泰勒级数、数值积分一直讲到拉格朗日/哈密顿力学与非线性单摆，与 SICM 读本共用 JVM。"}
   {:id "hamming"
    :dir "hamming"
    :title "Hamming 双册交互笔记"
    :subtitle "《学会学习》30 章 / 450 实验 + 《概率的艺术》10 章 / 148 例题"
    :port 7782
    :nrepl-port 7882
    :command "bb start hamming"
    :upstream "zhaoyul/learn-clojure @ 3a156f5"
    :highlights "覆盖《The Art of Doing Science and Engineering》251 个小节与《概率的艺术》103 个小节及独立计算；支持本机可选挂载个人书稿。"}
   {:id "little-learner"
    :dir "little-learner"
    :title "The Little Learner · 从一条直线到深度学习"
    :subtitle "215 个小节笔记 · 396 个交互实验"
    :port 7783
    :nrepl-port 7883
    :command "bb start little-learner"
    :upstream "zhaoyul/learn-clojure @ 9bb377b"
    :highlights "从回归、梯度下降到自动微分、卷积与残差网络，每节可独立求值；支持本机可选挂载 local-books/。"}])

^{::clerk/visibility {:code :hide :result :show}}
(clerk/html
 [:style
  "
  .cn-wrap { max-width: 960px; margin: 0 auto; font-family: -apple-system, BlinkMacSystemFont, 'PingFang SC', 'Hiragino Sans GB', sans-serif; color: #1e293b; }
  .cn-hero { padding: 1.5rem 0 1rem; border-bottom: 1px solid #e2e8f0; margin-bottom: 1.5rem; }
  .cn-hero h1 { font-size: 2rem; font-weight: 700; margin: 0 0 0.5rem; letter-spacing: -0.02em; }
  .cn-hero p { margin: 0.25rem 0; color: #475569; line-height: 1.6; }
  .cn-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(290px, 1fr)); gap: 1rem; margin: 1.25rem 0 2rem; }
  .cn-card { border: 1px solid #e2e8f0; border-radius: 12px; padding: 1.1rem 1.2rem; background: #ffffff; box-shadow: 0 1px 2px rgba(15, 23, 42, 0.04); display: flex; flex-direction: column; gap: 0.55rem; }
  .cn-card h2 { font-size: 1.12rem; font-weight: 700; margin: 0; color: #0f172a; }
  .cn-sub { font-size: 0.85rem; font-weight: 600; color: #0f766e; }
  .cn-desc { font-size: 0.9rem; color: #475569; line-height: 1.55; flex: 1; }
  .cn-meta { font-size: 0.78rem; color: #64748b; font-family: ui-monospace, SFMono-Regular, Menlo, monospace; }
  .cn-actions { display: flex; flex-wrap: wrap; gap: 0.5rem; align-items: center; margin-top: 0.25rem; }
  .cn-btn { display: inline-block; padding: 0.35rem 0.75rem; border-radius: 6px; background: #0f766e; color: #fff !important; text-decoration: none; font-size: 0.82rem; font-weight: 600; }
  .cn-btn:hover { background: #115e59; }
  .cn-cmd { font-family: ui-monospace, SFMono-Regular, Menlo, monospace; font-size: 0.78rem; background: #f1f5f9; color: #0f172a; padding: 0.25rem 0.5rem; border-radius: 5px; }
  .cn-status { font-size: 0.75rem; padding: 0.15rem 0.45rem; border-radius: 999px; background: #ecfdf5; color: #047857; font-weight: 600; }
  .cn-status.miss { background: #fef2f2; color: #b91c1c; }
  .cn-guide { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 0.75rem;
              padding: 1rem 1.2rem; margin: 0 0 1.25rem; border-radius: 12px;
              background: linear-gradient(135deg, #f0fdfa 0%, #ecfeff 100%); border: 1px solid #99f6e4; }
  .cn-guide strong { display: block; color: #0f172a; font-size: 1rem; margin-bottom: 0.2rem; }
  .cn-guide span { color: #0f766e; font-size: 0.86rem; }
  "])

^{::clerk/visibility {:code :hide :result :show}}
(clerk/html
 [:div.cn-wrap
  [:div.cn-hero
   [:h1 "Clerk Notebooks 总览"]
   [:p "汇总最近两天（2026-12-26）在 GitHub 更新的 5 套 Clerk Notebook（6 个独立入口），内容涵盖 Emmy 计算机代数与经典力学，以及多本交互式实验书。"]
   [:p "在项目根目录运行 " [:code "bb list"] " 查看清单，" [:code "bb test"] " 运行全部验证，" [:code "bb start <id>"] " 启动对应服务。"]]
  [:div.cn-guide
   [:div
    [:strong "专题教程：深入浅出 Clerk Notebook（含自定义 Viewer 与 Renderer 实战）"]
    [:span "8 章可交互笔记 · 覆盖内置 Viewer、:pred/:transform-fn/:render-fn、:require-cljs、::clerk/sync、Shadow DOM 与 iframe 沙箱"]]
   [:a.cn-btn {:href (clerk/doc-url "notebooks/clerk_guide.clj")} "开始阅读教程 →"]]
  (into [:div.cn-grid]
        (for [{:keys [id dir title subtitle port nrepl-port command upstream highlights]} catalog
              :let [url (str "http://127.0.0.1:" port "/")
                    present? (.isFile (io/file ".." dir "deps.edn"))]]
          [:div.cn-card
           [:div {:style {:display "flex" :justify-content "space-between" :align-items "center" :gap "0.5rem"}}
            [:h2 title]
            [:span {:class (if present? "cn-status" "cn-status miss")}
             (if present? "已就绪" "缺失")]]
           [:div.cn-sub subtitle]
           [:div.cn-desc highlights]
           [:div.cn-meta (str "模块: " dir "  ·  Clerk: " port "  ·  nREPL: " nrepl-port)]
           [:div.cn-meta upstream]
           [:div.cn-actions
            [:a.cn-btn {:href url :target "_blank" :rel "noreferrer"} (str "打开 :" port)]
            [:code.cn-cmd command]]]))])

^{::clerk/visibility {:code :hide :result :show}}
(clerk/md
 "## 快速命令

```bash
bb list                      # 查看全部 6 个入口与端口分配
bb hub                       # 启动本索引页 (http://127.0.0.1:7770)
bb start emmy-lab            # 启动 Emmy 数学实验室 (:7784)
bb start nature-of-code      # 启动 The Nature of Code (:7779)
bb start sicm                # 启动 SICM 双版可视化读本 (:7780)
bb start emmy-course         # 启动 Emmy 12 课中文教程 (:7781)
bb start hamming             # 启动 Hamming 双册 (:7782)
bb start little-learner      # 启动 The Little Learner (:7783)
bb test                      # 运行全部模块的 Clojure + Node 测试
bb test emmy-lab hamming     # 只测试指定模块
```

> 说明：本仓库不包含任何私人本地书稿或原书插图。如需本地对照阅读原文，可按各模块 README 将个人 `local-books/` 或 `resources/book/` 放入对应目录（已加入 `.gitignore`）。")
