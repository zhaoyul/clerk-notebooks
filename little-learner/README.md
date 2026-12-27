# The Little Learner · 从一条直线到深度学习

Daniel P. Friedman 和 Anurag Mendhekar 著. 项目以用户归档的简体中文 Org 译稿为正文, 以本地 EPUB 为插图来源. 按问答顺序穿插 JVM Clojure 实验. 小节标题和实验提示由本项目补充.

## 仓库版运行说明

从仓库根目录进入 `notebooks/little-learner-clerk` 后运行 `clojure -M:start`. 打开 [本地目录](http://127.0.0.1:7783/). 也可以在 macOS 上双击此目录的 `Open-Clerk.command`. 测试命令是 `clojure -M:test`.

仓库版包含 215 个小节与 396 个可直接运行的实验. 中文译稿和原书插图仅保存在个人读本包内. 需要对照原文时, 将个人读本包中的整个 `local-books/` 目录复制到此目录, 与 `deps.edn` 并列, 然后重启 Clerk. 缺少这些材料时仍可使用目录、参数、图表、推导和 REPL 复算. 自动测试会在本地有书稿时额外核对全文覆盖.

服务默认只监听本机. nREPL 端口为 7883. 如需第二个独立进程, 可运行 `clojure -M:start 7793 7893`. 请使用 JDK 17 或更新版本和 Clojure CLI.

## 建议的三个入口

- 第 1 章从斜率和截距入手. 先隐藏答案, 自己预测输出, 再调节参数核对曲线.
- 第 13 章分类实验使用 150 条 Iris 样本, 来自本机 scikit-learn 数据包. 训练和留出测试按本项目方式划分.
- 附录 A 和 B 可对照标量计算图与张量计算图, 跟踪共享参数的梯度累加, 再检查连续存储与切片.

## 两种代码视图

原书代码保留 Scheme 记法. 其中有代换过程、占位符和依赖上下文的表达式. Clojure 对照用于阅读记法, 仍须遵守所在段落的作用域. 独立可执行的实现位于 src/learner. 每个实验有独立参数、结果、推导和可复制的 REPL 调用. 数据与曲线来自 Clojure. 浏览器负责呈现、公式拆解和本地笔记, 不执行原书中任意字符串. 手写的阅读进度和笔记保存在当前浏览器的本地存储中, 换端口前请先在目录底部导出. 实验值只随当前 Clerk 进程保留.

## 复现与差异

摩尔斯示例采用按书中编码与时移规则构造的模拟数据, 加入固定种子的噪声. 本机未找到随书发布的同一训练集. 普通卷积网络和残差网络分别训练, 网络检查点随项目保存, 用于快速推理. 分数仅代表该模拟集上的结果. 训练过程见 learner.training, 信号处理见 learner.signal. 译稿中可复算的舍入差异或算式歧义保留原样, 实验另附说明.

## 开发与测试

- notebooks/index.clj 是目录, notebooks/reader 中每个文件都是可独立求值的小节.
- src/learner/foundations.clj 实现基础函数、张量、回归和梯度下降.
- src/learner/optengine.clj、neurons.clj 与 optimizers.clj 实现优化器和网络模块.
- src/learner/autodiff.clj、appendix.clj 实现两套反向微分、张量存储与尾声实验.
- src/learner/networks.clj、training.clj、signal.clj 负责分类和信号.
- resources/learner/index.edn 保存章节、问答号和实验位置. 各实验由独立的 Clerk 同步 atom 驱动.
- clojure -M:test 运行算法测试和全书覆盖检查.

local-books 中的书稿与插图仅供个人阅读, 包含对应 Org 源文件和原始插图. 不要把完整项目同步到公开仓库.

