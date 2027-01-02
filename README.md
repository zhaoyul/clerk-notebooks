# Clerk Notebooks 合集

将最近两天（2026-12-26）在 GitHub 更新的 5 套 Clerk Notebook（分布在 4 个仓库中）整理到一个统一工程目录中，保留各模块独立的依赖与测试，并提供统一的索引页与 Babashka 入口。

## 模块清单

| 目标名 | 目录 | 来源仓库与提交 | Clerk 端口 | nREPL 端口 | 内容概览 |
| --- | --- | --- | --- | --- | --- |
| `hub` | `hub/` | 本工程索引页 | `7770` | `7870` | 全部 6 个入口的导航与状态卡片，附 [Clerk Notebook 深度实战教程](hub/notebooks/clerk_guide.clj)（`http://127.0.0.1:7770/notebooks/clerk_guide`） |
| `emmy-lab` | `emmy-lab/` | `zhaoyul/webdev-tutorials` (`a85360a`) | `7784` | `7884` | Emmy 数学实验室（20 个交互实验 / 17 份笔记 + 基础教程，支持离线 HTML 导出） |
| `nature-of-code` | `nature-of-code/` | `zhaoyul/nature-of-code-clj` (`55248ae`) | `7779` | `7878` | *The Nature of Code* 中文实验书（152 练习 + 12 项目可求值解答 + Quil 交互实验） |
| `sicm` | `sicm-emmy/` | `zhaoyul/sicm-emmy` (`b07edde`) | `7780` | `7880` | SICM 双版可视化读本（63 个力学实验 / 138 条独立导读） |
| `emmy-course` | `sicm-emmy/` | `zhaoyul/sicm-emmy` (`b07edde`) | `7781` | `7881` | 用 Clojure 学 Emmy（12 课中文 Clerk 教程 / 36 个交互实验） |
| `hamming` | `hamming/` | `zhaoyul/learn-clojure` (`3a156f5`) | `7782` | `7882` | Hamming 双册（《学会学习》30 章 / 450 实验 + 《概率的艺术》10 章 / 148 例题） |
| `little-learner` | `little-learner/` | `zhaoyul/learn-clojure` (`9bb377b`) | `7783` | `7883` | *The Little Learner*（215 个小节笔记 / 396 个交互实验） |

## 快速开始

需要 JDK 17+、Clojure CLI、Babashka (`bb`) 和 Node.js。

```bash
bb list                      # 查看全部入口与端口
bb hub                       # 启动统一索引页 (http://127.0.0.1:7770)
bb start emmy-lab            # 启动 Emmy 数学实验室
bb start emmy-course         # 启动 Emmy 12 课教程
bb start sicm                # 启动 SICM 可视化读本
bb start hamming             # 启动 Hamming 双册
bb start little-learner      # 启动 The Little Learner
bb start nature-of-code      # 启动 The Nature of Code
```

除了 `nature-of-code`（固定由 `noc.dev` 管理默认端口）外，其他模块均支持自定义端口：

```bash
bb start hamming 7792 7892
```

## 运行测试

```bash
bb test                      # 运行全部 6 组验证 (Clojure + CLJS + Node)
bb test emmy-lab sicm-emmy   # 只运行指定模块
```

各模块验证内容：

- `hub`: 校验索引目录、端口唯一性及 Clerk 笔记求值
- `emmy-lab`: `emmy-lab-test`、导出 `build/emmy-lab.html`、`node test/emmy_lab_test.cjs`、生成 `build/Emmy-Browser-Check.html`
- `sicm-emmy`: `sicm.test-runner`（含 `emmy-course-test`、`viewer-test`、`reading-test`）与 `node test/numeric.cjs`
- `hamming`: `hamming.tests`
- `little-learner`: `learner.tests`
- `nature-of-code`: `noc.test-runner` 与 `./scripts/check-models`

## 私人书稿说明

本项目不包含任何私人电子书正文或原书插图。如需在本机对照原文阅读，可按各模块内的 `README.md` 将自己的材料放入以下已忽略目录：

- `hamming/local-books/`
- `little-learner/local-books/`
- `sicm-emmy/resources/book/`
