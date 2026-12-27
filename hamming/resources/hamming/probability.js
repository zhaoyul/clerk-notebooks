// Native Clerk cells share rendering code, never their parameters.
const prButton=(label,action,extra="")=>'<button type="button" data-act="'+action+'" '+extra+'>'+esc(label)+'</button>';
const prNumber=x=>typeof x!=="number"?String(x):x===0?"0":Math.abs(x)<1e-5||Math.abs(x)>=1e8?x.toExponential(5):String(+x.toPrecision(8));
function prGo(id){
  const el=document.getElementById(id);
  if(el){el.scrollIntoView({block:"start",behavior:matchMedia("(prefers-reduced-motion: reduce)").matches?"instant":"smooth"});}
}
function probabilityControls(host,d,values,commit){
  const {id,title,hint,params}=d;
  if(host.model!==id){
    host.model=id;host.id="lab-"+id;
    const tag=id.endsWith("-side")?"旁注":id.includes("-")?"例 "+id:"本节实验";
    host.innerHTML='<div class="pr-kicker"><span>'+esc(tag)+'</span><b>'+esc(title)+'</b>'+prButton("恢复初值","reset")+'</div>'+
      '<p class="pr-hint">'+esc(hint)+'</p><div class="ha-sliders">'+params.map(([name,lo,hi,step,v])=>
       '<label><span>'+esc(name)+'<output></output></span><input type="range" min="'+lo+'" max="'+hi+'" step="'+step+'" aria-label="'+esc(name)+'"></label>').join("")+'</div>';
  }
  const fields=Array.from(host.querySelectorAll('input'));
  const set=a=>fields.forEach((el,i)=>{
    if(+el.value!==a[i])el.value=a[i];
    el.parentNode.querySelector("output").textContent=prNumber(a[i])+(params[i][5]||"");
  });
  const send=(a,now)=>{
    clearTimeout(host.wait);set(a);
    const update=()=>{if(host.isConnected)commit(a)};
    if(now)update();else host.wait=setTimeout(update,155);
  };
  fields.forEach(el=>{
    el.oninput=()=>send(fields.map(e=>+e.value),false);
    el.onchange=()=>send(fields.map(e=>+e.value),true);
  });
  host.querySelector("button").onclick=()=>send(params.map(a=>a[4]),true);
  set(values);
}
function prChart(host,d){
  host.innerHTML='<div class="ha-plot"></div><div class="ha-metrics pr-stats" aria-live="polite"></div>';
  host.id="chart-"+d.id;
  const canvas=host.firstElementChild;
  const stats=host.lastElementChild;
  stats.style.setProperty("--cols",d.metrics.length);
  stats.innerHTML=d.metrics.map(([k,v,u])=>'<div><small>'+esc(k)+'</small><strong>'+esc(prNumber(v))+'</strong><span> '+esc(u??"")+'</span></div>').join("");
  const [x="",y=""]=d.axes||[],opts={x,y};
  if(d.lines){
    const series=d.lines.filter(x=>x[1]?.length).map(([label,points])=>{
      if(points.every(([x,y])=>x===points[0][0]&&y===points[0][1]))points=[points[0]];
      return {label,points,dots:points.length<=12};
    });
    if(d.equal&&series.length){
      const radius=Math.max(1,...series.flatMap(s=>s.points.flatMap(([a,b])=>[Math.abs(a),Math.abs(b)])))*1.025;
      Object.assign(opts,{xMin:-radius*598/200,xMax:radius*598/200,yMin:-radius,yMax:radius});
    }
    if(series.length)draw(canvas,{series,opts});
    else canvas.textContent="在当前条件下没有符合条件的点.";
  }else if(d.bars){
    const groups=d.bars.map(row=>String(row[0])),n=Math.max(1,...d.bars.map(r=>r.length-1));
    const series=seq(n).map(i=>({label:d.legend?.[i]||y||("数值"+(n>1?i+1:"")),values:d.bars.map(r=>r[i+1]??0)}));
    const vals=series.flatMap(s=>s.values);
    opts.yMin=Math.min(0,...vals);opts.yMax=Math.max(0,...vals);
    if(opts.yMin===opts.yMax)opts.yMax=1;
    draw(canvas,{groups,series,opts});
    const ticks=[...canvas.querySelectorAll('svg text[y="258"]')];
    if(ticks.length>1){
      const w=580/ticks.length;
      for(const t of ticks)if(t.getComputedTextLength()>w){t.setAttribute("font-size","12");t.setAttribute("textLength",w);t.setAttribute("lengthAdjust","spacingAndGlyphs");}
    }
  }else if(d.svg)draw(canvas,{svg:d.svg,labels:d.legend||[]});
  else if(d.grid){
    const palette=["#2e4558",...colors],n=Math.max(...d.grid.map(r=>r.length));
    canvas.innerHTML='<div class="ha-leg">'+(d.legend||[]).map((l,i)=>'<span><i style="background:'+palette[i]+'"></i>'+esc(l)+'</span>').join('')+
      '</div><div class="pr-matrix"><div style="--n:'+n+';--min:'+(d.cells?34:7)+'px">'+d.grid.map((r,i)=>r.map((code,j)=>{
        const txt=d.cells?.[i]?.[j]??"";
        return '<span style="background:'+palette[code]+';color:'+(code?"#102337":"#daebf8")+'" title="'+esc([i+1,j+1].join(", ")+" · "+(d.legend?.[code]||"")+" "+txt)+'">'+esc(txt)+'</span>';
      }).join("")).join("")+'</div></div>';
  }
}
const prProgress=new Map();
function prDerive(host,d){
  const {steps,id}=d, n=steps.length;
  host.id="steps-"+id;
  host.innerHTML='<div class="pr-stepbar"><b>数值推导</b><small></small>'+prButton("上一步","back")+prButton("下一步","next")+prButton("展开全部","all")+
    '</div><ol class="pr-work">'+steps.map(([title,s])=>'<li><b>'+esc(title)+'</b><div>'+esc(s)+'</div></li>').join("")+'</ol>'+
    '<details class="pr-code"><summary>在 Clojure REPL 中复算</summary><pre></pre></details>';
  const ns="hamming.prob.m"+id.split(".")[0].padStart(2,"0");
  host.querySelector("pre").textContent="(require '"+ns+")\n(-> (get "+ns+'/models "'+id+'")\n    (:run)\n    (apply [['+d.arguments.join(" ")+']])\n    (select-keys [:metrics :steps]))';
  let at=Math.min(n,prProgress.get(id)||1);
  const [prev,next,all]=host.querySelectorAll("button"), rows=host.querySelectorAll("li");
  const paint=()=>{
    prProgress.set(id,at);
    rows.forEach((li,i)=>{li.hidden=i>=at;li.classList.toggle("present",i===at-1)});
    host.querySelector("small").textContent=at+" / "+n;prev.disabled=at===1;next.disabled=at===n;all.textContent=at===n?"从头推导":"展开全部";
  };
  prev.onclick=()=>{at--;paint()};next.onclick=()=>{at++;paint()};all.onclick=()=>{at=at===n?1:n;paint()};paint();
}
function prOverview(host,d){
  host.innerHTML='<div class="pr-count"><b>'+d.models.length+' 个独立实验</b> · '+d.equations+' 条展示公式</div><div class="pr-jumps"></div>';
  let replay;
  if(d.equations){
    replay=document.createElement("button");replay.type="button";replay.textContent="从首式推导";
    replay.onclick=()=>{const first=document.querySelector(".pr-eq");if(first?.sourcePart)prWalk(first.sourcePart)};

  }
  try{
    const [section,key,stamp]=JSON.parse(sessionStorage.getItem("ha-find")||"[]");
    if(section===d.key&&Date.now()-stamp<30000){
      sessionStorage.removeItem("ha-find");
      if(key!==section)requestAnimationFrame(()=>requestAnimationFrame(()=>prGo(document.getElementById("ex-"+key)?"ex-"+key:"lab-"+key)));
    }
  }catch(_){}
  for(const {key,kind,title} of d.models){
    const b=document.createElement("button");b.type="button";
    b.textContent=kind==="section"?"本节实验":kind==="aside"?"数学旁注":"例 "+key;
    b.title=title;b.onclick=()=>prGo(kind==="section"?"lab-"+key:document.getElementById("ex-"+key)?"ex-"+key:"lab-"+key);
    host.lastElementChild.appendChild(b);
  }
  if(replay)host.lastElementChild.appendChild(replay);
}
function prDialog(heading){
  const panel=document.createElement("dialog");panel.className="pr-dialog";
  panel.innerHTML='<div class="pr-stepbar"><b>'+esc(heading)+'</b>'+prButton("关闭","close")+'</div><div></div>';
  panel.querySelector("button").onclick=()=>panel.close();
  panel.onclick=e=>{if(e.target===panel)panel.close()};
  panel.onclose=()=>panel.remove();document.body.appendChild(panel);panel.showModal();
  return panel.lastElementChild;
}
function prText(host,d){
  host.innerHTML=d.html;
  host.querySelectorAll("math,img").forEach(el=>{
    const image=el.localName==="img";
    el.setAttribute("title",image?"查看大图":"放大并拆解行内公式");
    el.tabIndex=0;
    el.onclick=()=>{
      const wrap=prDialog(image?"原书插图":"行内公式");
      if(image)wrap.appendChild(el.cloneNode(true));
      else{wrap.className="pr-eq";prFormula(wrap,{html:el.outerHTML},true)}
    };
    el.onkeydown=e=>{if(e.key==="Enter"||e.key===" "){e.preventDefault();el.click()}};
  });
}
// Each displayed equation owns an inspector. Keep source MathML intact.
function prFormula(host,d,inline=false){
  host.sourcePart=d;
  if(!inline)host.id="formula-"+d.scope+"-"+d.ordinal;
  host.innerHTML='<div class="pr-math">'+d.html+'</div><div class="pr-tools">'+prButton("拆解","inspect",'aria-expanded="false"')+'</div><div class="pr-inspect" hidden></div>';
  const [body,tools,panel]=host.children, math=body.querySelector("math"), toggle=tools.querySelector("button");
  if(!math)return;
  if(inline)math.setAttribute("display","block");
  const name=inline?"行内":'式 '+String(d.number).padStart(2,"0");
  toggle.textContent=name+" · 拆解";
  function inspect(){
    const add=(where,label,action,fn)=>{
      const el=document.createElement("button");el.type="button";el.textContent=label;el.dataset.act=action;el.onclick=fn;where.appendChild(el);return el;
    };
    const row=document.createElement("div");row.className="pr-row";panel.appendChild(row);
    const pieces=[...math.querySelectorAll("mo")].filter(m=>/^(=|≈|≤|≥|≠|<|>|≃|∝|⇒|→|≡)$/.test(m.textContent.trim())&&!m.closest("mfrac,msub,msup,munder,mover,munderover,msubsup,msqrt"));
    const after=m=>{const list=[];for(let el=m;el&&el!==math;el=el.parentElement){
      for(let sib=el.nextElementSibling;sib;sib=sib.nextElementSibling)list.push(sib);
    }return list};
    let split=pieces.length?after(pieces[0]):[];
    if(!split.length)split=[math];
    const desc=split[0]===math?"遮住公式":"遮住右侧";
    let hidden=false;
    const mask=add(row,desc,"mask",()=>{
      hidden=!hidden;split.forEach(e=>e.classList.toggle("pr-blind",hidden));mask.textContent=hidden?"显示原式":desc;
    });
    if(!inline){
      const lab=d.near||d.scope.replace(/-practice$/,"");
      add(row,"按原文推导","walk",()=>prWalk(d));
      add(row,"对应实验 ↗","lab",()=>prGo("lab-"+lab));
      if(d.total>1){
        const jump=i=>{
          const t=document.getElementById("formula-"+d.scope+"-"+i);
          if(t){if(t.lastElementChild.hidden)t.querySelector('[data-act=inspect]').click();prGo(t.id)}
        };
        add(row,"← 上式","prev",()=>jump(d.ordinal-1)).disabled=d.ordinal===1;
        row.appendChild(document.createTextNode(d.ordinal+" / "+d.total));
        add(row,"下式 →","next",()=>jump(d.ordinal+1)).disabled=d.ordinal===d.total;
      }
    }
    const glyphs=[...math.querySelectorAll("mi,mn")];
    const keys=[...new Set(glyphs.map(e=>e.textContent.trim()).filter(Boolean))];
    if(keys.length){
      const symbols=document.createElement("div");symbols.className="pr-row pr-symbols";symbols.textContent="追踪 ";panel.appendChild(symbols);
      for(const key of keys){
        const b=add(symbols,key,"highlight",()=>{
          const on=b.getAttribute("aria-pressed")!=="true";
          symbols.querySelectorAll("button").forEach(e=>e.setAttribute("aria-pressed",String(e===b&&on)));
          glyphs.forEach(el=>el.classList.toggle("pr-lit",on&&el.textContent.trim()===key));
        });
      }
    }
    const nodes=[...math.querySelectorAll("mfrac,msup,msub,msubsup,msqrt,mroot,munder,mover,munderover,mtr")];
    const parts={mfrac:["分子","分母"],msup:["底数","指数"],msub:["主体","下标"],msubsup:["主体","下标","上标"],msqrt:["被开方数"],mroot:["被开方数","根指数"],munder:["主体","下限"],mover:["主体","上标"],munderover:["主体","下限","上限"]};
    if(nodes.length){
      const detail=document.createElement("details");detail.className="pr-split";
      detail.innerHTML="<summary>逐项查看结构 ("+nodes.length+")</summary>";
      nodes.forEach((node,i)=>{
        const line=document.createElement("div");
        const mark=add(line,"#"+(i+1),"focus",()=>{
          const on=!node.classList.contains("pr-target");
          nodes.forEach(el=>el.classList.toggle("pr-target",el===node&&on));
          if(on)node.scrollIntoView({block:"nearest",inline:"nearest"});
        });
        mark.title="定位到原式";
        [...node.children].forEach((child,j)=>{
          const item=document.createElement("span");item.textContent=(parts[node.localName]?.[j]||"第 "+(j+1)+" 列")+" ";
          const m=document.createElementNS(math.namespaceURI,"math");
          m.appendChild(child.cloneNode(true));item.appendChild(m);line.appendChild(item);
        });
        detail.appendChild(line);
      });panel.appendChild(detail);
    }
    if(typeof prSubstitute==="function"){
      const sub=document.createElement("div");sub.className="pr-substitute";prSubstitute(sub,math);if(sub.childNodes.length)panel.appendChild(sub);
    }
  }
  toggle.onclick=()=>{
    if(!panel.children.length)inspect();
    panel.hidden=!panel.hidden;
    toggle.setAttribute("aria-expanded",String(!panel.hidden));
    toggle.textContent=name+(panel.hidden?" · 拆解":" · 收起");
    if(panel.hidden){
      if(math.matches(".pr-blind")||math.querySelector(".pr-blind"))panel.querySelector("[data-act=mask]").click();
      panel.querySelector('[aria-pressed="true"]')?.click();
      math.querySelectorAll(".pr-target").forEach(el=>el.classList.remove("pr-target"));
    }
  };
  if(inline)toggle.click();
}
function probability(host,kind,data){
  const stamp=JSON.stringify(data);
  if(host.stamp===stamp)return;
  ({search:prFind,overview:prOverview,graph:prChart,steps:prDerive,text:prText,eq:prFormula})[kind](host,data);
  host.stamp=stamp;
}
Object.assign(window.HammingLab,{probability,probabilityControls});
// Replay a derivation using the actual paragraph breaks and formulae in this notebook.
// A formula is never inferred by evaluating arbitrary text.
function prWalk(d){
  const all=[...document.querySelectorAll(".pr-text,.pr-eq")].filter(e=>!e.closest("dialog"));
  const chain=all.filter(el=>el.sourcePart?.scope===d.scope);
  if(!chain.length)return;
  const wrap=prDialog("按原文推导 · "+d.scope.replace("-practice"," 练习").replace("-side"," 旁注"));
  wrap.className="pr-walk";
  let idx=Math.max(0,chain.findIndex(el=>el.sourcePart.number===d.number));
  function show(){
    const current=chain[idx],before=chain[idx-1],p=all.indexOf(current);
    const intro=[];
    for(let i=p-1;i>=0&&all[i].classList.contains("pr-text");i--){
      const clone=all[i].cloneNode(true);
      clone.querySelectorAll("[id],[tabindex],[title]").forEach(el=>{el.removeAttribute("id");el.removeAttribute("tabindex");el.removeAttribute("title")});
      intro.unshift(clone.outerHTML);
      if(clone.querySelector("h3"))break;
    }
    wrap.innerHTML='<div class="pr-stepbar">'+prButton("← 上式","back")+'<b></b>'+prButton("下式 →","next")+prButton("定位原文 ↗","locate")+'</div>'+
      (before?'<small>上式</small><div class="pr-math">'+before.sourcePart.html+'</div>':'')+
      (intro.length?'<div class="pr-context">'+intro.join("")+'</div>':'')+
      '<div class="pr-math pr-current">'+current.sourcePart.html+'</div><div class="pr-row">'+prButton("揭示下一步","reveal")+prButton("重新推导","restart")+'<small></small></div>';
    wrap.querySelector(".pr-stepbar b").textContent=(idx+1)+" / "+chain.length;
    const expr=wrap.querySelector(".pr-current math");
    const rows=[...expr.querySelectorAll("mtable > mtr")].filter(e=>e.closest("mtable")?.parentElement===expr);
    const row=expr.firstElementChild?.localName==="mrow"?expr.firstElementChild:expr;
    const cuts=[...row.children].filter(e=>e.localName==="mo"&&/^(=|≈|≤|≥|≠|<|>|≃|∝|⇒|→|≡)$/.test(e.textContent.trim())&&e.nextElementSibling);
    let chunks=[];
    if(rows.length>1)chunks=rows.map(e=>[e]);
    else if(cuts.length){
      cuts.forEach((c,i)=>{
        const chunk=[];
        for(let e=c.nextElementSibling;e;e=e.nextElementSibling){chunk.push(e);if(e===cuts[i+1])break}
        chunks.push(chunk);
      });
    }else chunks=[[expr]];
    let k=0;
    const button=a=>wrap.querySelector('[data-act="'+a+'"]');
    function drawStep(){
      chunks.forEach((chunk,j)=>chunk.forEach(el=>el.classList.toggle("pr-blind",j>=k)));
      button("reveal").disabled=k===chunks.length;
      button("restart").disabled=k===0;
      button("reveal").textContent=k===chunks.length?"已揭示全部":"揭示下一步";
      wrap.querySelector(".pr-row small").textContent=k+" / "+chunks.length;
      if(k>0)chunks[k-1].at(-1)?.scrollIntoView({inline:"nearest",block:"nearest"});
    }
    button("reveal").onclick=()=>{k++;drawStep()};
    button("restart").onclick=()=>{k=0;drawStep()};
    button("back").disabled=idx===0;
    button("next").disabled=idx===chain.length-1;
    button("back").onclick=()=>{idx--;show()};
    button("next").onclick=()=>{idx++;show()};
    button("locate").onclick=()=>{wrap.closest("dialog").close();prGo(current.id)};
    drawStep();
  }
  show();
}
function prFind(host,sections){
  host.innerHTML='<div class="pr-search"><label>查找小节和例题<input type="search" placeholder="输入编号或关键词, 如 1.8-2 或 熵"></label><small role="status"></small><div></div></div>';
  const field=host.querySelector("input"),status=host.querySelector("small"),list=status.nextElementSibling;
  const items=sections.flatMap(s=>s.models.map(m=>({...m,href:s.href,section:s.key})));
  field.oninput=()=>{
    list.replaceChildren();
    const q=field.value.trim().toLowerCase().replace(/\s/g,"");
    const hits=q?items.filter(m=>m.title.replace(/\s/g,"").toLowerCase().includes(q)):[];
    status.textContent=q?hits.length+" 项":"";
    for(const m of hits){
      const a=document.createElement("a");a.href=m.href;
      a.textContent=m.title+" ↗";
      a.onclick=()=>{try{sessionStorage.setItem("ha-find",JSON.stringify([m.section,m.key,Date.now()]))}catch(_){}};
      list.appendChild(a);
    }
  };
}
// Evaluate only complete arithmetic segments of a display equation. All symbols and
// operations are recognized from individual MathML nodes, never from a source string.
function prSubstitute(host, math) {
  if (!host || !math || math.localName !== "math") return;
  const kids = node => Array.from(node.children).filter(x => x.localName !== "mspace");
  const symbol = node => (node?.textContent || "").trim();
  const fail = () => { throw new Error("超出可代入范围"); };
  const names = /^[abchkmnpqrstuvwxyABCMNRSTXYZαβγθλμσϵ]$/u;
  const unary = new Map([["ln", Math.log], ["exp", Math.exp], ["sin", Math.sin], ["cos", Math.cos]]);
  const check = x => {
    if (!Number.isFinite(x)) throw new Error("超出实数或数值范围");
    return x;
  };
  const binary = (op, a, b) => {
    if (op === "+") return a + b;
    if (op === "−") return a - b;
    if (op === "×") return a * b;
    if (op === "/") {
      if (b === 0) throw new Error("分母不能为 0");
      return a / b;
    }
    if (op === "^") {
      if (a === 0 && b <= 0) throw new Error("0 的指数须为正");
      if (a < 0 && !Number.isInteger(b)) throw new Error("负底数仅支持整数指数");
      return Math.pow(a, b);
    }
    fail();
  };
  const node = (kind, label, fn) => ({kind, label, value: env => check(fn(env))});
  const variable = id => {
    if (!names.test(id)) fail();
    return node("var", id, env => env.get(id));
  };
  const combine = (op, a, b) => {
    const priority = x => ({"+": 1, "−": 1, "×": 2, "/": 2, neg: 3, "^": 4})[x] || 5;
    const wrap = (el, parens) => parens ? "(" + el.label + ")" : el.label;
    const left = wrap(a, priority(a.kind) < priority(op));
    const right = wrap(b, priority(b.kind) < priority(op) ||
      (priority(b.kind) === priority(op) && ["−", "/", "^"].includes(op)) ||
      (b.kind === "neg" && op !== "^"));
    const name = op === "^" ? left + "^" + right : left + " " + op + " " + right;
    return node(op, name, env => binary(op, a.value(env), b.value(env)));
  };
  // Parentheses inside mrow normally represent grouping. An identifier followed by
  // a parenthesis may instead denote a function, e.g. p(x), and is refused.
  function parse(list, used, depth = 0) {
    if (depth > 16 || !list.length || list.length > 80) fail();
    const part = el => parse([el], used, depth + 1);
    let i = 0;
    const look = () => {
      const el = list[i];
      if (!el) return "";
      if (el.localName === "mo" || el.localName === "mi") {
        const op = symbol(el);
        if (op === "-") return "−";
        if (op === "·" || op === "⋅" || op === "⁢") return "×";
        return op;
      }
      return "#";
    };
    const read = () => {
      const el = list[i++], tag = el.localName, text = symbol(el), cs = kids(el);
      if (tag === "mrow") {
        const a = parse(cs, used, depth + 1);
        return a;
      }
      if (tag === "mn" && /^([0-9]+(\.[0-9]+)?|\.[0-9]+)$/.test(text) && !cs.length) {
        const x = check(Number(text));
        if (x > Number.MAX_SAFE_INTEGER) fail();
        return node("num", text, () => x);
      }
      if (tag === "mi" && !cs.length) {
        if (text === "π") return node("num", text, () => Math.PI);
        const a = variable(text);
        used.add(text);
        return a;
      }
      if (tag === "msub" && cs.length === 2 && cs[0].localName === "mi" &&
          cs[1].localName === "mn" && /^[0-9]{1,2}$/.test(symbol(cs[1]))) {
        const base = symbol(cs[0]);
        if (!names.test(base)) fail();
        const id = base + [...symbol(cs[1])].map(s => "₀₁₂₃₄₅₆₇₈₉"[+s]).join("");
        used.add(id);
        return node("var", id, env => env.get(id));
      }
      if (tag === "mfrac" && cs.length === 2 && !el.hasAttribute("linethickness"))
        return combine("/", part(cs[0]), part(cs[1]));
      if (tag === "msqrt") {
        const a = parse(cs, used, depth + 1);
        return node("sqrt", "√(" + a.label + ")", env => Math.sqrt(a.value(env)));
      }
      if (tag === "msup" && cs.length === 2) {
        const base = cs[0].localName === "mi" && symbol(cs[0]) === "e"
          ? node("num", "e", () => Math.E) : part(cs[0]);
        // Avoid a false reading of ungrouped expressions like a^b^c.
        if (base.kind === "^") fail();
        return combine("^", base, part(cs[1]));
      }
      fail();
    };
    function primary() {
      if (!list[i]) fail();
      if (look() === "(") {
        ++i;
        const a = add();
        if (look() !== ")") fail();
        ++i;
        return node("group", "(" + a.label + ")", env => a.value(env));
      }
      return read();
    }
    function factor() {
      const func = look();
      if (unary.has(func)) {
        ++i;
        const a = primary();
        if (!["num", "var", "group"].includes(a.kind)) fail();
        if (!["", ")", "−", "+", "×", "/"].includes(look())) fail();
        const label = func + (a.kind === "group" ? a.label : "(" + a.label + ")");
        return node("func", label, env => unary.get(func)(a.value(env)));
      }
      const a = primary();
      if (look() !== "!") return a;
      ++i;
      const arg = ["var","num","group"].includes(a.kind) ? a.label : "(" + a.label + ")";
      return node("fact", arg + "!", env => {
        const n = a.value(env);
        if (!Number.isInteger(n) || n < 0 || n > 170)
          throw new Error("阶乘仅支持 0 到 170 的整数");
        let z = 1;
        for (let k = 2; k <= n; k++) z *= k;
        return z;
      });
    }
    function product() {
      const negative = look() === "−";
      if (negative) ++i;
      let right = factor(), a = right, slash = false;
      while (i < list.length && !["+", "−", ")"].includes(look())) {
        const explicit = ["/", "×"].includes(look());
        const op = explicit ? look() : "×";
        if (explicit) ++i;
        const b = factor();
        if (!explicit) {
          if (slash || b.kind === "num") fail();
          if (b.kind === "group" && !["num", "group"].includes(right.kind)) fail();
          if (["+", "−", "neg"].includes(b.kind)) fail();
          if (right.kind === "var" && b.kind === "var" &&
              /^[A-Z]$/.test(right.label) && /^[A-Z]$/.test(b.label)) fail();
          if (right.kind === "num" && b.kind === "/") fail(); // mixed number
        }
        slash = op === "/";
        a = combine(op, a, b);
        right = b;
      }
      const result = a;
      const arg = ["+", "−", "neg"].includes(a.kind) ? "(" + a.label + ")" : a.label;
      return negative ? node("neg", "−" + arg, env => -result.value(env)) : a;
    }
    function add() {
      let a = product();
      while (look() === "+" || look() === "−") {
        const op = look();
        ++i;
        a = combine(op, a, product());
      }
      return a;
    }
    const result = add();
    if (i !== list.length) fail();
    return result;
  }
  let row = kids(math);
  while (row.length === 1 && row[0].localName === "mrow") row = kids(row[0]);
  if (row.length > 120) return;
  const last = () => row[row.length - 1];
  if (last()?.localName === "mtext" && /^\(\d+\.[\dA-Z]+-\d+\)$/.test(symbol(last()))) row.pop();
  if (["mi", "mo"].includes(last()?.localName) && [".", ","].includes(symbol(last()))) row.pop();
  const pieces = [[]], stack = [];
  for (const el of row) {
    const op = el.localName === "mo" ? symbol(el) : "";
    if (["(", "[", "{"].includes(op)) stack.push(op);
    if ([")", "]", "}"].includes(op) && stack.pop() !== ({")":"(", "]":"[", "}":"{"})[op]) return;
    if (!stack.length && [",", ";", "⇒", "⇔"].includes(op)) return;
    if (!stack.length && op === "=") pieces.push([]);
    else pieces[pieces.length - 1].push(el);
  }
  if (stack.length || pieces.length > 5) return;
  const expressions = [], vars = new Set();
  for (let k = 0; k < pieces.length; k++) {
    const used = new Set();
    try {
      const a = parse(pieces[k], used);
      if (!used.size || ["var", "num"].includes(a.kind) || a.label.length > 84) continue;
      if (a.kind === "group" && !/[+−×/^!√]/.test(a.label)) continue;
      const label = pieces.length === 1 ? "原式" : pieces.length === 2 ?
        (k === 0 ? "左式" : "右式") : "第 " + (k + 1) + " 段";
      expressions.push({a, label});
      used.forEach(v => vars.add(v));
    } catch (_) { /* Unsupported fragments are left to the original MathML viewer. */ }
  }
  if (!expressions.length || expressions.length > 3 || vars.size > 4) return;
  const doc = host.ownerDocument;
  function insert(parent, tag, css, text) {
    const el = doc.createElement(tag);
    if (css) el.className = css;
    if (text != null) el.textContent = text;
    parent.appendChild(el);
    return el;
  }
  const main = host;
  main.className = "pr-substitute";
  const controls = insert(main, "div", "pr-inputs");
  const fields = new Map();
  const defaults = {n: 6, N: 10, T: 10, m: 3, k: 2, x: 0.5, y: 0.2, u: 0.25, v: 0.3, t: 0.8, r: 0.5,
    p: vars.has("T") || (vars.has("a") && vars.has("b")) ? 0.4 : 0.5, q: 0.5, σ: 1, μ: 0, ϵ: 0.1};
  insert(controls, "strong", "", "数值代入");
  for (const key of vars) {
    const label = insert(controls, "label", "", key + " ");
    const field = insert(label, "input");
    field.type = "number";
    field.step = "any";
    field.defaultValue = String(defaults[key[0]] ?? 2);
    field.value = field.defaultValue;
    fields.set(key, field);
  }
  let linked;
  if (vars.has("p") && vars.has("q")) {
    const label = insert(controls, "label", "", "q = 1 − p ");
    linked = insert(label, "input");
    linked.type = "checkbox";
    linked.checked = true;
  }
  const reset = insert(controls, "button", "", "重置");
  reset.type = "button";
  const values = insert(main, "div", "pr-values");
  for (const expr of expressions) {
    const line = insert(values, "div");
    insert(line, "span", "", expr.label + "  " + expr.a.label + " = ");
    expr.out = insert(line, "output");
    expr.out.setAttribute("aria-live", "polite");
  }
  insert(main, "small", "", "只代入列出的算式. 请按题意设置变量, 单次数值相等不能证明恒等式.");
  function update() {
    if (linked) {
      const q = fields.get("q"), p = fields.get("p").valueAsNumber;
      q.disabled = linked.checked;
      if (linked.checked) q.value = Number.isFinite(p) ? String(1 - p) : "";
    }
    const env = new Map(Array.from(fields, ([k, f]) => [k, f.valueAsNumber]));
    for (const {a, out} of expressions) {
      try {
        if ([...env.values()].some(x => !Number.isFinite(x))) throw new Error("请填入数值");
        out.textContent = String(+a.value(env).toPrecision(9));
      } catch (error) { out.textContent = error.message; }
    }
  }
  controls.addEventListener("input", update);
  reset.addEventListener("click", () => {
    for (const field of fields.values()) field.value = field.defaultValue;
    if (linked) linked.checked = true;
    update();
  });
  update();
}
