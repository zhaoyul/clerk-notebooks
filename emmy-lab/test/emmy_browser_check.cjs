// 使用本地浏览器检查导出的实验室. 仅依赖 Node.js 内置模块构建自检页.
const fs = require('node:fs')
const path = require('node:path')

async function probe() {
  const send = data => parent.postMessage({type:'emmy-check', ...data}, '*')
  const id = name => document.getElementById(name)
  const next = () => new Promise(resolve => requestAnimationFrame(resolve))
  const check = (value, message) => { if (!value) throw new Error(message) }
  const errors = []
  addEventListener('error', event => errors.push(event.message))
  addEventListener('unhandledrejection', () => errors.push('异步操作未完成'))
  const status = () => {
    check(!errors.length, errors.join(' / '))
    check(id('warning').hidden, id('warning').textContent || '画布警告')
  }
  try {
    await next()
    await next()
    const entries = Array.from(document.querySelectorAll('#directory button'))
    check(entries.length === 20, '目录未载入完整的 20 个实验')
    const screen = id('screen')
    const sample = document.createElement('canvas')
    sample.width = 200
    sample.height = 144
    const ctx = sample.getContext('2d', {willReadFrequently:true})
    const read = () => {
      ctx.drawImage(screen,0,0,sample.width,sample.height)
      return ctx.getImageData(0,0,sample.width,sample.height).data
    }
    const engine = window.cljs.core.deref(window.emmy.studio.gpu)
    send({engine:engine ? 'WebGL2 + Canvas' : 'Canvas 2D', width:innerWidth, height:innerHeight})
    for (const button of entries) {
      const key = button.id.slice(5)
      const title = button.querySelector('span').textContent
      const result = {key,title,ok:false}
      errors.length = 0
      send({active:title})
      try {
        id('menu').click()
        check(id('catalog').open, '实验目录未打开')
        button.click()
        if (id('play').dataset.playing === 'true') id('play').click()
        await next()
        status()
        check(id('title').textContent === title && !id('catalog').open, '未切换到目标实验')
        check(screen.width > 0 && screen.height > 0, '画布没有尺寸')
        check(document.documentElement.scrollWidth <= innerWidth + 2, '文档超出视口宽度')
        check(Array.from(document.querySelectorAll('#metrics output')).every(el =>
          el.textContent.trim() && !/NaN|Infinity|—/.test(el.textContent)), '读数缺失或非有限值')
        const before = read()
        let visible = 0
        for (let i=0; i<before.length; i+=4) {
          if (before[i]+before[i+1]+before[i+2] > 340) visible++
        }
        check(visible > 10, '没有检测到可见图形')
        id('step').click()
        await next()
        check(parseFloat(id('time').textContent)>0, '单步前进无响应')
        id('reset').click()
        await next()
        check(parseFloat(id('time').textContent)===0, '重置无响应')
        // 三阶导数曲面在相位不变时保持静止. 开启自转来检验相机和绘图循环.
        if (key==='algebra' && id('rotate').getAttribute('aria-pressed')!=='true') id('rotate').click()
        if (id('play').dataset.playing!=='true') id('play').click()
        for (let frames=0; frames<90 && parseFloat(id('time').textContent)<0.17; frames++) await next()
        id('play').click()
        await next()
        status()
        check(parseFloat(id('time').textContent)>0, '播放无响应')
        const after = read()
        check(after.some((v,i)=>Math.abs(v-before[i])>3), '动画帧未发生变化')
        const paused = id('time').textContent
        await next()
        check(id('time').textContent===paused, '暂停后时间仍在变化')
        const input = document.querySelector('#controls input[type=range]')
        if (input) {
          const output = id(input.id.replace('param-','output-'))
          const original = output.textContent
          input.value = input.value===input.min ? input.max : input.min
          for (const ev of ['input','change']) input.dispatchEvent(new Event(ev,{bubbles:true}))
          await next()
          check(output.textContent!==original, '参数读数未更新')
        }
        if (key==='playground') {
          id('expression').value = '(fn [x] (square x))'
          id('run').click()
          check(id('feedback').dataset.error==='false', '有效表达式被拒绝')
          const source = id('source').textContent
          id('expression').value = '(square'
          id('run').click()
          check(id('feedback').dataset.error==='true' && source===id('source').textContent, '非法表达式未回退')
          if (id('play').dataset.playing==='true') id('play').click()
        }
        id('inspect').click()
        check(id('code-panel').open && id('listing').textContent.includes('(ns emmy.'), '配套源码未加载')
        id('code-close').click()
        await next()
        status()
        result.ok = true
      } catch (e) {
        result.issue = String(e.message).slice(0,200)
        for (const modal of document.querySelectorAll('dialog[open]')) modal.close()
      }
      send({result})
    }
    send({done:true})
  } catch(e) {send({fatal:String(e.message).slice(0,200)})}
}

function dashboard() {
  const get = id => document.getElementById(id)
  const viewports = [[1366,820],[390,844]]
  const payload = new TextDecoder().decode(Uint8Array.from(atob(get('payload').textContent), c=>c.charCodeAt(0)))
  let frame, results, screens, index, timer
  function fit() {
    if (!frame) return
    const [w,h] = viewports[index]
    const scale = Math.min(get('display').clientWidth/w, get('display').clientHeight/h,1)
    frame.style.transform = 'translate(-50%, -50%) scale('+scale+')'
  }
  function stop(message) {
    clearTimeout(timer)
    if (frame) frame.remove()
    frame = null
    const failed = results.filter(x=>!x.ok).length
    get('summary').hidden = false
    get('summary').textContent = message || (failed ? failed+' 项需要检查' : '全部 40 项通过')
    get('heading').textContent = message ? '检查未完成' : '检查完成'
    get('status').textContent = message || (failed ? '请查看下方标记的实验' : '20 个实验均通过两种视口检查')
    get('download').disabled = false
    get('run').textContent = '重新检查'
  }
  function watchdog() {
    clearTimeout(timer)
    timer = setTimeout(()=>{if (document.hidden) watchdog(); else stop('等待渲染超时，请刷新后重试')},60000)
  }
  function startScreen() {
    if (frame) frame.remove()
    const [w,h] = viewports[index]
    get('heading').textContent = (index===0?'桌面':'窄屏')+' · '+w+' × '+h
    get('status').textContent = '载入实验室…'
    frame = document.createElement('iframe')
    frame.setAttribute('sandbox','allow-scripts')
    frame.allowFullscreen = true
    frame.title = '实验室实时检查'
    frame.width = w
    frame.height = h
    frame.srcdoc = payload
    get('display').appendChild(frame)
    fit()
    watchdog()
  }
  function start() {
    index = 0
    results = []
    screens = []
    get('summary').hidden = true
    get('download').disabled = true
    get('run').textContent = '停止检查'
    get('engine').textContent = '正在初始化'
    get('score').textContent = '0 / 40'
    get('progress').value = 0
    get('rows').replaceChildren()
    startScreen()
  }
  addEventListener('resize',fit)
  addEventListener('message',e=>{
    if (!frame || e.source!==frame.contentWindow || e.data?.type!=='emmy-check') return
    watchdog()
    const {fatal,active,engine,width,height,result,done}=e.data
    if (fatal) return stop(fatal)
    if (engine) {
      screens.push({width,height,engine})
      get('engine').textContent = engine
      if (Math.abs(width-viewports[index][0])>2) return stop('无法建立指定宽度的视口')
    }
    if (active) get('status').textContent = '检查中 · '+active
    if (result) {
      results.push({...result,width:viewports[index][0]})
      const row=document.createElement('li')
      row.textContent=(result.ok?'通过':'异常')+'　'+viewports[index][0]+' px　'+result.title+(result.issue?' · '+result.issue:'')
      if (!result.ok) row.className='bad'
      get('rows').prepend(row)
      get('score').textContent=results.filter(x=>x.ok).length+' / 40'
      get('progress').value=results.length
    }
    if (done) {
      if (results.length!==(index+1)*20) return stop('检查项数不完整')
      if (index===0) {index=1;startScreen()} else stop()
    }
  })
  get('download').onclick=()=>{
    const blob=new Blob([JSON.stringify({summary:get('summary').textContent,screens,results},null,2)],{type:'application/json'})
    const link=document.createElement('a')
    link.href=URL.createObjectURL(blob)
    link.download='Emmy-Check.json'
    link.click()
    setTimeout(()=>URL.revokeObjectURL(link.href),1000)
  }
  get('run').onclick=()=>frame ? stop('已停止') : start()
  start()
}

const input = process.argv[2] || 'emmy-lab.html'
const output = process.argv[3] || 'Emmy-Browser-Check.html'
if (path.resolve(input)===path.resolve(output)) throw new Error('输出文件不能覆盖实验室')
const html=fs.readFileSync(input,'utf8')
if (!html.includes('globalThis.emmyKernels') || !html.endsWith('</body></html>')) throw new Error('请先生成完整的实验室 HTML')
const payload=Buffer.from(html.slice(0,-14)+'<script>('+probe.toString()+')()</script></body></html>').toString('base64')
const page = fs.readFileSync(path.join(__dirname,'emmy_browser_check.html'),'utf8')
fs.writeFileSync(output,page.replace('@@PAYLOAD@@',()=>payload).replace('@@DASHBOARD@@',()=> '('+dashboard.toString()+')()'))
