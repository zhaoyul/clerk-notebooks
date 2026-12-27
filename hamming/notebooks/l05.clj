^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l05
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L05")

;; # 05 · 计算机应用史
;;
;; 《学习的艺术》 · 第 5 章 · 计算机应用史
;;
;; **给一台昂贵的回旋加速器接上小计算机, 即使束流不变, 能多做多少有效实验?**
;;
;; 杰克·凯恩提出把一台 SDS 910 接到布鲁克黑文的回旋加速器上. 小机器一边采集和整理数据, 一边把结果显示在示波器上. 如果样品偏离束流中心, 或光谱边缘出现值得追查的现象, 研究者就能当场停机调整, 省下剩余的机时.

(l/contents "L05")

;; ## 提前终止能省下多少机时
;;
;; 设正常实验要 60 分钟, 有一部分运行从一开始就注定无效. 在线检查能在第 t 分钟认出全部无效运行, 每轮另花 c 分钟, 且不会误停正常实验. 这里计算长期平均值, 参数用来探索盈亏边界, 并非对那台设备的实测.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [50 10 5]))

(v/controls #'!inputs "L05")

(v/plot #'!inputs "L05")

(v/metrics #'!inputs "L05")

;; 沿横轴增加无效运行占比, 看在线检查的平均用时何时低于 60 分钟. 切换对照后圆点落在两线交点, 提前终止的节省刚好抵消检查开销.

;; ## 推导与计算

(clerk/tex "\\bar T=(1-p)60+pt+c,\\qquad G=\\frac{60}{\\bar T}")

;; 把成功与失败各自花费的时间按概率加权, 再加上每轮都有的开销. 两种方案每轮成功率同为 1−p, 计算单位机时的有效产出之比时, 这项会约掉.

^{::clerk/visibility {:code :show :result :show}}
(let [[pct t c] @!inputs
      p (/ pct 100.0)
      avg (+ 60 c (* p (- t 60)))]
  {:minutes avg
   :saved (- 60 avg)
   :throughput-factor (/ 60.0 avg)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L05")

(v/journal "L05")

(v/pair "L05")

(v/nav "L05")
