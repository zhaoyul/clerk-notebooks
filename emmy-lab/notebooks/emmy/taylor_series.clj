^{:nextjournal.clerk/visibility {:code :hide :result :show}}
(ns emmy.taylor-series
  "把微分算子放进指数. 运行 (nextjournal.clerk/show! \"notebooks/emmy/taylor_series.clj\")."
  (:require [emmy.lab :as lab]
            [nextjournal.clerk :as clerk]
            [emmy.env :as e]))

{:nextjournal.clerk/visibility {:code :hide :result :show}}

(clerk/md "# 把微分算子放进指数

拖动最高次数, 看原函数与多项式在原点附近贴合. 换成 log(1+x) 后把采样点移到 1.5. 此时多项式的阶数越高, 误差反而可能越大.")

^{::clerk/visibility {:code :show :result :hide}}
(def scenes
  [["五阶" {:id :taylor :order 5 :x 2.4}]
   ["十一阶" {:id :taylor :order 11 :x 2.4}]])

^{::clerk/sync true ::clerk/visibility {:code :show :result :hide}}
(defonce !scene (atom (second (first scenes))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/with-viewer (lab/viewer #'!scene) scenes)

(clerk/md "## 未知函数也能展开\n\n取步长 1, 指数算子给出平移的形式级数. 只取前 5 项交给 Clerk, 避免展开无穷序列.")

^{::clerk/visibility {:code :show :result :hide}}
(def terms (take 5 (seq (((e/exp e/D) (e/literal-function 'f)) 'x))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex (e/->TeX (apply e/+ terms)))

(clerk/md "## 加入任意步长 h\n\n以 0 为中心取正弦的前 8 项, 用 h 的幂重新组装.")

^{::clerk/visibility {:code :show :result :hide}}
(def coefficients (take 8 (seq (((e/exp e/D) e/sin) 0))))

^{::clerk/visibility {:code :show :result :show}}
(clerk/tex
 (e/->TeX
  (apply e/+ (map-indexed (fn [k a] (e/* a (e/expt 'h k))) coefficients))))
