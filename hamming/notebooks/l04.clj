^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l04
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L04")

;; # 04 · 计算机史 · 软件
;;
;; 《学习的艺术》 · 第 4 章 · 计算机史—软件
;;
;; **在一段程序前面插入两条指令, 到底有多少个地址需要改写?**
;;
;; 早期程序员直接写二进制地址. 漏写几条指令时, 为了省去重排地址的麻烦, 他们干脆跳到空白处打补丁, 再跳回来. 汉明回忆, 他和一位同事曾花一年为 IBM 701 编写绝对地址程序. 改用符号系统后轻松得多, 推广时却少有人响应.

(l/contents "L04")

;; ## 看符号地址如何吸收一次插入
;;
;; 下面有 8 个单元 A 到 H, 外部指令一共引用它们 8 次, 有的重复, 有的从未被引用. 在选定位置之前插入连续的空单元, 分别数数移动的单元和要改的旧地址. 假定没有相对寻址, 也没有可复用的空隙.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [2 2]))

(v/controls #'!inputs "L04")

(v/plot #'!inputs "L04")

(v/metrics #'!inputs "L04")

;; 把插入点移到 F 之前, 看底部还能保持原值的引用有几个. 再单独改变新增单元数, 观察改写次数和新地址怎样变化.

;; ## 推导与计算

(clerk/tex "a'=a+m\\,\\mathbf{1}\\{a\\geq k\\},\\qquad N=\\sum_{j=1}^{8}\\mathbf{1}\\{a_j\\geq k\\}")

;; 地址从 0 开始, 位于 k 及之后的旧单元都往右挪 m 格. 每个外部引用单独计数, 即使指向同一目标也要分别修正. 换成符号引用后, 汇编器就能接手这些修正.

^{::clerk/visibility {:code :show :result :show}}
(let [[k m] @!inputs
      targets [1 2 3 3 5 6 7 7]
      moved? (fn [a] (>= a k))]
  {:moved (- 8 k)
   :rewrites (count (filter moved? targets))
   :address-H (+ 7 m)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L04")

(v/journal "L04")

(v/pair "L04")

(v/nav "L04")
