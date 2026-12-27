// Learning to Learn. These are per-cell viewers, sharing only the drawing and MathML tools.
function learnControls(host,d,values,commit){
  if(d.kind!=="scenario"){
    probabilityControls(host,d,values,commit);
    if(d.kind==="lab")host.querySelector(".pr-kicker span").textContent="实验 · "+d.id;
    return;
  }
  if(host.model!==d.id){
    host.model=d.id;host.id="lab-"+d.id;
    host.innerHTML='<div class="pr-kicker"><span>推演 · '+esc(d.id)+'</span><b>'+esc(d.title)+'</b>'+prButton("恢复初值","reset")+'</div>'+
      '<p class="pr-hint">'+esc(d.hint)+'</p><div class="pr-row le-tabs" role="group" aria-label="'+esc(d.prompt)+'"><b>'+esc(d.prompt)+'</b>'+
      d.choices.map((c,i)=>prButton(c,"select",'data-index="'+i+'"')).join("")+'</div>';
  }
  const buttons=[...host.querySelectorAll("[data-index]")];
  function choose(i){buttons.forEach((b,n)=>b.setAttribute("aria-pressed",String(i===n)))}
  buttons.forEach((el,i)=>el.onclick=()=>{choose(i);commit([i])});
  host.querySelector("[data-act=reset]").onclick=()=>{choose(0);commit([0])};
  choose(values[0]);
}
function learnDecision(host,d){
  const open=host.querySelector("details")?.open;
  host.id="chart-"+d.id;
  host.innerHTML='<div class="le-path" aria-live="polite"><b>'+esc(d.choice)+'</b> '+esc(d.action)+'</div>'+
    '<details class="le-other"><summary>对照全部选择和后果</summary>'+
    d.alternatives.map(([label,action,effect],i)=>'<div class="'+(i===d.selected?'le-picked':'')+'"><strong>'+esc(label)+'</strong><div>'+esc(action)+'<br>'+esc(effect)+'</div></div>').join("")+'</details>';
  if(open)host.querySelector("details").open=true;
}
function learnCorrection(host,d){
  if(!d.correction)return;
  const aside=document.createElement("aside");
  aside.className="le-check";aside.innerHTML="<b>校读</b> "+esc(d.correction);
  host.appendChild(aside);
}
function learnEquation(host,d){
  // The inspector relies on its last element being the expandable panel.
  const tools=host.querySelector(".pr-tools")||document.createElement("div");
  if(!tools.parentNode){tools.className="pr-tools";host.appendChild(tools)}
  const caption=document.createElement("span");caption.textContent=d.caption;tools.prepend(caption);
  const scan=document.createElement("button");
  scan.type="button";scan.textContent="原图对照";
  scan.onclick=()=>{
    const wrap=prDialog(d.caption+" · 原图对照");
    wrap.innerHTML='<div class="pr-math">'+d.html+'</div><div class="le-scan">'+d.scan+'</div><details class="pr-code"><summary>查看 LaTeX</summary><pre>'+esc(d.tex)+'</pre></details>';
    learnCorrection(wrap,d);
  };
  tools.appendChild(scan);learnCorrection(tools,d);
}
function learnFigure(host,d){
  host.innerHTML='<div class="le-frame">'+d.html+'</div><div class="pr-row le-actions">'+prButton("放大查看","zoom")+prButton("隐藏图注","caption")+'</div>';
  const frame=host.firstElementChild,images=frame.querySelectorAll("img"),caption=frame.querySelector("figcaption");
  function zoom(start){
    const wrap=prDialog(caption?.textContent.trim()||"查看原图");
    wrap.innerHTML='<div class="pr-row le-scale"><label>倍率 <input type="range" min="100" max="400" step="10" value="160"></label><output></output>'+prButton("适应宽度","fit")+'</div><div class="le-zoom"><div></div></div>';
    const inner=wrap.querySelector(".le-zoom>div"),input=wrap.querySelector("input");
    images.forEach(img=>inner.appendChild(img.cloneNode()));
    const resize=()=>{
      inner.style.width=input.value+"%";
      wrap.querySelector("output").textContent=(+input.value/100).toFixed(1)+" ×";
    };
    input.oninput=resize;wrap.querySelector("button").onclick=()=>{input.value=100;resize()};
    resize();
    if(start)inner.children[start].scrollIntoView({block:"nearest"});
    inner.onpointermove=e=>{
      const r=inner.getBoundingClientRect();
      inner.style.setProperty("--left",(e.clientX-r.left)+"px");
      inner.style.setProperty("--top",(e.clientY-r.top)+"px");
    };
  }
  images.forEach((img,i)=>{
    img.alt=img.alt||caption?.textContent.trim()||"原书插图";
    img.tabIndex=0;img.setAttribute("role","button");img.title="放大查看";
    img.onclick=()=>zoom(i);img.onkeydown=e=>{if(e.key==="Enter"||e.key===" "){e.preventDefault();zoom(i)}};
  });
  const [big,toggle]=host.querySelectorAll(".le-actions button");
  big.onclick=()=>zoom(0);
  if(caption)toggle.onclick=()=>{
    caption.hidden=!caption.hidden;toggle.textContent=caption.hidden?"显示图注":"隐藏图注";
  };else toggle.remove();
}
function learnTable(host,d){
  host.innerHTML='<div class="le-sheet">'+d.html+'</div><div class="pr-row le-actions">'+prButton("只看选中行","only")+prButton("清除选择","clear")+'<small role="status"></small></div>';
  const rows=[...host.querySelectorAll("tbody tr")], selected=new Set();
  const [only,clear]=host.querySelectorAll("button");
  let filter=false;
  function refresh(){
    if(!selected.size)filter=false;
    rows.forEach((r,i)=>{
      r.hidden=filter&&!selected.has(i);
      r.classList.toggle("le-picked",selected.has(i));
      r.querySelector("button").setAttribute("aria-pressed",String(selected.has(i)));
    });
    only.textContent=filter?"显示全部行":"只看选中行";
    clear.disabled=only.disabled=!selected.size;
    host.querySelector(".le-actions small").textContent=selected.size?"已选 "+selected.size+" 行":"点击行进行对照";
  }
  rows.forEach((r,i)=>{
    const b=document.createElement("button");b.type="button";b.className="le-pin";
    b.setAttribute("aria-label","对照第 "+(i+1)+" 行");b.textContent="+";
    r.cells[0].prepend(b);
    r.onclick=()=>{if(selected.has(i))selected.delete(i);else selected.add(i);refresh()};
  });
  only.onclick=()=>{filter=!filter;refresh()};clear.onclick=()=>{selected.clear();refresh()};refresh();
}
function learnSource(host,d){
  if(d.type==="figure")learnFigure(host,d);else learnTable(host,d);
  const jump=document.createElement("button");
  jump.type="button";jump.textContent=d.target+" ↗";jump.onclick=()=>prGo("lab-"+d.near);
  host.querySelector(".le-actions").appendChild(jump);
  learnCorrection(host,d);
}
function learnBody(host,kind,d){
  if(kind==="learning-search"){
    if(host.querySelector("input"))return;
    prFind(host,d);
    const field=host.querySelector("input");
    field.parentNode.firstChild.textContent="查找小节和实验";
    field.placeholder="输入 9.5, Huffman 或 研究";return;
  }
  if(kind==="learning-overview"){
    if(host.section===d.key)return;
    host.section=d.key;prOverview(host,d);
    host.querySelectorAll(".pr-jumps button").forEach((btn,i)=>{
      if(d.models[i])btn.textContent=(i+1)+" · "+d.models[i].title;
    });
    return;
  }
  if(kind==="decision"||kind==="figure"||kind==="table"){
    const stamp=JSON.stringify(d);
    if(host.stamp===stamp)return;
    if(kind==="decision")learnDecision(host,d);else learnSource(host,d);
    host.stamp=stamp;return;
  }
  const before=host.stamp;
  probability(host,kind,d);
  if(before===host.stamp)return;
  if(d.scan)learnEquation(host,d);
  if(kind==="steps"&&Number.isInteger(d.index)){
    const ns="hamming.learn."+d.id.slice(0,3).toLowerCase();
    host.querySelector("pre").textContent="(require '"+ns+")\n((:run (nth "+ns+"/models "+d.index+")) ["+d.arguments.join(" ")+"])";
    if(d.scenario){
      host.querySelector(".pr-stepbar b").textContent="回看判断";
      host.querySelector(".pr-code summary").textContent="在 Clojure REPL 中查看当前选择";
    }
  }
}
// Chinese text is primary. Pair the source with its own translated block on demand.
function leParallel(host,d){
  if(!d.enHtml&&!d.enCaption)return;
  const panel=document.createElement("div");
  panel.className="le-en";panel.lang="en";panel.hidden=true;
  if(d.enCaption)panel.textContent=d.enCaption;
  else prText(panel,{html:d.enHtml});
  host.appendChild(panel);
  panel.hidden=!document.querySelector('.le-language[aria-pressed="true"]');
}
function leMode(host){
  const head=host.querySelector(".pr-count");
  const btn=document.createElement("button");
  btn.type="button";btn.className="le-language";btn.setAttribute("aria-pressed","false");
  btn.textContent="中英对照";
  btn.onclick=()=>{
    const on=btn.getAttribute("aria-pressed")!=="true";
    btn.setAttribute("aria-pressed",String(on));
    btn.textContent=on?"只看中文":"中英对照";
    document.querySelectorAll(".le-en").forEach(e=>e.hidden=!on);
  };
  head.prepend("中文译本 · ");head.appendChild(btn);
}
function leLocate(host,d){
  if(!d.slug)return;
  host.dataset.position=d.slug+"-"+d.block;
  try{
    const key=sessionStorage.getItem("learn-index-target");
    if(!key)return;
    const [position,stamp]=JSON.parse(key);
    if(position!==host.dataset.position||Date.now()-stamp>30000)return;
    sessionStorage.removeItem("learn-index-target");
    const locate=()=>{
      if(!host.isConnected||host.dataset.position!==position)return;
      host.classList.add("le-found");
      host.scrollIntoView({block:"start",behavior:"instant"});
    };
    requestAnimationFrame(()=>requestAnimationFrame(locate));
    // Clerk can finish resetting its document scroll after mounting a new notebook.
    setTimeout(()=>{if(Math.abs(host.getBoundingClientRect().top-78)>80)locate()},420);
  }catch(_){}
}
function leTerms(host,d){
  if(host.querySelector("input"))return;
  host.innerHTML='<div class="le-terms"><label>查找索引<input type="search" placeholder="词条、姓名、章节或页码"></label><small role="status"></small><div class="pr-row"></div><div class="le-groups"></div></div>';
  const field=host.querySelector("input"),status=host.querySelector("small");
  const bar=host.querySelector(".pr-row"),list=host.querySelector(".le-groups");
  let active="";
  const letters=[...new Set(d.terms.map(e=>e.letter))];
  const entries=d.terms.map(entry=>{
    const row=document.createElement("div"),ttl=document.createElement("b"),refs=document.createElement("div");
    ttl.textContent=entry.term;row.append(ttl,refs);
    for(const r of entry.refs){
      const a=document.createElement("a");
      a.href=d.paths[r.slug];a.title=r.title+" · 原书 "+r.page;
      a.textContent=r.title.split(" ")[0]+" ("+r.page+")";
      a.onclick=()=>{try{sessionStorage.setItem("learn-index-target",JSON.stringify([r.slug+"-"+r.block,Date.now()]))}catch(_){}};
      refs.appendChild(a);
    }
    list.appendChild(row);
    return {row,entry,query:[entry.term,...entry.refs.map(r=>r.title+" "+r.page)].join(" ").toLowerCase()};
  });
  function filter(){
    const q=field.value.trim().toLowerCase();
    let count=0,refs=0;
    for(const {row,entry,query} of entries){
      row.hidden=!!((active&&entry.letter!==active)||(q&&!query.includes(q)));
      if(!row.hidden){count++;refs+=entry.refs.length}
    }
    status.textContent=count+" 个词条 · "+refs+" 处引用";
    bar.querySelectorAll("button").forEach(b=>b.setAttribute("aria-pressed",String(b.dataset.letter===active)));
  }
  for(const c of ["",...letters]){
    const b=document.createElement("button");b.type="button";b.textContent=c||"全部";b.dataset.letter=c;
    b.onclick=()=>{field.value="";active=c;filter()};bar.appendChild(b);
  }
  field.oninput=()=>{active="";filter()};filter();
}
function learnCell(host,kind,d){
  if(kind==="terms"){leTerms(host,d);return}
  const stamp=host.stamp;
  learnBody(host,kind,d);
  if(kind==="learning-overview"&&!host.querySelector(".le-language"))leMode(host);
  if(!d.cn||stamp===host.stamp)return;
  host.lang="zh-Hans";host.classList.add("le-zh");
  if(d.revised){
    const note=document.createElement("small");
    note.className="le-revised";
    note.textContent="据英文原书补校";
    host.appendChild(note);
  }
  leParallel(host,d);leLocate(host,d);
}
Object.assign(window.HammingLab,{probability:learnCell,probabilityControls:learnControls});
