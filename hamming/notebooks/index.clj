^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns index
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.view :as p]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

;; # Richard W. Hamming
;;
;; 从问题出发, 在两本书之间读同一个概念. 逐节阅读, 在例子和推导旁验证自己的猜想.
;; 图形和计算可以单独复位. 笔记保存在当前浏览器中.

(l/export-notes)

(l/quick-start)

(p/quick-start)

;; ## 01 · 学会学习
;;
;; 汉明《学习的艺术》· 中文译本
;;
;; 从数字计算到研究选择. 第 10–13 章讨论编码与信息, 第 14–17 章讨论数字滤波,
;; 第 18–20 章讨论仿真, 第 30 章回到个人研究.
;;
;; 30 章中文正文按论题分为 251 节. 小节标题和编号为本版阅读导引.
;; 点击小节即可阅读中文正文. 如需对照原文, 可以在小节顶部打开中英对照.

(l/extra-links)

(l/search-book)

(l/library)

;; ## 02 · 概率的艺术
;;
;; The Art of Probability for Scientists and Engineers
;;
;; 前四章从样本空间讲到等待时间, 接着考察连续分布、均匀性和熵.
;; 最后三章用模型、极限定理和数值模拟检查推断.

(p/search-book)

(p/library)
