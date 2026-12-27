// 直接检验离线 HTML 中的实际编译产物. 只使用 Node.js 内置模块.
const assert = require('node:assert/strict')
const { readFileSync } = require('node:fs')
const vm = require('node:vm')
const { test } = require('node:test')

const file = process.argv[2] || 'emmy-lab.html'
const page = readFileSync(file, 'utf8')
const context = vm.createContext(vm.constants?.DONT_CONTEXTIFY || {})
context.window = context
context.console = console
for (const [, script] of page.matchAll(/<script>([\s\S]*?)<\/script>/g)) {
  vm.runInContext(script, context, { filename: file })
}
const { emmy, emmyKernels: kernels, emmySources: sources, cljs } = context
const c = cljs.core
const kw = name => c.keyword(name)
const get = (map, name) => c.get(map, kw(name))
const list = v => Array.from(c.to_array(v))
const init = name => emmy.studio.initial(kw(name))
const close = (a, b, tolerance = 1e-9) => assert.ok(Math.abs(a-b) < tolerance, a + ' ≠ ' + b)
const items = list(emmy.catalog.exhibits)

test('离线文件, 场景索引, 默认参数和源码', () => {
  assert.doesNotMatch(page, /<(?:script|link)[^>]+(?:src|href)=/i)
  assert.match(page, /<option selected="selected" value="1">/)
  assert.match(context.slopeSource, /^\(clojure\.core\/fn/)
  assert.doesNotMatch(page, /compiled function in |\/Users\/|\.local INFO /)
  assert.equal(context.emmyViews[1][1], '(+ (* 2 x) 3)')
  assert.match(context.emmyViews[0][5], /sin/)
  assert.equal(new Set(items.map(item => get(item,'id').name)).size, 20)
  for (const item of items) {
    const id = get(item, 'id')
    assert.ok(sources[c.get(emmy.showcase.source_file,id)].includes('(ns emmy.'))
    const state = emmy.studio.evolve(emmy.studio.initial(id), 1/30)
    assert.equal(list(emmy.readout.metrics(state)).length, 3)
    assert.ok(emmy.readout.formula(state))
    for (const control of list(get(item,'controls'))) {
      const [key,,lo,hi] = list(control)
      const value = c.get(get(state,'params'),key)
      if (typeof lo === 'number') assert.ok(lo <= value && value <= hi)
      else assert.ok(list(lo)[value])
    }
  }
})

test('Emmy 编译的导数, 对偶数与泰勒多项式', () => {
  for (let i=-50; i<=50; i++) {
    const t = i/10, y = Math.tanh(t)
    close(kernels.slope(t), 2*t*(Math.cos(t*t)-Math.sin(t*t)))
    close(kernels.third(t), -2*(1-y*y)*(1-3*y*y))
    const pair = list(emmy.formulas.derivative(0,t))
    close(pair[0], Math.sin(t*t))
    close(pair[1], 2*t*Math.cos(t*t))
  }
  for (let f=0;f<3;f++) {
    const coefficients=emmy.formulas.coefficients(f,12)
    close(emmy.formulas.poly(coefficients,0.15),emmy.formulas.true_value(f,0.15))
  }
})

test('活动标架正交且管面闭合, 全部网格索引有效', () => {
  const g = emmy.geometry
  for (const [p,q] of [[3,2],[5,2],[3,8],[1,1],[9,8]]) {
    const tube=g.path__GT_tube(p,q,0.18)
    for(let i=0;i<50;i++){
      const u=i/50
      const [point,T,N,B]=list(g.frame(p,q,u*2*Math.PI))
      for(const axis of [T,N,B])close(g.norm(axis),1)
      close(g.dot(T,N),0)
      close(g.dot(g.cross(T,N),B),1)
      close(g.norm(g.sub(tube(u,0.5),point)),0.18)
      close(g.norm(g.sub(tube(u,0),tube(u,1))),0)
    }
    close(g.norm(g.sub(tube(0,0.25),tube(1,0.25))),0)
  }
  for (const item of items){
    const mesh=get(emmy.studio.initial(get(item,'id')),'shape')
    if (!mesh || !get(mesh,'data'))continue
    const data=get(mesh,'data'), indices=get(mesh,'indices')
    assert.ok(data.every(Number.isFinite))
    assert.equal(indices.length,6*get(mesh,'nu')*get(mesh,'nv'))
    assert.ok(indices.every(x=>x<data.length/8))
  }
})

test('三维曲面与显示的公式相符, 接缝连续', () => {
  const g=emmy.geometry
  for(let k=0;k<=20;k++){
    const v=k/20, phase=k/5-2
    close(list(g.algebra(phase,0.5,0.5))[2],-2-Math.sin(phase))
    close(g.norm(g.sub(g.mobius(0.8,0,v),g.mobius(0.8,1,1-v))),0)
    close(g.norm(g.sub(g.bagel(0.8,0,v),g.bagel(0.8,1,1-v))),0)
    close(g.norm(g.sub(g.klein(0.8,0,v),g.klein(0.8,1,0.5-v))),0)
    close(g.norm(g.sub(g.conoid(0.8,0,v),g.conoid(0.8,1,1-v))),0)
  }
})

test('单摆能量零点和相图的分界线一致, 环面角动量守恒', () => {
  const pend=init('pendulum'), sim=get(pend,'sim'), p=get(pend,'params')
  const g=get(p,'gravity'), length=get(p,'length'), energy=get(sim,'energy')
  close(energy(c.vec([0,0])),0)
  close(energy(c.vec([Math.PI,0])),2*g*length)
  close(energy(c.vec([0,2*Math.sqrt(g/length)])),2*g*length)
  const torus=init('torus'), params=get(torus,'params')
  const R=get(params,'R'),r=get(params,'r')
  const angularMomentum = state => {
    const [,v,du]=list(state)
    return (R+r*Math.cos(v))**2*du
  }
  const system=get(torus,'sim'),step=get(system,'step')
  let state=get(system,'initial')
  const expected=angularMomentum(state)
  for(let j=0;j<240*60;j++){
    state=step(state,1/240)
    if(j%120===0)close(angularMomentum(state),expected,1e-6)
  }
})

test('8 种动力学模型的能量与位置约束, 默认 180 秒, 全低和全高各 25 秒', () => {
  const limits={coupled:0.003,ellipsoid:0.00002,torus:1e-6,double:0.002,
                pendulum:0.000005,well:0.000005,oscillator:1e-10,playground:0.000005}
  for (const [id,tolerance] of Object.entries(limits)){
    const scene=init(id)
    for (const column of [null,2,3]){
      let params=get(scene,'params')
      if(column!==null){
        for(const spec of list(get(get(scene,'item'),'controls'))){
          const row=list(spec)
          params=c.assoc(params,row[0],row[column])
        }
      }
      const sim=get(emmy.studio.setup(scene,params),'sim')
      const step=get(sim,'step'),energy=get(sim,'energy'),E=get(sim,'origin')
      let state=get(sim,'initial'), worst=0
      const axes=['a','b','c'].map(key=>get(params,key))
      for(let i=0;i<240*(column===null?180:25);i++){
        state=step(state,1/240)
        worst=Math.max(worst,Math.abs(energy(state)-E))
        if((id==='coupled'||id==='ellipsoid') && i%24===0){
          const [positions,velocities]=list(state)
          list(positions).forEach((p,j)=>{
            const v=list(list(velocities)[j])
            close(list(p).reduce((a,x,k)=>a+(x/axes[k])**2,0),1,1e-10)
            close(list(p).reduce((a,x,k)=>a+x*v[k]/(axes[k]**2),0),0,1e-9)
          })
        }
      }
      assert.ok(worst<tolerance,id+' ΔE='+worst)
    }
  }
})

test('Rule 30 与受限编辑器', () => {
  const f=emmy.formulas
  const row=c.vec([0,0,1,0,0])
  assert.deepEqual(list(f.next_row(30,row)),[0,1,1,1,0])
  const potential = f.potential('(+ (square x) (sin x))')
  const [u,du] = list(potential(0.5))
  assert.deepEqual(list(f.potential('(fn [x] (square x))')(2)),[4,4])
  assert.throws(()=>f.potential('(fn [x] x 0)'))
  close(u,0.25+Math.sin(0.5))
  close(du,1+Math.cos(0.5))
  for(const source of ['(', '(+ 1 2) 4','x] 0','(fn [x] x)] 1','(eval 1)','(js/fetch x)','(square)','(cos y)','(fourth (fourth (fourth x)))']){
    assert.throws(()=>f.potential(source))
  }
})
