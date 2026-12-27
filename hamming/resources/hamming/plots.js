const models = new Map();
function register(id, f) {models.set(id,f)}
const colors=["#69e3ca","#ffb878","#91bbff","#d8aff8"];
const fmt=(x,n=5)=>Math.abs(x)<1e-13?"0":Math.abs(x)<0.0001||Math.abs(x)>=1e6?x.toExponential(3):String(+x.toPrecision(n));
const esc=x=>String(x).replace(/&/g,"&amp;").replace(/</g,"&lt;").replace(/>/g,"&gt;").replace(/"/g,"&quot;");
const seq=n=>Array.from({length:n},(_,i)=>i);
function plotData(id,params) {
  const data={colors,
    lines(series,opts){Object.assign(data,{series,opts})},
    bars(groups,series,opts){Object.assign(data,{groups,series,opts})},
    custom(svg,labels){Object.assign(data,{svg,labels})}};
  data.result=models.get(id)(params,data);
  return data;
}
function draw(host,data) {
  const {groups,series,opts:o}=data;
  const labels=data.labels||series.map(e=>e.label);
  const text=(x,y,v,anchor="middle",c="#b9cede",sz=14)=>'<text x="'+x+'" y="'+y+'" text-anchor="'+anchor+'" font-size="'+sz+'" fill="'+c+'">'+esc(v)+'</text>';
  let body=data.svg||"",hover=null;
  if(series) {
    const p=series.flatMap(s=>s.points||[]),ys=groups?series.flatMap(s=>s.values):p.map(v=>v[1]),xs=p.map(v=>v[0]);
    let x0=groups?0:o.xMin??Math.min(...xs),x1=groups?groups.length:o.xMax??Math.max(...xs);
    let y0=o.yMin??Math.min(...ys,...(groups?[0]:[])), y1=o.yMax??Math.max(...ys);
    // Retain a visible domain when a slider collapses a series to one value.
    if(x0===x1){const pad=Math.max(.5,Math.abs(x0)*.05);x0-=pad;x1+=pad}
    if(y0===y1){const pad=Math.abs(y0)*.1||1;y0-=pad;y1+=pad}
    const left=77,W=598,H=200,base=236;
    const X=x=>left+W*(x-x0)/(x1-x0||1), Y=y=>base-H*(y-y0)/(y1-y0||1);
    body=text(left,20,o.y,"start")+text(675,286,o.x,"end");
    for(const i of seq(5)){
      const y=base-i*H/4;
      body+='<path d="M'+left+' '+y+'h'+W+'" stroke="#385166" stroke-width="0.8"/>'+text(left-10,y+5,fmt(y0+(y1-y0)*i/4,4),"end");
    }
    if(y0<0&&y1>0)body+='<path d="M77 '+Y(0)+'h598" stroke="#7e98ae"/>';
    if(groups){
      const w=W/groups.length, bw=w*0.78/(o.stack?1:series.length);
      groups.forEach((s,i)=>{
        if(i%Math.ceil(groups.length/12)===0)body+=text(X(i+.5),258,s);
        let offset=0;
        series.forEach(({label,values},j)=>{
          const v=values[i], top=Y(v+offset),y=Y(offset);
          body+='<rect x="'+(X(i)+w*.11+(o.stack?0:j*bw))+'" y="'+Math.min(y,top)+'" width="'+Math.max(bw-1,1)+'" height="'+Math.abs(y-top)+'" rx="1.6" fill="'+colors[j]+'"><title>'+esc(s+" · "+label+"  "+fmt(v))+'</title></rect>';
          if(o.stack)offset+=v;
        });
      });
    }else{
      const ticks=new Set(seq(6).map(i=>x0+(x1-x0)*i/5));
      for(const t of ticks)body+=text(X(t),258,fmt(t,4));
      for(const [j,s] of series.entries()){
        const xy=s.points.map(([x,y])=>[X(x),Y(y)]);
        if(!s.scatter)body+='<polyline fill="none" stroke="'+colors[j]+'" stroke-width="2.65" stroke-linejoin="round" '+(s.dash?'stroke-dasharray="6 6"':'')+' points="'+xy.map(a=>a.join(",")).join(" ")+'"/>';
        if(s.scatter||s.dots||xy.length===1)xy.forEach(([x,y],i)=>body+='<circle cx="'+x+'" cy="'+y+'" r="'+(s.scatter?5:3.4)+'" fill="'+colors[j]+'" stroke="#102335"><title>'+esc(s.label+"  "+s.points[i].map(v=>fmt(v)).join(", "))+'</title></circle>');
      }
      body+='<path class="ha-cursor" d="M0 0v200" stroke="#caddea" stroke-dasharray="3 3" visibility="hidden"/>';
      hover=(event,svg,tip)=>{
        const r=svg.getBoundingClientRect(), x=(event.clientX-r.left)*700/r.width;
        const cursor=svg.querySelector(".ha-cursor");
        const near=series.map(s=>s.points.reduce((a,b)=>Math.abs(X(a[0])-x)<Math.abs(X(b[0])-x)?a:b));
        const chosen=near.reduce((a,b)=>Math.abs(X(a[0])-x)<Math.abs(X(b[0])-x)?a:b)[0];
        cursor.setAttribute("transform","translate("+X(chosen)+" 36)");cursor.setAttribute("visibility","visible");
        tip.hidden=false;tip.textContent=fmt(chosen)+"  ·  "+near.map(([t,v],j)=>Math.abs(X(t)-X(chosen))<3?series[j].label+"  "+fmt(v):"").filter(Boolean).join("  /  ");
      };
    }
  }
  host.innerHTML='<div class="ha-leg">'+labels.map((x,i)=>'<span><i style="background:'+colors[i]+'"></i>'+esc(x)+'</span>').join("")+'</div><div class="ha-svg"><svg viewBox="0 0 700 296" role="img" aria-label="'+esc(labels.join(" / "))+'">'+body+'</svg></div><div class="ha-tip" hidden></div>';
  if(hover){
    const svg=host.querySelector('svg'),tip=host.querySelector('.ha-tip');
    svg.onpointermove=e=>hover(e,svg,tip);
    svg.onpointerleave=()=>{tip.hidden=true;svg.querySelector('.ha-cursor').setAttribute("visibility","hidden")};
  }
}
function readouts(host,data) {
  host.innerHTML=data.result.map(([label,v,u])=>'<div><small>'+esc(label)+'</small><strong>'+fmt(v)+'</strong><span> '+esc(u)+'</span></div>').join("");
}
function paint(id,params,part,host) {
  const d=plotData(id,params);
  if(!part||part==="plot")draw(host||document.getElementById(id+"-plot"),d);
  if(!part||part==="metrics")readouts(host||document.getElementById(id+"-metrics"),d);
}
function controls(host,id,params,compare,values,commit){
  const initial=params.map(a=>a[4]);
  if(host.model!==id){
    host.model=id;
    host.innerHTML='<div class="ha-sliders">'+params.map(([name,lo,hi,step,v,u])=>'<label><span>'+esc(name)+'<output></output></span><input type="range" min="'+lo+'" max="'+hi+'" step="'+step+'" aria-label="'+esc(name)+'"></label>').join("")+'</div><div class="ha-actions"><button type="button">对照参数</button><button type="button">恢复初值</button></div>';
  }
  const fields=Array.from(host.querySelectorAll('input'));
  const display=arr=>fields.forEach((el,i)=>{el.value=arr[i];el.parentNode.querySelector('output').textContent=el.value+" "+params[i][5]});
  const send=(a,now)=>{
    clearTimeout(host.wait);display(a);
    if(document.getElementById(id+"-plot")&&document.getElementById(id+"-metrics"))paint(id,a);
    if(now)commit(a);else host.wait=setTimeout(()=>{if(host.isConnected)commit(a)},130);
  };
  fields.forEach(el=>{el.oninput=()=>send(fields.map(e=>Number(e.value)),false);el.onchange=()=>send(fields.map(e=>Number(e.value)),true)});
  host.querySelectorAll("button").forEach((b,i)=>b.onclick=()=>send(i?initial:compare,true));
  display(values);
}
const mem={};
function local(key,value) {
  key="hamming-v1-"+key;
  if(value!==undefined)mem[key]=value;
  try{if(value!==undefined)localStorage.setItem(key,value);return localStorage.getItem(key)||""}catch(_){return mem[key]||""}
}
function journal(host,id,note){
  if(host.model===id)return;
  host.model=id;
  host.innerHTML='<label>'+esc(note)+'<textarea rows="3" placeholder="写下猜想、观察和下一步..."></textarea></label><div class="ha-actions"><button type="button"></button><span role="status"></span></div>';
  const ta=host.querySelector('textarea'),b=host.querySelector('button'),status=host.querySelector('span');
  ta.value=local(id+"-note");
  const mark=()=>b.textContent=local(id+"-done")==="1"?"✓ 已完成 · 撤销":(id.startsWith("sec-")?"标记本节完成":"标记本章完成");
  mark();b.onclick=()=>{local(id+"-done",local(id+"-done")==="1"?"0":"1");mark();window.dispatchEvent(new Event("ha-progress"))};
  ta.oninput=()=>{local(id+"-note",ta.value);try{status.textContent=localStorage.getItem("hamming-v1-"+id+"-note")===ta.value?"已保存到当前浏览器":"仅本次可用"}catch(_){status.textContent="仅本次可用"}};
}
function exportNotes(chapters){
  const t=chapters.filter(c=>local(c.id+"-note")||local(c.id+"-done")==="1").map(c=>"## "+c.id+" "+c.title+(local(c.id+"-done")==="1"?" [✓]":"")+"\n\n"+local(c.id+"-note")).join("\n\n");
  const a=document.createElement("a");a.href=URL.createObjectURL(new Blob(["# Hamming · 读书笔记\n\n"+t],{type:"text/markdown"}));a.download="Hamming-notes.md";a.click();setTimeout(()=>URL.revokeObjectURL(a.href),2000);
}
window.HammingLab={paint,controls,journal,exportNotes,local,plotData};

