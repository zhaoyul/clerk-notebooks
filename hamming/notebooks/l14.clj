^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns l14
  {:nextjournal.clerk/visibility {:code :hide :result :show}
   :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.view :as l]
            [hamming.viewer :as v]))

(v/setup)

(v/nav "L14")

;; # 14 · 数字滤波器 I
;;
;; 《学习的艺术》 · 第 14 章 · 数字滤波器—I
;;
;; **把 9 Hz 的余弦波每秒采 12 次, 为什么会看见一条 3 Hz 的曲线?**
;;
;; 在海军研究生院, Hamming 见过一组研究者专门用设备把高频信号搬到低频, 以便后续采样. 他从采样时相位会重合这一点出发, 说服团队在合适的条件下让采样本身完成这一步. 撤掉整架降频设备之后, 剩下的系统反而工作得更好.

(l/contents "L14")

;; ## 在同一排样本上叠放两条波
;;
;; 取一秒钟的零初相单一余弦, 叠上均匀采样点和能穿过这些点的最低非负频率余弦. 真实的带通信号要另外核对带宽和频谱是否交叠. 这里仅检验同一组样本能否区分两条候选曲线.

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !inputs (atom [9 12]))

(v/controls #'!inputs "L14")

(v/plot #'!inputs "L14")

(v/metrics #'!inputs "L14")

;; 先看样本圆点, 再看两点之间的轨迹. 切换对照把采样率提高到 24 Hz, 两条波完全重合. 还可以把采样率调成 9 Hz 试试.

;; ## 推导与计算

(clerk/tex "f_a=\\min_{k\\in\\mathbb Z}|f-k f_s|,\\qquad x_n=\\cos(2\\pi f n/f_s)")

;; 采样时刻为 n 除以采样率. 频率增减任意整数倍采样率, 在这些时刻相位只改变整圈. 余弦又是偶函数, 可以把负频率折回正侧. 选最近的采样率整数倍, 就能找到折回后的频率.

^{::clerk/visibility {:code :show :result :show}}
(let [[f fs] @!inputs
      k (Math/round (double (/ f (double fs))))
      alias (Math/abs (double (- f (* k fs))))]
  {:nyquist (/ fs 2.0) :alias alias :difference (- f alias)})

;; ## 自测与笔记
;;
;; 先写下自己的判断, 再点问题核对答案.

(v/exercise "L14")

(v/journal "L14")

(v/pair "L14")

(v/nav "L14")
