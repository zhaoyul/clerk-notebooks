^{:nextjournal.clerk/visibility {:code :hide :result :hide}
  :nextjournal.clerk/toc true}
(ns hub.clerk-guide
  "深入浅出 Clerk Notebook：结合官方文档与本仓库 5 套工程实战。"
  (:require [clojure.edn :as edn]
            [clojure.string :as str]
            [nextjournal.clerk :as clerk]
            [nextjournal.clerk.viewer :as v]))

;; -----------------------------------------------------------------------------
;; 局部样式与顶部导航（所有类名统一使用 .cg- 前缀，避免污染 Clerk 默认样式）
;; -----------------------------------------------------------------------------

^{::clerk/visibility {:code :hide :result :show}}
(clerk/html
 [:style
  "
  .cg-nav { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 0.75rem;
            padding: 0.65rem 1rem; border-radius: 10px; background: #f8fafc; border: 1px solid #e2e8f0;
            font-size: 0.88rem; margin-bottom: 1.25rem; }
  .cg-nav a { color: #0f766e !important; font-weight: 600; text-decoration: none; }
  .cg-nav a:hover { text-decoration: underline; }
  .cg-badge { font-family: ui-monospace, SFMono-Regular, Menlo, monospace; font-size: 0.75rem;
              background: #ecfdf5; color: #047857; border: 1px solid #a7f3d0; padding: 0.15rem 0.5rem; border-radius: 999px; }
  .cg-pipeline { display: grid; grid-template-columns: repeat(auto-fit, minmax(150px, 1fr)); gap: 0.6rem; margin: 1rem 0; }
  .cg-step { border: 1px solid #cbd5e1; border-radius: 10px; padding: 0.75rem 0.85rem; background: #ffffff; }
  .cg-step b { display: block; color: #0f766e; font-size: 0.86rem; margin-bottom: 0.25rem; }
  .cg-step span { display: block; font-size: 0.78rem; color: #475569; line-height: 1.45; }
  .cg-callout { border-left: 4px solid #0f766e; background: #f0fdfa; padding: 0.75rem 1rem; border-radius: 0 8px 8px 0;
                font-size: 0.9rem; color: #134e4a; line-height: 1.6; margin: 1rem 0; }
  .cg-warn { border-left: 4px solid #d97706; background: #fffbeb; padding: 0.75rem 1rem; border-radius: 0 8px 8px 0;
             font-size: 0.9rem; color: #78350f; line-height: 1.6; margin: 1rem 0; }
  .cg-metric { display: inline-flex; flex-direction: column; gap: 0.2rem; padding: 0.85rem 1.1rem; min-width: 170px;
               border-radius: 12px; border: 1px solid #e2e8f0; background: linear-gradient(180deg, #ffffff 0%, #f8fafc 100%);
               box-shadow: 0 1px 2px rgba(15, 23, 42, 0.05); margin: 0.25rem 0.4rem 0.25rem 0; }
  .cg-metric-label { font-size: 0.78rem; color: #64748b; font-weight: 600; }
  .cg-metric-val { font-size: 1.45rem; font-weight: 700; color: #0f172a; font-variant-numeric: tabular-nums; }
  .cg-metric-delta { font-size: 0.75rem; font-weight: 600; }
  .cg-metric-delta.up { color: #047857; }
  .cg-metric-delta.flat { color: #475569; }
  .cg-panel { border: 1px solid #e2e8f0; border-radius: 12px; padding: 1rem 1.15rem; background: #ffffff;
              box-shadow: 0 1px 2px rgba(15, 23, 42, 0.04); margin: 0.75rem 0; }
  .cg-panel-head { display: flex; flex-wrap: wrap; justify-content: space-between; align-items: center; gap: 0.5rem; margin-bottom: 0.7rem; }
  .cg-btn { border: 1px solid #0f766e; background: #0f766e; color: #fff; border-radius: 7px; padding: 0.32rem 0.72rem;
            font-size: 0.82rem; font-weight: 600; cursor: pointer; }
  .cg-btn:hover { background: #115e59; }
  .cg-btn.cg-btn-ghost { background: #f8fafc; color: #0f172a; border-color: #cbd5e1; }
  .cg-btn.cg-btn-ghost:hover { background: #e2e8f0; }
  .cg-btn[aria-pressed='true'] { background: #0f172a; border-color: #0f172a; color: #fff; }
  .cg-controls { display: grid; gap: 0.6rem; margin-top: 0.4rem; }
  .cg-slider { display: grid; grid-template-columns: 95px 1fr 56px; align-items: center; gap: 0.65rem; font-size: 0.85rem; }
  .cg-slider output { font-family: ui-monospace, SFMono-Regular, Menlo, monospace; text-align: right; color: #0f766e; font-weight: 600; }
  .cg-tabs { border: 1px solid #e2e8f0; border-radius: 12px; overflow: hidden; background: #fff; }
  .cg-tab-bar { display: flex; flex-wrap: wrap; gap: 0.25rem; padding: 0.5rem; background: #f1f5f9; border-bottom: 1px solid #e2e8f0; }
  .cg-tab-btn { border: none; background: transparent; color: #475569; padding: 0.35rem 0.75rem; border-radius: 7px;
                font-size: 0.84rem; font-weight: 600; cursor: pointer; }
  .cg-tab-btn.is-active { background: #ffffff; color: #0f766e; box-shadow: 0 1px 2px rgba(15, 23, 42, 0.08); }
  .cg-tab-body { padding: 0.9rem 1rem; }
  .cg-canvas-card { border: 1px solid #e2e8f0; border-radius: 12px; padding: 0.85rem; background: #fff; }
  .cg-canvas-bar { display: flex; flex-wrap: wrap; align-items: center; gap: 0.5rem; margin-top: 0.65rem; font-size: 0.82rem; }
  .cg-speed { margin-left: auto; display: inline-flex; align-items: center; gap: 0.4rem; color: #475569; }
  .cg-quiz { border: 1px solid #e2e8f0; border-radius: 12px; padding: 1rem 1.15rem; background: #f8fafc; }
  .cg-quiz-opts { display: flex; flex-wrap: wrap; gap: 0.45rem; margin-top: 0.65rem; }
  .cg-ok { color: #047857; font-size: 0.88rem; margin: 0.6rem 0 0; font-weight: 600; }
  .cg-err { color: #b45309; font-size: 0.88rem; margin: 0.6rem 0 0; font-weight: 600; }
  "])

^{::clerk/visibility {:code :hide :result :show}}
(clerk/html
 [:nav.cg-nav
  [:a {:href (clerk/doc-url "notebooks/index.clj")} "← 返回 Clerk Notebooks 总览"]
  [:span.cg-badge "Clerk 0.18.1158 · Clojure 1.12.8 · SCI"]
  [:span "所有交互示例均可直接操作、编辑与在 REPL 复算"]])

;; # 深入浅出 Clerk Notebook：原理、内置 Viewer 与自定义 Renderer 实战
;;
;; 传统的 Notebook（如 Jupyter）把代码藏在 JSON 里、靠手工按顺序点运行，很容易出现“隐藏状态”和 Git diff 噩梦。
;; **Nextjournal Clerk** 走了一条完全不同的路：**一份普通的 `.clj` 文件就是 Notebook**——可以用编辑器、REPL、Clojure CLI 和 Git 正常协作；保存文件或通过 nREPL 调用 `clerk/show!` 时，Clerk 只重新计算受影响的单元格，并把结果通过 **Viewer 管线** 呈现在浏览器里。
;;
;; 本教程把 **Clerk 官方设计模型** 与 **当前仓库 5 套工程（`emmy-lab`、`sicm-emmy`、`hamming`、`little-learner`、`nature-of-code`）的真实写法** 结合起来，带你从基础一直走到自定义 Renderer、双向同步状态、外部 `.cljs`、Shadow DOM 与 `iframe` 沙箱。

;; ---
;; ## 第 1 章：Clerk 的心智模型与 4 步执行管线
;;
;; 每当你保存文件或执行 `(clerk/show! "notebooks/clerk_guide.clj")`，Clerk 内部都会完成下面 4 个阶段：

^{::clerk/visibility {:code :hide :result :show}}
(clerk/html
 [:div.cg-pipeline
  [:div.cg-step [:b "1. Parse（解析）"] [:span "用 rewrite-clj 切分普通 .clj 源码：注释变成 Markdown，顶层表单变成代码 cell，并保留行号与元数据。"]]
  [:div.cg-step [:b "2. Analyze & Hash（分析）"] [:span "静态分析每个 var 的依赖图，对表单与传递依赖做内容哈希，确定最小重算集合。"]]
  [:div.cg-step [:b "3. Eval & Cache（求值）"] [:span "按拓扑顺序在 JVM 上求值（未变化的表单直接命中磁盘/内存缓存），避免全篇重跑。"]]
  [:div.cg-step [:b "4. Present & Render（呈现）"] [:span "JVM 端通过 Viewer 的 :transform-fn 把值包装成可序列化的 EDN 描述，经 WebSocket 发往浏览器 SCI / Reagent 渲染。"]]])

;; ### 为什么冷启动要先预加载重库？
;;
;; 在当前仓库的 `sicm-emmy/src/sicm/start.clj` 和 `emmy-lab/src/emmy_lab/start.clj` 中，你会看到一行看似多余的代码：
;;
;; ```clojure
;; (ns sicm.start
;;   (:require [emmy.env]   ;; 在 Clerk 分析课程单元之前先完整加载 Emmy
;;             [nextjournal.clerk :as clerk]
;;             [nrepl.server :as nrepl]))
;; ```
;;
;; 这是因为 Clerk 的 **Analyze** 阶段会扫描传递依赖命名空间。在冷 JVM 上，像 `emmy.env` 这种宏与命名空间很多的大型库，先在入口 `:require` 加载完，可以避免 Clerk 分析单元格时遇到半加载状态或重复解析开销。
;;
;; ### 常用 REPL 工作流
;;
;; ```clojure
;; (require '[nextjournal.clerk :as clerk])
;; (clerk/serve! {:host "127.0.0.1" :port 7770 :watch-paths ["notebooks" "src"]})
;; (clerk/show! "notebooks/clerk_guide.clj")
;; (clerk/recompute!)     ;; 强制忽略缓存重算当前文档
;; (clerk/clear-cache!)   ;; 清空 Clerk 磁盘缓存
;; (clerk/halt!)          ;; 停止 Web 服务
;; ```

;; ---
;; ## 第 2 章：文档编排、可见性、宽度与缓存控制
;;
;; Clerk 用标准的 **Clojure 元数据** 控制每个单元格（或整篇文档）的呈现方式。记住这个规则：**`ns` 上的元数据影响全篇默认值，单个表单上的元数据覆盖该单元格，顶层独立 map（不带 `^`）会改变其后所有单元格的默认选项。**
;;
;; | 元数据键 | 常见取值 | 作用 |
;; | --- | --- | --- |
;; | `::clerk/visibility` | `{:code :show/:fold/:hide :result :show/:hide}` | 独立控制代码和结果是否显示、是否默认折叠代码 |
;; | `::clerk/width` | `:prose`（默认）/ `:wide` / `:full` | 控制结果区域宽度（图表、画布、对照实验常用 `:wide` 或 `:full`） |
;; | `::clerk/no-cache` | `true` | 跳过缓存，每次 `show!` 或依赖变化时强制重新求值 |
;; | `::clerk/toc` | `true` / `false` | 控制是否生成侧边栏目录 |
;; | `::clerk/budget` | 正整数（默认 `200`） | 限制单次发送到浏览器的数据项预算，超出的部分自动折叠为可点击展开的 elision |
;; | `::clerk/page-size` | 正整数（默认 `20`） | 控制集合/表格每页展示数量 |
;; | `::clerk/sync` | `true` | 将 `defonce` 的 atom 注册为前后端双向同步状态（见第 6 章） |
;;
;; ### 现场演示 A：折叠代码 (`:fold`) 与强制不缓存 (`::clerk/no-cache true`)

^{::clerk/visibility {:code :fold :result :show}
  ::clerk/no-cache true}
(let [now (java.time.LocalTime/now)]
  {:说明 "点击上方“Show code”展开代码；每次重新 show! 时间都会更新"
   :当前时间 (str (.withNano now 0))
   :纳秒尾数 (rem (.getNano now) 1000000)})

;; ### 现场演示 B：宽屏 (`:wide`) 与预算折叠 (`::clerk/budget`)
;;
;; 当你在 REPL 里不小心返回了一万个元素时，Jupyter 可能直接把浏览器卡死。Clerk 的 **Present** 阶段会按 `:budget` / `:page-size` 截断大结构，生成 `elision-viewer` 按钮，点击时才通过 WebSocket 按需拉取剩余数据（`fetch-fn` 机制）。

^{::clerk/visibility {:code :show :result :show}
  ::clerk/budget 18}
(mapv (fn [i] {:id i :square (* i i) :mod7 (mod (* i i) 7)}) (range 1 60))

;; ---
;; ## 第 3 章：内置 Viewer 全家桶与布局原语（L1 层）
;;
;; 绝大多数日常报告只需要组合 Clerk 内置的辅助函数（L1 层），完全不需要写一行 JavaScript。

;; ### 3.1 数学公式 (`clerk/tex`)、代码 (`clerk/code`) 与 `clerk/row` / `clerk/col`

^{::clerk/visibility {:code :show :result :show}
  ::clerk/width :wide}
(clerk/row
 (clerk/caption
  "欧拉–拉格朗日方程（KaTeX）"
  (clerk/tex "\\frac{d}{dt}\\left(\\frac{\\partial L}{\\partial \\dot{q}}\\right) - \\frac{\\partial L}{\\partial q} = 0"))
 (clerk/caption
  "Clojure 源码高亮"
  (clerk/code
   "(defn L-harmonic [m k]\n  (fn [[_ q qdot]]\n    (- (* 1/2 m qdot qdot)\n       (* 1/2 k q q))))")))

;; ### 3.2 结构化表格 (`clerk/table`) —— 看看本仓库的 6 个入口

^{::clerk/visibility {:code :hide :result :hide}}
(def repo-modules
  [{:入口 "hub" :目录 "hub" :端口 7770 :测试数 1 :断言数 12 :扩展层级 "L1–L7 教程"}
   {:入口 "emmy-lab" :目录 "emmy-lab" :端口 7784 :测试数 4 :断言数 237 :扩展层级 "L6 Shadow DOM + 自编译 CLJS"}
   {:入口 "nature-of-code" :目录 "nature-of-code" :端口 7779 :测试数 32 :断言数 4956 :扩展层级 "L7 iframe + srcDoc + .cljc"}
   {:入口 "sicm" :目录 "sicm-emmy" :端口 7780 :测试数 9 :断言数 1073 :扩展层级 "L4 sync + L6 script 注入"}
   {:入口 "emmy-course" :目录 "sicm-emmy" :端口 7781 :测试数 13 :断言数 1073 :扩展层级 "L3 Reagent + L4 sync"}
   {:入口 "hamming" :目录 "hamming" :端口 7782 :测试数 9 :断言数 44489 :扩展层级 "L4 sync + L6 script 注入"}
   {:入口 "little-learner" :目录 "little-learner" :端口 7783 :测试数 24 :断言数 8566 :扩展层级 "L4 sync + L6 script 注入"}])

^{::clerk/visibility {:code :show :result :show}
  ::clerk/width :wide}
(clerk/table repo-modules)

;; ### 3.3 声明式图表：`clerk/vl`（Vega-Lite）与 `clerk/plotly`
;;
;; 它们的内部实现非常简单——直接把 Clojure map 通过 `mark-presented` 原样送给浏览器端的 Vega-Lite / Plotly 渲染函数。下面两张图都可以悬停查看数值、缩放或下载。

^{::clerk/visibility {:code :show :result :show}
  ::clerk/width :wide}
(clerk/row
 (clerk/caption
  "各模块断言规模（对数坐标 · Vega-Lite）"
  (clerk/vl
   {:width 360 :height 220
    :data {:values repo-modules}
    :mark {:type "bar" :cornerRadiusEnd 4 :color "#0f766e"}
    :encoding {:y {:field "入口" :type "nominal" :sort "-x" :title nil}
               :x {:field "断言数" :type "quantitative"
                   :scale {:type "log" :base 10 :domain [1 100000] :nice true}
                   :title "Assertions (log10)"}
               :x2 {:datum 1}
               :tooltip [{:field "入口"} {:field "断言数"} {:field "扩展层级"}]}}))
 (clerk/caption
  "阻尼振荡曲线（可缩放交互 · Plotly）"
  (let [ts (mapv #(* 0.1 %) (range 120))
        ys (mapv #(* (Math/exp (* -0.22 %)) (Math/cos (* 2.1 %))) ts)]
    (clerk/plotly
     {:data [{:x ts :y ys :type "scatter" :mode "lines"
              :line {:color "#ea580c" :width 2.5}
              :name "e^(-0.22t) cos(2.1t)"}]
      :layout {:height 255 :margin {:l 38 :r 16 :t 18 :b 32}
               :xaxis {:title "t"} :yaxis {:title "x(t)"}}}))))

;; ### 3.4 多表达式对照 (`clerk/example`) 与内部链接 (`clerk/doc-url`)
;;
;; `clerk/example` 会同时展示代码和求值结果，非常适合做教学速查；`clerk/doc-url` 会自动适配开发态路由和静态构建路由（`hamming` 与 `nature-of-code` 都用它生成章节导航）。

^{::clerk/visibility {:code :show :result :show}}
(clerk/example
 (+ 1 2 3)
 (mapv #(* % %) (range 1 6))
 (clerk/doc-url "notebooks/index.clj"))

;; ---
;; ## 第 4 章：Viewer 的解剖学与分发机制（核心原理 + L2 层）
;;
;; 真正掌握 Clerk 的分水岭，是理解 **Viewer 不过是一个普通的 Clojure map**。无论内置的 `table-viewer`、`vega-lite-viewer`，还是你自己写的 3D 物理实验室，底层走的都是同一套协议：
;;
;; | Viewer 键 | 运行端 | 作用说明 |
;; | --- | --- | --- |
;; | `:name` | JVM / 浏览器 | 可选关键字，便于在 `update-viewers` 中精确匹配或调试 |
;; | `:pred` | JVM | 谓词函数 `(fn [x] ...)`，决定哪些值会自动命中该 Viewer |
;; | `:transform-fn` | JVM | 数据转换函数。接收 **wrapped value**（带 `:nextjournal/value`、`:nextjournal/viewer` 等元信息），返回新的 wrapped value |
;; | `:render-fn` | 浏览器 | **必须是 quoted form (`'(fn [x] ...)`) 或带命名空间的符号 (`'my.ns/render-fn`)**——`validate-viewer!` 会拒绝普通 JVM 函数！ |
;; | `:require-cljs` | JVM → 浏览器 | 设为 `true` 时，Clerk 会从 classpath 找到 `:render-fn` 符号对应的 `.cljs` 文件及其依赖，打包发给浏览器 SCI 执行 |
;; | `:add-viewers` | JVM | 仅在该 Viewer 子树内生效的局部 Viewer 列表（如自定义表格单元格样式） |
;; | `:page-size` | JVM | 集合分页大小 |
;; | `:fetch-fn` | JVM | 配合 elision 使用，控制懒加载分页逻辑 |
;; | `:render-evaluator` | 浏览器 | 默认 `:sci`（也支持 `:cherry` 等扩展求值器） |
;;
;; ### 关键概念：Wrapped Value 与三个必记辅助函数
;;
;; 为什么很多初学者写 `:transform-fn` 时会报 `ClassCastException` 或数据变成奇怪的嵌套 map？因为 `:transform-fn` 收到的不是原始值 `x`，而是 Clerk 包装后的 **wrapped value**：
;;
;; ```clojure
;; {:nextjournal/value x
;;  :nextjournal/viewer {...}
;;  :nextjournal/opts   {...}}
;; ```
;;
;; Clerk 提供了三个高频工具来处理它：
;;
;; 1. **`clerk/update-val`**：只改 `:nextjournal/value`，保留其他元数据。例如 `(clerk/update-val #(assoc % :extra 1))`。
;; 2. **`clerk/mark-presented`**：**停止递归遍历**，告诉 Clerk“里面的数据我已经整理好了，请原样发给浏览器 `:render-fn`”。非常适合 Vega-Lite spec、绘图命令、自定义组件 props。
;; 3. **`clerk/mark-preserve-keys`**：停止对 map 的键做 Viewer 包装，**但保留值的递归 Present**！这是写 Tabs、折叠面板或容器组件（如 `emmy.multiviewer` 和第 5 章的 `render-tabs`）的黄金搭档。
;;
;; ### Viewer 的 4 种作用范围
;;
;; | 作用域 | API | 适用场景 |
;; | --- | --- | --- |
;; | 单值 | `(clerk/with-viewer my-viewer val)` | 偶尔展示一个特殊对象 |
;; | 单值子树 | `(clerk/with-viewers [my-viewer] val)` 或 Viewer 里的 `:add-viewers` | 只修改某张表或某个 map 内部子元素的渲染 |
;; | 当前命名空间 | `(clerk/add-viewers! [my-viewer])` / `(clerk/set-viewers! ...)` | 整篇笔记中凡是命中 `:pred` 的值都自动套用 |
;; | 改造已有 Viewer | `(clerk/update-viewers vs {select-fn update-fn})` | 微调内置 Viewer 的 `:page-size` 或样式 |

;; ### 现场演示 1（L2）：用 `:pred` 自动匹配业务卡片 + `:add-viewers` 定制表格单元格
;;
;; 注意下面我们**不需要**调用 `clerk/html`，只需要返回一个普通的 Clojure map，只要它带 `:kind ::metric-card`，就会自动命中自定义 Viewer（这里用 `:add-viewers` 限定作用域，不影响全局普通 map）：

^{::clerk/visibility {:code :show :result :hide}}
(def metric-card-viewer
  {:name ::metric-card
   :pred #(and (map? %) (= ::metric-card (:kind %)))
   :transform-fn (clerk/update-val
                  (fn [{:keys [label value delta trend]}]
                    (clerk/html
                     [:div.cg-metric
                      [:span.cg-metric-label label]
                      [:span.cg-metric-val value]
                      [:span {:class (str "cg-metric-delta " (if (= trend :up) "up" "flat"))} delta]])))})

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewers (clerk/add-viewers [metric-card-viewer])
  (clerk/row
   {:kind ::metric-card :label "仓库总断言数" :value "59,333" :delta "↑ 6 组套件全部通过" :trend :up}
   {:kind ::metric-card :label "Clojure 版本" :value "1.12.8" :delta "最新稳定版" :trend :flat}
   {:kind ::metric-card :label "Clerk 版本" :value "0.18.1158" :delta "SCI 浏览器运行时" :trend :flat}))

;; 在表格内部局部高亮数值列（利用 Viewer 的 `:add-viewers` 嵌套作用域）：

^{::clerk/visibility {:code :show :result :show}}
(let [badge-number-viewer
      {:pred #(and (integer? %) (>= % 1000))
       :transform-fn (clerk/update-val
                      (fn [n]
                        (clerk/html
                         [:span {:style {:font-weight 700 :color "#047857" :background "#ecfdf5"
                                         :padding "1px 6px" :border-radius "999px"}}
                          (format "%,d" n)])))}]
  (clerk/with-viewer
    (update v/table-viewer :add-viewers #(clerk/add-viewers % [badge-number-viewer]))
    (take 5 repo-modules)))

;; ---
;; ## 第 5 章：浏览器端自定义 Renderer 实战（L3 内联 SCI/Reagent & L5 外部 `.cljs`）
;;
;; 当你想要点击交互、悬停十字准星、状态切换或 Canvas 动画时，就需要写 `:render-fn`。Clerk 0.18.1158 在浏览器的 **SCI 解释器** 里预加载了一组精选命名空间，可以直接 `require` 或引用：
;;
;; | 类别 | 可直接使用的预加载命名空间 |
;; | --- | --- |
;; | UI 与状态 | `reagent.core`、`reagent.ratom`、`nextjournal.clerk.render`、`nextjournal.clerk.render.hooks` |
;; | 核心与工具 | `clojure.core`/`cljs.core`、`clojure.string`、`clojure.set`、`clojure.walk`、`clojure.edn`、`clojure.pprint`、`cljs.math` |
;; | JS 互操作 | `applied-science.js-interop`、`goog.object`、`goog.string`、`goog.array` |
;; | 编辑器与文档 | `nextjournal.markdown`、`nextjournal.clojure-mode` |
;;
;; ### 现场演示 2（L3）：内联 Reagent 交互 —— SVG 悬停读取坐标 + 即时反馈测验
;;
;; 这种写法完全来自本仓库 `sicm-emmy/src/sicm/emmy_view.clj` 的 `plot` 与 `quiz`：JVM 端采样出点列，浏览器端用 `reagent.core/with-let` 维护局部状态 `cursor` / `pick`，**拖动鼠标或答题时零网络往返**。

^{::clerk/visibility {:code :show :result :hide}}
(defn svg-hover-viewer [data]
  (clerk/with-viewer
    {:transform-fn clerk/mark-presented
     :render-fn
     '(fn [{:keys [title pts]}]
        (reagent.core/with-let [!idx (reagent.core/atom 25)]
          (let [w 560 h 210 pad 42
                xs (map first pts) ys (map second pts)
                x0 (apply min xs) x1 (apply max xs)
                y0 (apply min ys) y1 (apply max ys)
                sx (fn [x] (+ pad (* (- w (* 2 pad)) (/ (- x x0) (- x1 x0)))))
                sy (fn [y] (- h pad (* (- h (* 2 pad)) (/ (- y y0) (- y1 y0)))))
                [cx cy] (nth pts @!idx)
                path-d (apply str (map-indexed (fn [i [x y]]
                                                 (str (if (zero? i) "M" "L") (.toFixed (sx x) 1) " " (.toFixed (sy y) 1) " "))
                                               pts))
                on-move (fn [e]
                          (let [r (.getBoundingClientRect (.-currentTarget e))
                                mx (* w (/ (- (.-clientX e) (.-left r)) (.-width r)))
                                best (first (apply min-key
                                                   (fn [[_ [x _]]] (js/Math.abs (- mx (sx x))))
                                                   (map-indexed vector pts)))]
                            (reset! !idx best)))]
            [:div.cg-panel
             [:div.cg-panel-head
              [:strong title]
              [:span.cg-badge (str "x = " (.toFixed cx 2) "   ·   y = " (.toFixed cy 3))]]
             [:svg {:viewBox (str "0 0 " w " " h)
                    :style {:width "100%" :height "auto" :cursor "crosshair" :display "block"}
                    :on-pointer-move on-move
                    :on-pointer-down on-move}
              [:line {:x1 pad :x2 (- w pad) :y1 (sy 0) :y2 (sy 0) :stroke "#cbd5e1" :stroke-dasharray "4 4"}]
              [:path {:d path-d :fill "none" :stroke "#0f766e" :stroke-width 2.5 :stroke-linejoin "round"}]
              [:line {:x1 (sx cx) :x2 (sx cx) :y1 18 :y2 (- h pad) :stroke "#ea580c" :opacity 0.45}]
              [:circle {:cx (sx cx) :cy (sy cy) :r 5.5 :fill "#ea580c" :stroke "#fff" :stroke-width 2}]]])))}
    data))

^{::clerk/visibility {:code :show :result :show}}
(svg-hover-viewer
 {:title "移动鼠标读取 sin(x) · exp(-0.18x) 曲线坐标（纯客户端交互）"
  :pts (mapv (fn [i]
               (let [x (* 0.15 i)]
                 [x (* (Math/sin x) (Math/exp (* -0.18 x)))]))
             (range 81))})

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer
  {:transform-fn clerk/mark-presented
   :render-fn
   '(fn [{:keys [q opts answer why]}]
      (reagent.core/with-let [!pick (reagent.core/atom nil)]
        [:div.cg-quiz
         [:strong q]
         (into [:div.cg-quiz-opts]
               (map-indexed (fn [i text]
                              [:button.cg-btn.cg-btn-ghost
                               {:type "button"
                                :aria-pressed (= i @!pick)
                                :on-click (fn [_] (reset! !pick i))}
                               text])
                            opts))
         (when-some [p @!pick]
           (if (= p answer)
             [:p.cg-ok (str "回答正确！ " why)]
             [:p.cg-err "再想想：mark-presented 会直接跳过对子节点的递归 Present。"]))]))}
  {:q "随堂小测：自定义容器 Viewer 想把 map 里的 clerk/tex、clerk/code 交给 render/inspect-presented 渲染，:transform-fn 应使用？"
   :opts ["clerk/mark-presented" "clerk/mark-preserve-keys" "不写 :transform-fn"]
   :answer 1
   :why "mark-preserve-keys 保留 map 的键不被改写，同时继续对每个值执行 Present，让 inspect-presented 可以无缝渲染任意嵌套 Clerk 视图。"})

;; ### 现场演示 3（L5 `:require-cljs true` + `inspect-presented`）：多视图 Tabs
;;
;; 当内联 quoted form 变长、失去语法高亮和缩进时，可以把渲染代码放到独立文件 `hub/src/hub/guide_render.cljs`，只需在 Viewer 中声明：
;;
;; ```clojure
;; {:transform-fn clerk/mark-preserve-keys
;;  :require-cljs true
;;  :render-fn    'hub.guide-render/render-tabs}
;; ```
;;
;; Clerk 会自动读取 classpath 上的 `hub/guide_render.cljs`，在浏览器 SCI 里加载它！本仓库的 `emmy-lab/notebooks/emmy/multiviewer.clj` 就用到了同款模式（`'emmy/render-literal`）。点击下面的标签试试切换不同 Clerk 视图：

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer
  {:transform-fn clerk/mark-preserve-keys
   :require-cljs true
   :render-fn 'hub.guide-render/render-tabs}
  (array-map
   "公式视图 (TeX)" (clerk/tex "E = \\frac{1}{2}m\\dot{x}^2 + \\frac{1}{2}k x^2")
   "源码视图 (Code)" (clerk/code "(defn energy [m k x v]\n  (+ (* 0.5 m v v) (* 0.5 k x x)))")
   "数据视图 (Table)" (clerk/table [{:t 0.0 :x 1.0 :v 0.0 :E 0.5}
                                   {:t 0.5 :x 0.878 :v -0.479 :E 0.5}
                                   {:t 1.0 :x 0.540 :v -0.841 :E 0.5}])
   "说明视图 (MD)" (clerk/md "这里四个标签页的内容**全部由 JVM 端不同的内置 Viewer 生成**，浏览器端的 `hub.guide-render/render-tabs` 只调用一次 `[render/inspect-presented selected]` 即可复用 Clerk 的全套渲染能力！")))

;; ### 现场演示 4（L5 `:require-cljs true` + Canvas 动画）
;;
;; 同一个外部命名空间里的 `hub.guide-render/render-lissajous` 展示了如何用 `reagent.core/with-let` 的 `finally` 块安全清理 `requestAnimationFrame`（避免切换笔记或重渲染时动画泄漏）。
;;
;; > **关于 `nextjournal.clerk.render.hooks`**：Clerk 也预加载了 `hooks/use-state`、`hooks/use-effect`、`hooks/use-ref` 等 React Hook 封装；但请记住它们**只能**在 React 函数组件（如 Reagent 的 `:f>` 语法）内部调用。如果你用的是普通 Reagent `:render-fn` 向量，优先使用 `r/with-let` + `r/atom` + `:ref` 更稳妥，不会触发 `Invalid hook call`。
;; >
;; > **关于 `clerk/eval-cljs`**：在极少数需要从 JVM 动态向浏览器下发一段 CLJS 求值时，可以使用 `(clerk/eval-cljs '(js/console.log "hi"))` 或 `clerk/eval-cljs-str`。

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer
  {:transform-fn clerk/mark-presented
   :require-cljs true
   :render-fn 'hub.guide-render/render-lissajous}
  {:a 3 :b 2 :delta 0.6 :color "#0f766e" :label "Lissajous 曲线"})

;; ---
;; ## 第 6 章：双向同步状态 (`::clerk/sync`) —— 连接浏览器 UI 与 JVM 计算（L4 层）
;;
;; 第 5 章的状态只留在浏览器里。如果我们希望**拖动滑块时，真正把参数传回 JVM，重新用 Clojure / Emmy / 求解器计算表格、公式和图表**，就需要 `::clerk/sync true`！
;;
;; 核心机制只有 3 步：
;; 1. 用 **`defonce`** 定义 atom 并标注 `^{::clerk/sync true}`（用 `def` 的话每次重算都会重置状态！）。
;; 2. 在 Viewer 的 `:render-fn` 中把 **Var 符号** 传进去，让浏览器 SCI 直接解引用/修改对应的同步 atom：
;;    ```clojure
;;    (list 'fn '[data] (list render-form (symbol state-var) 'data))
;;    ```
;;    本仓库的 `sicm.viewer/bound-view`、`hamming.client/attach` 和 `emmy.lab/viewer` 全部采用这一技巧！
;; 3. 任何引用了 `@!wave` 的下游单元格，都会在 atom 变化后由 Clerk 的依赖图自动重算并推送给浏览器。
;;
;; > **性能提示**：连续拖动 `<input type="range">` 时不要每像素都打回 JVM。`sicm-emmy` 在浏览器端做了 **110ms 防抖**，`emmy-lab` 做了 **120ms 防抖**——先用本地 DOM/Canvas 丝滑更新预览，停手后一次同步给 JVM。

;; ### 现场演示 5：拖动滑块或点预设，实时驱动 JVM 重算公式、表格与 Vega-Lite 图

^{::clerk/visibility {:code :show :result :hide}}
(def wave-presets
  [["经典阻尼" {:freq 2.0 :damping 0.18 :phase 0.0}]
   ["高频振荡" {:freq 4.2 :damping 0.08 :phase 0.6}]
   ["过阻尼衰减" {:freq 1.1 :damping 0.55 :phase 0.0}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !wave (atom (second (first wave-presets))))

^{::clerk/visibility {:code :hide :result :hide}}
(defn wave-samples [{:keys [freq damping phase]}]
  (mapv (fn [i]
          (let [t (* 0.1 i)
                y (* (Math/exp (* (- damping) t)) (Math/cos (+ (* freq t) phase)))]
            {:t (Double/parseDouble (format "%.1f" t))
             :y y}))
        (range 101)))

^{::clerk/visibility {:code :hide :result :hide}}
(defn wave-controls [state-var presets]
  (clerk/with-viewer
    {:transform-fn clerk/mark-presented
     :render-fn
     (list 'fn '[presets]
           (list
            '(fn [state presets]
               (let [{:keys [freq damping phase]} @state
                     update-k (fn [k e]
                                (let [v (js/parseFloat (.. e -target -value))]
                                  (swap! state assoc k v)))]
                 [:div.cg-panel
                  [:div.cg-panel-head
                   [:strong "同步参数控制台（修改后同步至 JVM 的 !wave）"]
                   (into [:div {:style {:display "flex" :flex-wrap "wrap" :gap "0.35rem"}}]
                         (for [[label p] presets
                               :let [active? (= p @state)]]
                           [:button.cg-btn.cg-btn-ghost
                            {:type "button" :aria-pressed active?
                             :on-click (fn [_] (reset! state p))}
                            label]))]
                  [:div.cg-controls
                   [:label.cg-slider
                    [:span "角频率 ω"]
                    [:input {:type "range" :min 0.5 :max 6.0 :step 0.1 :value freq
                             :on-change #(update-k :freq %)}]
                    [:output (.toFixed freq 1)]]
                   [:label.cg-slider
                    [:span "阻尼系数 ζ"]
                    [:input {:type "range" :min 0.0 :max 1.0 :step 0.02 :value damping
                             :on-change #(update-k :damping %)}]
                    [:output (.toFixed damping 2)]]
                   [:label.cg-slider
                    [:span "初相位 φ"]
                    [:input {:type "range" :min -3.14 :max 3.14 :step 0.05 :value phase
                             :on-change #(update-k :phase %)}]
                    [:output (.toFixed phase 2)]]]]))
            (symbol state-var) 'presets))}
    presets))

^{::clerk/visibility {:code :show :result :show}
  ::clerk/width :wide}
(wave-controls #'!wave wave-presets)

;; 下面的 **KaTeX 公式、统计表和 Vega-Lite 曲线** 全部在 JVM 端根据 `@!wave` 实时重算：

^{::clerk/visibility {:code :hide :result :show}
  ::clerk/width :wide}
(let [{:keys [freq damping phase] :as w} @!wave
      pts (wave-samples w)
      ys (map :y pts)
      peak (apply max ys)
      trough (apply min ys)
      final-y (:y (last pts))]
  (clerk/col
   (clerk/tex (format "x(t) = e^{-%.2f t} \\cos(%.1f t %+.2f)"
                      (double damping) (double freq) (double phase)))
   (clerk/row
    (clerk/table [{:指标 "最大值" :数值 (format "%.4f" peak)}
                  {:指标 "最小值" :数值 (format "%.4f" trough)}
                  {:指标 "t=10s 末值" :数值 (format "%.4f" final-y)}
                  {:指标 "当前同步状态" :数值 (pr-str w)}])
    (clerk/vl
     {:width 420 :height 200
      :data {:values pts}
      :mark {:type "line" :color "#0f766e" :strokeWidth 2.4}
      :encoding {:x {:field "t" :type "quantitative" :title "t (s)"}
                 :y {:field "y" :type "quantitative" :scale {:domain [-1.05 1.05]} :title "x(t)"}}}))))

;; 你甚至可以直接在 **nREPL（端口 `7870`）** 里远程遥控浏览器画面：
;;
;; ```clojure
;; (reset! hub.clerk-guide/!wave {:freq 5.0 :damping 0.05 :phase 1.2})
;; (swap!  hub.clerk-guide/!wave assoc :damping 0.4)
;; ```

;; ---
;; ## 第 7 章：扩展大型引擎 —— 本仓库 5 套工程的架构全景（L6 & L7 层）
;;
;; 当页面需要 WebGL2、复杂物理引擎或成百上千页交互书稿时，只靠内联 Reagent 就不够了。下表总结了本仓库里已经验证可跑的 **7 层扩展阶梯**，做新项目时按需选最轻的一层即可：
;;
;; | 层级 | 技术手段 | 代表模块 | 优点 | 代价 / 注意点 |
;; | --- | --- | --- | --- | --- |
;; | **L1** | 内置 Viewer（`md`/`tex`/`table`/`vl`/`plotly`/`row`） | 全部模块 | 零 JS，最快出结果 | 交互受限于内置组件 |
;; | **L2** | `:pred` + `:transform-fn` + `:add-viewers` | 本教程第 4 章 | 领域数据自动美观呈现 | 仍是 JVM 生成的静态描述 |
;; | **L3** | 内联 quoted `:render-fn` + `r/with-let` | `sicm.emmy-view` | 零往返客户端交互 | 代码在 quote 里，无 IDE 跳转 |
;; | **L4** | `::clerk/sync` + `defonce` + 防抖回写 | `sicm-emmy`、`hamming`、`little-learner` | 浏览器操控 + JVM 符号/数值真计算 | 必须防抖；不可用 `def` |
;; | **L5** | `:require-cljs true` + 外部 `.cljs` + `inspect-presented` | `emmy.multiviewer`、本教程 `hub.guide-render` | 完整 CLJS 编辑体验，可复用 Clerk 子视图 | 只能 require 预加载 SCI 命名空间 |
;; | **L6** | Setup cell 注入 `<script>` + `revision` hash 去重 + `:ref` + `rAF` + `isConnected` | `sicm.viewer`、`hamming.client`、`learner.view`、`emmy.lab` | 可承载大型 JS/WebGL2/自编译 CLJS，支持 Shadow DOM 隔离 | 需管理挂载、卸载与样式隔离 |
;; | **L7** | `iframe` + `srcDoc` sandbox + `.cljc` 同构模型 | `noc.notebook`（Quil） | 极强隔离，可直接嵌入完整独立 HTML 实验 | 通信需 `postMessage`/URL 参数，不共享 CSS |
;;
;; ### 现场演示 6（L6 & L7）：Shadow DOM 样式隔离 vs `iframe` `srcDoc` 沙箱

^{::clerk/visibility {:code :show :result :show}
  ::clerk/width :wide}
(clerk/row
 (clerk/caption
  "L6 · Shadow DOM 隔离：内部写了全局 p { color: #b91c1c } 却不会污染 Clerk 页面"
  (clerk/with-viewer
    {:transform-fn clerk/mark-presented
     :render-fn
     '(fn [{:keys [title body]}]
        [:div {:style {:min-height "128px"}
               :ref (fn [host]
                      (when (and host (not (.-shadowRoot host)))
                        (let [root (.attachShadow host (clj->js {:mode "open"}))]
                          (set! (.-innerHTML root)
                                (str "<style>"
                                     ":host{display:block;border:1px solid #cbd5e1;border-radius:10px;padding:12px 14px;background:#fff;}"
                                     "p{margin:6px 0 0;color:#b91c1c;font-weight:600;font-size:14px;}"
                                     "h4{margin:0;color:#0f172a;font-size:15px;}"
                                     "</style>"
                                     "<h4>" title "</h4>"
                                     "<p>" body "</p>")))))}])}
    {:title "Shadow DOM 独立样式域"
     :body "这段文字是红色的，但整篇 Clerk 笔记里其他段落颜色完全不受影响——emmy.lab 正是靠这种方式把 20 个 WebGL 实验嵌进 Clerk 的。"}))
 (clerk/caption
  "L7 · iframe srcDoc 沙箱：独立 JS 环境与生命周期"
  (clerk/with-viewer
    {:transform-fn clerk/mark-presented
     :render-fn
     '(fn [html]
        [:iframe {:title "srcDoc 沙箱示例"
                  :sandbox "allow-scripts"
                  :srcDoc html
                  :style {:width "100%" :height "134px" :border "1px solid #cbd5e1"
                          :border-radius "10px" :background "#fcfdf9"}}])}
    "<!doctype html><html><body style='margin:0;padding:14px;font-family:sans-serif;color:#0f172a'>
       <div style='display:flex;justify-content:space-between;align-items:center'>
         <strong style='font-size:14px'>sandbox=\"allow-scripts\" 独立沙箱</strong>
         <button id='b' style='padding:5px 10px;border:0;border-radius:6px;background:#0f766e;color:#fff;cursor:pointer'>点击 +1</button>
       </div>
       <p style='font-size:13px;color:#475569;margin:10px 0 0'>独立计数：<b id='n'>0</b>（JS 完全隔离于主页面）</p>
       <script>let n=0;document.getElementById('b').addEventListener('click',()=>{n++;document.getElementById('n').textContent=n;});</script>
     </body></html>")))

;; ---
;; ## 第 8 章：静态构建、自动化测试与 8 大避坑清单
;;
;; ### 8.1 静态构建 (`clerk/build!`)
;;
;; Clerk 可以把整套笔记编译成可直接部署到 GitHub Pages 或本地双击打开的静态 HTML：
;;
;; ```clojure
;; (clerk/build! {:paths ["notebooks/index.clj" "notebooks/clerk_guide.clj"]
;;                :index "notebooks/index.clj"
;;                :package :single-file   ;; 或 :directory
;;                :out-path "public/build"})
;; ```
;;
;; 注意：静态包没有运行中的 JVM，因此**纯客户端交互（L3 / L5 / L6 / L7）仍可流畅运行**，而需要回写 JVM 重算的 `::clerk/sync` 单元则应像 `sicm-emmy` 和 `emmy-lab` 那样同时提供纯前端离线模式。
;;
;; ### 8.2 自动化测试笔记（不用手动点开每一页）
;;
;; 本仓库 `hub/test/hub/index_test.clj` 和 `sicm-emmy/test/sicm/emmy_course_test.clj` 使用的验证套路非常简洁可靠：
;;
;; ```clojure
;; (require '[nextjournal.clerk :as clerk]
;;          '[nextjournal.clerk.viewer :as v]
;;          '[nextjournal.clerk.webserver :as ws])
;;
;; (clerk/show! "notebooks/clerk_guide.clj")
;; (assert (nil? (:error @ws/!doc)))                       ;; 确认所有 cell 无异常
;; (assert (seq (v/extract-sync-atom-vars @ws/!doc)))      ;; 确认同步 atom 被正确识别
;; ;; 还可以 reset! 同步 atom 触发重算，再在 finally 中恢复初值！
;; ```
;;
;; ### 8.3 8 大高频避坑清单
;;
;; 1. **`:render-fn` 传了 JVM 匿名函数，或在 `.clj` 内联 form 中写了 `#js`**：前者会被 `validate-viewer!` 拒绝，后者会让 JVM 端解析报 `No reader function for tag js`；请传 quoted form (`'(fn ...)`) 或全限定符号 (`'ns/fn`)，并用 `(clj->js ...)` 代替 `#js`。
;; 2. **`:transform-fn` 漏掉 `mark-presented` 或 `mark-preserve-keys`**：Vega-Lite spec 或容器 map 会被递归改写成 Clerk 描述对象，导致浏览器渲染异常。
;; 3. **同步状态用了 `def` 而不是 `defonce`**：每次代码热重载都会把用户滑块重置回默认值。
;; 4. **连续拖动滑块未做防抖**：每个像素变化都触发 JVM 重算和 WebSocket 广播，造成卡顿（参考 `sicm-emmy` 110ms / `emmy-lab` 120ms 防抖）。
;; 5. **在 `:ref` 或 `requestAnimationFrame` 里忘记检查 `isConnected` 或忘记清理**：切换笔记或重渲染后会出现幽灵定时器与内存泄漏。
;; 6. **直接修改 `deps.edn` / `:paths` 却没把 `.cljs` 所在目录加入 classpath**：`:require-cljs true` 只能读取 classpath 上的源码文件。
;; 7. **在普通 Reagent 向量里直接调用 `hooks/use-state`**：React Hooks 必须在函数组件（如 `:f>`）中调用；普通 Reagent 渲染函数请用 `r/with-let` + `r/atom`。
;; 8. **冷 JVM 未预加载大型库（如 `emmy.env`）**：在启动入口先 `:require` 一次，能显著避免 Clerk 分析阶段耗时暴涨或状态异常。
;;
;; ---
;;
;; 恭喜你读完！你可以随时打开 [hub/notebooks/clerk_guide.clj](file:///Users/kevinli/.gemini/antigravity/scratch/clerk-notebooks/hub/notebooks/clerk_guide.clj) 与 [hub/src/hub/guide_render.cljs](file:///Users/kevinli/.gemini/antigravity/scratch/clerk-notebooks/hub/src/hub/guide_render.cljs) 边改边看热重载效果，也可以返回 [Clerk Notebooks 总览](http://127.0.0.1:7770/) 继续探索本仓库的其他 5 套实战项目。
