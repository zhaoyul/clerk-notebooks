function reader(host,id,raw) {
  if(host.model===id)return;
  host.model=id;
  const parts=typeof raw==="string"?JSON.parse(raw):raw;
  if(!parts||!parts.length){host.textContent="未加载本地书稿";return}
  const chinese=id[0]==="P", start=Math.max(0,parts.findIndex(p=>p.focus));
  host.innerHTML='<details><summary>'+(chinese?'中文译本 · 直达实验对应小节':'英文原书 · 对照阅读')+'<small>'+parts.length+(chinese?' 节':' 组')+'</small></summary><div class="ha-rbar"><button type="button" aria-label="上一段">←</button><select aria-label="原书章节">'+parts.map((p,i)=>'<option value="'+i+'">'+esc(p.label)+'</option>').join("")+'</select><button type="button" aria-label="下一段">→</button><button type="button">'+(chinese?'定位实验':'回到开头')+'</button></div><article class="ha-pages" tabindex="0"></article></details>';
  const details=host.querySelector('details'),sel=host.querySelector('select'),body=host.querySelector('article'),bs=host.querySelectorAll("button");
  let i=start;
  function load(n,focus){
    i=Math.max(0,Math.min(parts.length-1,n));sel.value=String(i);
    bs[0].disabled=i===0;bs[1].disabled=i===parts.length-1;
    body.innerHTML=parts[i].html;body.scrollTop=0;
    const target=body.querySelector(".ha-focus");
    if(focus&&target)requestAnimationFrame(()=>{body.scrollTop=target.getBoundingClientRect().top-body.getBoundingClientRect().top+body.scrollTop-15});
  }
  sel.onchange=()=>load(+sel.value,false);
  bs[0].onclick=()=>load(i-1,false);bs[1].onclick=()=>load(i+1,false);bs[2].onclick=()=>load(start,true);
  details.ontoggle=()=>{if(details.open&&!body.firstChild)load(start,true)};
}
window.HammingLab.reader=reader;
