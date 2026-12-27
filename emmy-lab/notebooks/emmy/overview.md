# Emmy 教程概览

Emmy 是一个 Clojure/ClojureScript 实现的计算机代数系统, 基于 MIT 的 scmutils 系统.
它专为数学和物理研究设计, 是学习经典力学和微分几何的理想工具.

## 数学实验室

在项目根目录运行 `clojure -X:clerk`, 进入 [Clerk 实验室](http://localhost:7777/notebooks/emmy/gallery). 要边操作边读代码, 可直接打开 [Rule 30](http://localhost:7777/notebooks/emmy/rule_30) 或 [环面测地线](http://localhost:7777/notebooks/emmy/toroid). 每份笔记用 `scenes` 定义场景, 用 `::clerk/sync` 同步 `!scene`. 画布和下方引用该状态的计算会随参数变化. 画布内切换实验时, 笔记正文仍保留当前主题.

[打开总览笔记](gallery.clj). 20 个交互实验对应 17 份 Clerk 笔记, 其中 4 个拓扑曲面共用一份笔记. 每个实验都可从「全部实验」跳转, 也可以从「查看源码」查看当前模型和配套代码.

### 用笔记驱动 Viewer

打开 [Rule 30](http://localhost:7777/notebooks/emmy/rule_30), 点击画布上方的「双种子 · 90」. 上方动画和下方 JVM 计算的完整图案使用同一份规则、种子和深度. 拖动滑块后, 查看笔记末尾的 `@!scene`.

在启动 Clerk 的同一个 REPL 中, 可以直接改变当前笔记的状态.

```clojure
(require '[nextjournal.clerk :as clerk])
(clerk/show! "notebooks/emmy/rule_30.clj")
(reset! emmy.rule-30/!scene {:id :rule :rule 90 :depth 48 :seeds [40 56]})
(swap! emmy.rule-30/!scene assoc :rule 110)
(reset! emmy.rule-30/!scene (second (first emmy.rule-30/scenes)))
```

编辑笔记的 `scenes` 向量并保存, 再点击对应按钮应用新参数. `defonce` 保留当前操作状态. 切换模型时用 `reset!` 替换整份参数. 画布通过 Clerk Viewer 挂载在当前页面, 浏览器连续输入停下约 120 毫秒后回写参数. 播放进度、相机和缩放保留在浏览器.

### 离线放映

在项目根目录使用已有的 Clojure CLI 和项目依赖生成单个 HTML. 首次构建需要取得 `deps.edn` 的依赖. 成品可直接用浏览器打开, 无需 Node.js、联网或启动本地服务.

```sh
clojure -M -m emmy.lab emmy-lab.html
```

- 点击「自动巡演」进入循环播放. 默认每项约 12 秒, 双摆为 18 秒. 拖动画布、修改参数或按方向键可以接管演示. 离线版还可在打开地址末尾加 `#knot` 等片段直接进入指定实验.
- 使用左右方向键切换实验, 在画布获得焦点时按空格暂停或继续. 暂停后可单步前进 1/30 秒.「回到起点」保留参数,「恢复默认」恢复初值和视角.
- 拖动三维模型可旋转视角, 滚轮和加减按钮用于缩放. 右下角下载按钮保存当前画布为 PNG. 系统要求减少动态效果时, 默认暂停, 可主动点击播放.
- 可以从「解除耦合」和「强耦合」的差异讲起, 再切到混沌双摆观察微扰放大, 最后用「改写势能」把双势阱换成晶格, 让观众比较两幅相图.

### 实验索引

| 编号 | 实验与笔记 | 离线入口 | 可以试什么 |
| --- | --- | --- | --- |
| 01 | [椭球上的双质点](double_ellipsoid.clj) | `#coupled` | 对照有无弹簧时的距离和能量 |
| 02 | [三轴椭球](ellipsoid.clj) | `#ellipsoid` | 设为等半轴、零重力, 验证大圆 |
| 03 | [环面测地线](toroid.clj) | `#torus` | 比较外缘圆和穿越内缘的轨迹 |
| 04 | [混沌双摆](double_pendulum.clj) | `#double` | 把初始角差降至 0, 再提高到 0.012 |
| 05 | [单摆相图](phase_portrait.clj) | `#pendulum` | 在振荡和连续旋转之间切换 |
| 06 | [四次方势阱](quartic_well.clj) | `#well` | 改变二次项, 看双阱合并 |
| 07 | [三维谐振子](oscillator.clj) | `#oscillator` | 比较整数频率比和轻微失谐 |
| 08 | [环面纽结管](pq_knot.clj) | `#knot` | 在三叶结和五叶结之间切换 |
| 09 | [Frenet–Serret 标架](frenet_serret.clj) | `#frenet` | 观察切向量、主法向量和副法向量的方向 |
| 10 | [莫比乌斯带](klein.clj) | `#mobius` | 跟随边界上的点绕两圈 |
| 11 | [克莱因环](klein.clj) | `#bagel` | 寻找扭转的 8 字形截面 |
| 12 | [克莱因瓶](klein.clj) | `#klein` | 调低曲面强度, 观察自交 |
| 13 | [普吕克锥面](klein.clj) | `#conoid` | 旋转观察竖直中心轴 |
| 14 | [对偶数与切线](differential.clj) | `#dual` | 拖动采样点, 读取 ε 的系数 |
| 15 | [泰勒逼近](taylor_series.clj) | `#taylor` | 在 x=1.5 观察 log(1+x) 的截断误差 |
| 16 | [函数代数](function_algebra.clj) | `#algebra` | 对照三阶导数曲面和二维不等式 |
| 17 | [同一表达式的四种视图](multiviewer.clj) | `#views` | 切换三角恒等式和乘积求导, 对照 TeX 与符号结构 |
| 18 | [从符号到程序](compiler.clj) | `#compiler` | 找出两种编译目标复用的平方项 |
| 19 | [元胞自动机](rule_30.clj) | `#rule` | 切换规则 30、90、110, 修改第一行的种子 |
| 20 | [改写势能](playground.clj) | `#playground` | 按 Ctrl/⌘ + Enter 重新计算力和相图 |

### 通过 Clerk 阅读推导

在项目根目录运行 `clojure -M`, 然后在 REPL 中执行以下表达式. 如已有 Clerk 服务, 直接调用 `show!`. 首次展示会编译 ClojureScript.

```clojure
(require '[nextjournal.clerk :as clerk])
(clerk/serve! {:browse? true :watch-paths ["notebooks"]})
(clerk/show! "notebooks/emmy/gallery.clj")
```

要浏览推导, 可将最后一行的文件名改为表中的笔记名, 如 `notebooks/emmy/toroid.clj`.

### 模型与精度

- [models.clj](models.clj) 用 Emmy 建立拉格朗日量、自动微分和编译数值函数. [lab.clj](lab.clj) 把函数、ClojureScript、样式和示例源码嵌入页面. 三维曲面优先使用 WebGL2, 无法使用时通过 Canvas 绘制同一套网格. 原有 MathBox 用例见 [演讲复盘](talk_recap.clj).
- 角度以弧度计. [dynamics.cljs](dynamics.cljs) 以 1/240 秒为基本步长. 椭球用四阶对称组合的 RATTLE 施加位置和切向速度约束, 三维谐振子用解析解, 摆、环面和势阱用四阶 Runge–Kutta. 初始尾迹按方程从初值向过去取样. ΔE 是当前能量减去初始能量, 单摆以最低点为势能零点.
- 「改写势能」通过[对偶数](formulas.cljs)计算梯度, 支持单个算术式或 `(fn [x] (square x))`. 可用 x、数字、`+`、`-`、`*`、`sin`、`cos`、`square` 和 `fourth`. 输入上限为 300 字符, 只接受有限的算术子集. 无需执行外部代码. 输入不合法时保留上一份有效结果.

### 回归测试

在项目根目录生成离线文件后, 分别运行 JVM 和 Node.js 测试. Node.js 测试只用内置模块, 推荐 22.8 或更高版本.

```sh
clojure -M:test -m emmy-lab-test
node test/emmy_lab_test.cjs emmy-lab.html
node test/emmy_browser_check.cjs emmy-lab.html Emmy-Browser-Check.html
```

最后一条命令生成独立的浏览器自检页. 用浏览器打开 `Emmy-Browser-Check.html` 并保持标签页可见, 它会在 1366 × 820 和 390 × 844 两种视口下各检查 20 个实验. 页面显示使用的绘图方式, 检查画布帧变化、参数、播放、暂停、单步、复位和源码. 可点击「保存报告」导出本地 JSON. 窄屏视口用于验证布局, 触屏手势和全屏仍需在对应设备上确认.

[JVM 测试](../../test/emmy_lab_test.clj) 核对符号视图、自动微分、标架和能量. [离线文件测试](../../test/emmy_lab_test.cjs) 直接加载已编译脚本, 检查目录、曲面网格、求导、模型守恒量、规则演化和非法输入. 8 个动力学模型分别运行 180 秒, 再以全部滑块取最低值和最高值分别运行 25 秒.

## 教程结构

### 入门篇
- **[intro.clj](intro.clj)** - Emmy 核心概念与基本用法
  - 基本算术运算
  - 符号计算基础
  - 表达式渲染
  - 向量与矩阵

### 符号计算
- **[symbolic.clj](symbolic.clj)** - 符号表达式与简化
  - 创建符号
  - 表达式简化
  - 三角函数与指数对数
  - 抽象函数 (literal-function)

### 微积分
- **[calculus.clj](calculus.clj)** - 自动微分与数值方法
  - 微分算子 D
  - 高阶导数
  - 偏导数
  - 数值积分
  - 泰勒级数

### 经典力学
- **[mechanics.clj](mechanics.clj)** - 拉格朗日与哈密顿力学
  - 状态空间
  - 拉格朗日量
  - 欧拉-拉格朗日方程
  - 哈密顿量与哈密顿方程
  - 守恒量

### 交互与可视化
- **[multiviewer.clj](multiviewer.clj)** - 切换原式与化简结果的 TeX 和 Clojure 表示
- **[compiler.clj](compiler.clj)** - 对同一信号求导, 比较 Clojure 与 JavaScript 源码, 核对数值误差
- **[interactive_demos.clj](interactive_demos.clj)** - MathBox 与第三方组件集成
  - MathBox 3D 曲线
  - ECharts 交互式曲线
- **[talk_recap.clj](talk_recap.clj)** - 演讲示例复盘与 MathBox 交互
  - 泰勒级数与双摆混沌
  - 环面纽结曲线, 势阱能量交换与环面轨迹

## 快速开始

```clojure
(require '[emmy.env :as e])

(e/simplify (e/+ (e/square (e/sin 'x)) (e/square (e/cos 'x))))
;; => 1

(e/->infix (e/simplify ((e/D e/cube) 'x)))
;; => "3 x²"

(defn L-harmonic [m k]
  (fn [[_ x v]]
    (e/- (e/* 1/2 m (e/square v))
         (e/* 1/2 k (e/square x)))))
```

## 相关资源

- Sam Ritchie 在 [Clojure/Conj 2023 的演讲](https://www.youtube.com/watch?v=B9kqD8vBuwU) 与[配套项目](https://github.com/sritchie/clojure-conj-2023)
- Sam Ritchie 在 [Strange Loop 2023 的演讲](https://www.youtube.com/watch?v=Jv2JgzAl5yU) 与[配套项目](https://github.com/sritchie/strange-loop-2023)
- [Emmy 官方文档](https://emmy.mentat.org/)
- [Emmy GitHub](https://github.com/mentat-collective/emmy)
- [SICM 在线教材](https://mitpress.mit.edu/sites/default/files/titles/content/sicm_edition_2/book.html)
- [scmutils 参考手册](https://groups.csail.mit.edu/mac/users/gjs/6946/refman.txt)
