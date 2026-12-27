(ns hamming.prob.m10
  (:require [hamming.prob.math :refer :all]))

(defn- lab [title hint params run]
  {:title title :hint hint :params params :run (fn [values] (run (mapv long values)))})
(defn- mean [xs] (/ (sum xs) (count xs)))
(defn- track [xs]
  (let [n (count xs) y (vec (rest (reductions + 0.0 xs))) step (max 1 (quot n 120))]
    (points (distinct (concat (range 1 n step) [n])) #(/ (y (dec %)) %))))
(defn- uniform-pt [u] [(- (* 2 (u)) 1.0) (- (* 2 (u)) 1.0)])
(defn- rejected [u]
  (loop [n 1]
    (let [[x y :as xy] (uniform-pt u)]
      (if (<= (+ (sq x) (sq y)) 1.0) [xy n] (recur (inc n))))))
(defn- tri [[[x y] [a b] [c d]]]
  (* 0.5 (abs (- (* (- a x) (- d y)) (* (- b y) (- c x))))))
(defn- arrivals [n seed gap]
  (let [u (rng seed)]
    (mapv (fn [_] [(* (- gap) (ln (- 1 (u)))) (* -3 (ln (- 1 (u))))]) (range n))))
(defn- switchboard [calls limit]
  (loop [time 0.0 ends [] blocked 0 [[gap duration] & remaining] calls]
    (if-not gap blocked
      (let [t (+ time gap) open (filterv #(> % t) ends) full? (>= (count open) limit)]
        (recur t (if full? open (conj open (+ t duration)))
               (if full? (inc blocked) blocked) remaining)))))
(def seed-slider ["随机种子" 1 99 1 17])
(def models
  {"10.1"
   (lab "用随机落点估计 π" "在边长 2 的方形中独立均匀取点. 改变样本数, 同一种子保留前缀. 这是检查已知量的一次模拟."
        [["点数" 100 4000 100 600] seed-slider]
        (fn [[n seed]]
          (let [u (rng seed) xs (vec (repeatedly n #(let [[x y] (uniform-pt u)] (if (<= (+ (sq x) (sq y)) 1) 4 0))))
                m (mean xs)]
            {:lines [["累计估计" (track xs)] ["π" [[1 Math/PI] [n Math/PI]]]] :axes ["已抽点数" "π 的估计值"]
             :metrics [["落在圆内" (quot (long (sum xs)) 4)] ["估计" m] ["差" (- m Math/PI)]]
             :steps [["取面积比" "单位圆与外接正方形面积之比为 π/4."] ["乘回尺度" (str "4 × 命中率 = " (fmt m))]]})))
   "10.2"
   (lab "让一次异常可以重演" "以固定随机数序列产生公平硬币的基线, 再对同一组数移动门槛. 区分抽样波动与固定偏差."
        [["样本量" 50 3000 50 500] ["偏差" -20 20 1 3 "百分点"] seed-slider]
        (fn [[n delta seed]]
          (let [xs (vec (repeatedly n (rng seed))) toss (fn [p] (mapv #(if (< % p) 1 0) xs))
                a (toss 0.5) b (toss (+ 0.5 (/ delta 100.0)))]
            {:lines [["基线" (track a)] ["移动门槛" (track b)]] :metrics [["基线" (mean a)] ["变体" (mean b)] ["改变的次数" (abs (- (sum a) (sum b)))]]
             :steps [["固定种子" (str "种子 " seed " 的首个随机数是 " (fmt (first xs)) ".")]
                     ["配对" (str "两组只在跨过门槛时出现差异, 频率差为 " (fmt (- (mean b) (mean a))))]]})))
   "10.3"
   (lab "拒绝采样要尝试多少次" "以方形为候选区域抽取圆盘内的点. 观察接受率和构成三角形的平均代价."
        [["需要的三角形" 10 500 10 100] seed-slider]
        (fn [[n seed]]
          (let [u (rng seed) draws (mapv (fn [_] (second (rejected u))) (range (* 3 n))) total (sum draws)]
            {:bars (mapv (fn [[k v]] [(str k) v]) (sort-by key (frequencies draws)))
             :axes ["得到一点的尝试次数" "样本频数"] :metrics [["接受率" (pct (/ (* 3 n) total))] ["每个三角形耗点" (/ total n)] ["理论耗点" (/ 12 Math/PI)]]
             :steps [["单点" "候选点入圆的概率 π/4, 平均需 4/π 次尝试."]
                     ["三点" (str "三次成功期望为 12/π, 实际总尝试数 " (fmt total) ".")]]})))
   "10.3-1"
   (lab "用行列式复算圆内随机三角形" "按原书使用拒绝采样. 左侧是本次序列最后一组三点, 右侧是累计平均面积. 换种子再比较."
        [["三角形个数" 10 3000 10 200] seed-slider]
        (fn [[n seed]]
          (let [u (rng seed) ts (vec (repeatedly n #(vec (repeatedly 3 (fn [] (first (rejected u)))))))
                areas (mapv tri ts) target (/ 35 (* 48 Math/PI)) m (mean areas)
                coords (fn [ps] (apply str (map (fn [[x y]] (str x "," y " ")) ps)))
                path (map (fn [[x y]] [(+ 301 (* 372 (/ x n))) (- 255 (* 185 y))]) (track areas))]
            {:svg (str "<circle cx='132' cy='135' r='112' stroke='#7593ab' fill='#193047'/>"
                       "<polygon fill='#69e3ca33' stroke='#69e3ca' stroke-width='2.5' points='"
                       (coords (map (fn [[x y]] [(+ 132 (* 112 x)) (- 135 (* 112 y))]) (peek ts))) "'/>"
                       "<path d='M301 14V255H676' stroke='#7993ab' fill='none'/><path stroke='#ffb878' stroke-dasharray='6 6' d='M301 " (- 255 (* 185 target)) "h375'/>"
                       "<polyline points='" (coords path) "' fill='none' stroke='#69e3ca' stroke-width='2'/><g fill='#d9ebf7' font-size='15'><text x='318' y='32'>平均面积</text><text x='598' y='275'>n = " n "</text><text x='61' y='272'>第 " n " 个样本</text></g>")
             :legend ["抽样三角形与累计均值" "35/(48π)"]
             :metrics [["末次面积" (peek areas)] ["样本均值" m] ["绝对误差" (abs (- m target))]]
             :steps [["移去第一行" "从另两个顶点减去第一个顶点, 将三阶行列式化为两个边向量的叉积."]
                     ["取绝对值" (str "最后一对边的叉积绝对值为 " (fmt (* 2 (peek areas))) ", 再除以 2.")]
                     ["求平均" (str "面积合计 " (fmt (sum areas)) " ÷ " n " = " (fmt m))]]})))
   "10.4"
   (lab "交换局重放同一批电话" "使用可复现的合成通话记录. 甲有 m 条线路, 乙多一条, 满线时拒绝新呼叫. 平均通话时长取 3 分钟."
        [["甲的线路数" 1 9 1 3] ["呼叫数" 100 1000 100 100] seed-slider]
        (fn [[m n seed]]
          (let [calls (arrivals n seed 1) f #(switchboard calls %) a (f m) b (f (inc m))]
            {:bars (mapv #(vector (str %) (f %)) (range 1 11)) :axes ["线路数" "阻塞次数"]
             :metrics [["甲阻塞" a] ["乙阻塞" b] ["额外接通" (- a b)]]
             :steps [["释放" "移除在下一次到达时已结束的通话, 再检查是否达到容量."]
                     ["配对重放" (str "相同的 " n " 条记录中, 阻塞率从 " (pct (/ (double a) n)) " 变成 " (pct (/ (double b) n)) ".")]]})))
   "10.5"
   (lab "平均间隔相同, 到达模式不同" "将指数间隔序列与等间隔序列逐一比较. 两者使用同一组通话时长, 间隔取同一样本均值."
        [["线路数" 1 8 1 4] ["平均到达间隔" 20 180 10 80 "秒"] seed-slider]
        (fn [[m seconds seed]]
          (let [a (arrivals 400 seed (/ seconds 60.0)) gap (mean (map first a)) b (mapv #(vector gap (second %)) a)
                sim (fn [k] [(str k) (switchboard a k) (switchboard b k)])]
            {:bars (mapv sim (range 1 10)) :legend ["指数间隔" "匀速"] :axes ["线路数" "阻塞次数"]
             :metrics [["样本平均间隔" (* 60 gap) "s"] ["指数阻塞" (switchboard a m)] ["匀速阻塞" (switchboard b m)]]
             :steps [["固定均值" (str "将 400 个间隔全部替换成 " (fmt gap) " 分钟.")]
                     ["改变到达过程" (str m " 条线路能否吸收短时间的突发到达? 柱高差体现了模型选择的影响.")]]})))
   "10.6"
   (lab "在脑中执行金币抽屉程序" "GG, GS, SS 三只抽屉等可能. 已知取出金币时, 混合抽屉中抽到金的概率 q 决定剩余一枚为金的概率."
        [["混合抽屉抽金率" 0 100 5 50 "%"]]
        (fn [[r]]
          (let [q (/ r 100.0)]
            {:bars [["GG" (/ 1.0 3)] ["GS" (/ q 3)] ["SS" 0]]
             :metrics [["取金概率" (/ (inc q) 3)] ["余下为金" (/ 1.0 (inc q))]]
             :steps [["筛选路径" (str "观察到金后, 三种来源权重为 1, " (fmt q) ", 0.")]
                     ["再归一化" (str "GG 占 1/(1+q) = " (fmt (/ 1.0 (inc q))))]]})))
   "10.7"
   (lab "Buffon 十字投针与负相关" "两针共用中心, 方向垂直. 从短针到等距针, 直接检查两次命中的相关性. 共用中心会抵消部分方向负相关."
        [["针长与线距之比" 10 100 5 100 "%"] ["投掷次数" 200 4000 200 1000] seed-slider]
        (fn [[r n seed]]
          (let [l (/ r 100.0) u (rng seed)
                pairs (vec (repeatedly n #(let [d (u) t (* 0.5 Math/PI (u))]
                                             [(if (< d (* l (Math/sin t))) 1 0) (if (< d (* l (Math/cos t))) 1 0)])))
                a (mean (map first pairs)) b (mean (map second pairs)) both (mean (map (partial apply *) pairs))
                p (/ (* 2 l) Math/PI) joint (* (- 2 (sqrt 2)) p)]
            {:bars [["横针" a p] ["纵针" b p] ["同时" both joint]]
             :legend ["频率" "几何概率"]
             :metrics [["样本协方差" (- both (* a b))] ["理论协方差" (- joint (* p p))] ["双针平均命中率" (* 0.5 (+ a b))]]
             :steps [["单针" (str "距最近平行线的相对距离均匀. 单针命中率为 2L/π = " (fmt p))]
                     ["联合" (str "对 L·min(sin θ,cos θ) 取平均, 得 (2−√2)p = " (fmt joint))]
                     ["判别" "当且仅当 p>2−√2, 联合概率低于 p². 针太短时, 共用中心反而会产生正相关."]]})))
   "10.8"
   (lab "在累积分布曲线上反查分位数" "示例用 F(y)=yᵃ, y 在 [0,1]. 移动均匀分位 u, 先水平走到曲线再向下读出样本."
        [["分位数" 1 99 1 40 "%"] ["幂次 a" 1 8 1 2]]
        (fn [[r a]]
          (let [u (/ r 100.0) y (pow u (/ 1.0 a))]
            {:lines [["累积概率" (points (linspace 0 1 80) #(pow % a))] ["反查" [[0 u] [y u] [y 0]]]]
             :axes ["y" "F(y)"] :metrics [["u" u] ["y" y] ["代回 F(y)" (pow y a)]]
             :steps [["等面积" (str "目标是 F(y)=" (fmt u) ".")] ["取反函数" (str "求 " a " 次方根得到 " (fmt y) ".")]]})))
   "10.8-1"
   (lab "同一指数分布的两种取样" "取 λ=1 回到书中公式. 两条曲线的分布相同, 但同一个输入 u 通常产生不同的样本."
        [["均匀分位" 1 99 1 25 "%"] ["速率 λ" 1 6 1 1]]
        (fn [[r l]]
          (let [u (/ r 100.0) f #(/ (- (ln (- 1.0 %))) l) g #(/ (- (ln %)) l) xs (linspace 0.01 0.99 98)]
            {:lines [["−ln(1−u)/λ" (points xs f)] ["−ln u/λ" (points xs g)] ["输入" [[u (f u)] [u (g u)]]]]
             :metrics [["正向" (f u)] ["反向" (g u)] ["理论均值" (/ 1.0 l)]]
             :steps [["积分" (str "F(y)=1−exp(−" l "y).")]
                     ["反解" (str "1−u=" (fmt (- 1 u)) ", y=" (fmt (f u)) ".")]
                     ["反射" (str "改用 1−u 作为分位, 样本变为 " (fmt (g u)) ".")]]})))
   "10.8-2"
   (lab "十二个均匀量之和减六" "改变每组抽取的个数. 对所有 n 都先居中再除以标准差, n=12 时正好只需减去 6."
        [["每组 n" 1 18 1 12] ["组数" 200 3000 200 1000] seed-slider]
        (fn [[n size seed]]
          (let [u (rng seed) s (sqrt (/ n 12.0)) z (vec (repeatedly size #(/ (- (sum (repeatedly n u)) (* n 0.5)) s)))
                bins (frequencies (map #(long (Math/floor (* 2 %))) z))
                m (mean z)]
            {:bars (mapv (fn [k] [(fmt (* 0.5 k)) (/ (double (bins k 0)) size) (- (cdf (* 0.5 (inc k))) (cdf (* 0.5 k)))]) (range -7 7))
             :axes ["箱左端点, 宽 0.5" "概率"] :legend ["模拟" "标准正态"]
             :metrics [["样本均值" m] ["经验方差" (- (mean (map sq z)) (sq m))] ["支撑上限" (/ (* 0.5 n) s)]]
             :steps [["中心化" (str "均匀量之和的均值是 " (* 0.5 n) ".")]
                     ["尺度" (str "标准差 √(n/12) = " (fmt s) ". 标准化后的尾部仍有界, 图仅展示 [−3.5,3.5).")]]})))
   "10.8-3"
   (lab "连乘与移位生成倒数分布" "把乘积不断移回 [1,10), 记录首位数. 保留前缀增加迭代步数, 对照 log₁₀(1+1/d)."
        [["迭代次数" 50 4000 50 500] seed-slider]
        (fn [[n seed]]
          (let [u (rng seed) xs (vec (rest (reductions (fn [x y] (loop [a (* x (max y 1.0e-14))]
                                                                     (if (< a 1) (recur (* a 10)) a)))
                                                         1.0 (repeatedly n u))))
                cnt (frequencies (map long xs)) p #(/ (double (cnt % 0)) n) q #(Math/log10 (+ 1 (/ 1.0 %)))]
            {:bars (mapv #(vector (str %) (p %) (q %)) (range 1 10))
             :legend ["连乘频率" "倒数分布"] :metrics [["末次尾数" (peek xs)] ["首位为 1" (p 1)] ["理论" (q 1)]]
             :steps [["移位" (str "首次尾数为 " (fmt (first xs)) ". 乘以 10 只平移对数的整数部分.")]
                     ["求首位概率" (str "在 [1,2) 上积分 1/(x ln10), 得 " (pct (q 1)) ".")]]})))
   "10.9"
   (lab "把种子和样本规模写进实验记录" "用同一估计器重复跑三次. 第一次与重放使用同一种子, 第三次只换种子. 比较均匀变量平方的平均值."
        [seed-slider ["每批样本" 50 2000 50 300]]
        (fn [[seed n]]
          (let [sample (fn [k] (mean (map sq (repeatedly n (rng k))))) a (sample seed) b (sample seed) c (sample (inc seed))]
            {:bars [["原始" a] ["重放" b] ["下一种子" c]]
             :metrics [["重放差" (- b a)] ["新流差值" (- c a)] ["理论" (/ 1.0 3)]]
             :steps [["保留配置" (str "种子 " seed ", 每批 " n " 个数.")] ["可复查" "重放应完全相同. 更换种子后, 估计量应围绕积分 1/3 波动."]]})))
   "10.10"
   (lab "再多一位精度的代价" "均匀独立投点估计 π, 目标是降低标准误. 纵轴使用常用对数, 注意横轴每多一位精度的代价."
        [["目标小数位 d" 1 6 1 3]]
        (fn [[d]]
          (let [p (/ Math/PI 4) v (* 16 p (- 1 p)) cost #(Math/ceil (* v (pow 10 (* 2 %))))]
            {:lines [["所需样本数" (points (range 1 7) #(Math/log10 (cost %)))] ["目标" [[d (Math/log10 (cost d))]]]]
             :axes ["小数位" "log₁₀ n"] :metrics [["目标标准误" (fmt (pow 10 (- d)))] ["最少样本" (long (cost d))] ["再多一位的倍数" (/ (cost (inc d)) (cost d))]]
             :steps [["方差" (str "π 估计量的方差是 16p(1−p)/n, 分子约 " (fmt v) ".")]
                     ["反算预算" (str "令标准误不超过 10⁻ᵈ, 需要 n ≥ " (long (cost d)) ". 这是标准误要求, 不保证每次都达到该误差.")]]})))})
