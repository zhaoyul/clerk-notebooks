function binomial(n,p) {
  const v=[(1-p)**n];
  for(let j=1;j<=n;j++) v.push(v[j-1]*(n-j+1)*p/(j*(1-p)));
  return v;
}
register("P01",([s,k],g)=>{
  const [mint,orange]=g.colors;
  let svg="",n=0,h=0;
  for(let x=1;x<=6;x++) for(let y=1;y<=6;y++){
    const ok=2-x%2-y%2>=k, win=ok&&x+y===s;
    n+=ok;h+=win;
    const color=win?orange:ok?mint:"#647487", cx=195+x*43,cy=y*43+2;
    svg+=`<rect x="${cx-19}" y="${cy-19}" rx="6" width="38" height="38" stroke="${color}" stroke-opacity="${ok?0.85:0.25}" fill="${color}" fill-opacity="${win?1:ok?0.10:0.03}"/><text x="${cx}" y="${cy+6}" font-size="16" fill="${win?'#142531':color}" text-anchor="middle">${x+y}</text>`;
    if(y===1)svg+=`<text x="${cx}" y="16" fill="#dbe9f8" text-anchor="middle">${x}</text>`;
    if(x===1)svg+=`<text x="200" y="${cy+6}" fill="#dbe9f8" text-anchor="middle">${y}</text>`;
  }
  g.custom(svg+`<g fill="#b9c8d5" font-size="16"><text x="78" y="151">第二颗 →</text><text x="514" y="28">← 第一颗</text><text x="518" y="139">P (和 = ${s})</text><text x="518" y="178" font-size="27" fill="${orange}">${h} / ${n}</text></g>`,["保留","命中"]);
  return [["条件内",n,"格"],["命中",h,"格"],["条件概率",100*h/n,"%"]];
});
register("P02",([n,r,k],g)=>{
  const p=r/100,b=binomial(n,p);
  g.bars(b.map((_,j)=>j),[{label:"接收",values:b.map((v,j)=>j<k?v:0)},{label:"退回",values:b.map((v,j)=>j>=k?v:0)}],{x:"不合格件数",y:"概率",stack:true});
  return [["期望",n*p,"件"],["方差",n*p*(1-p),"件²"],["退回率",100*b.slice(k).reduce((x,y)=>x+y,0),"%"]];
});
register("P03",([n,m],g)=>{
  let a=1; const seq=Array.from({length:n},(_,i)=>[i+1,a*=Math.max(0,1-i/m)]);
  g.lines([{label:"各下各的楼层",points:seq,dots:true},{label:"有人同层",points:seq.map(([x,y])=>[x,1-y]),dots:true}],{x:"乘客 / 人",y:"概率",xMin:0,yMin:0,yMax:1});
  return [["楼层互异",a*100,"%"],["有人同层",(1-a)*100,"%"],["预计停靠",m*(1-(1-1/m)**n),"层"]];
});
register("P04",([r,n],g)=>{
  const p=r/100;let u=1,v=0;const a=[],b=[],c=[];
  for(let i=0;i<=n;i++){
    a.push([i,1-u-v]); b.push([i,u]); c.push([i,v]);
    if(i<n)[u,v]=[(1-p)*(u+v),p*u];
  }
  g.lines([{label:"已经完成",points:a},{label:"未完成 · 末尾零个",points:b},{label:"未完成 · 末尾一个",points:c}],{x:"投掷 / 次",y:"概率",yMin:0,yMax:1});
  return [["已完成",(1-u-v)*100,"%"],["仍等待",(u+v)*100,"%"],["平均等待",(1+p)/(p*p),"次"]];
});
register("P05",([h,u],g)=>{
  const d=Math.sqrt(1-h*h),prob=[d,2*Math.asin(d)/Math.PI,d*d],names=["半径均匀","端点均匀","面积均匀"];
  const svg=[u,Math.sin(Math.PI*u/2),Math.sqrt(u)].map((y,i)=>{
    const r=94,x=r*Math.sqrt(1-y*y),a=120+i*230,c=g.colors[y<d?0:1];
    return `<g transform="translate(${a} 132)"><circle r="94" fill="#142b3d" stroke="#7593ab"/><circle r="2.5" fill="white"/><path d="M${-r*h} ${-d*r}h${2*r*h}" stroke="#d4e2ed" stroke-dasharray="5 4"/><path d="M0 0V${-y*r}M${-x} ${-y*r}h${2*x}" fill="none" stroke="${c}" stroke-width="3"/><circle cy="${-y*r}" r="4" fill="${c}"/><text y="126" text-anchor="middle" font-size="16" fill="#dbe9f8">${names[i]} · ${y<d?"长":"未达"}</text></g>`;
  }).join("");
  g.custom(svg,["达到长弦条件","未达到"]);
  return prob.map((p,i)=>[names[i],p*100,"%"]);
});
register("P06",([n,m],g)=>{
  const a=[0,.4,Math.SQRT2-1,.4+Math.SQRT2/10000][m],f=Array(10).fill(0);
  for(let j=1;j<=n;j++) f[m===1?4*j%10:Math.floor(10*(j*a%1))]++;
  g.bars(f.map((_,i)=>(i/10).toFixed(1)),[{label:"落点频率",values:f.map(x=>x/n)},{label:"均匀参照",values:f.map(()=>.1)}],{x:"区间左端",y:"频率"});
  return [["步长",a,""],["占用桶数",f.filter(Boolean).length,"个"],["最大桶频偏差",Math.max(...f.map(x=>Math.abs(x/n-.1))),""]];
});
register("P07",([mu,m],g)=>{
  const xs=Array.from({length:m},(_,i)=>i+1);
  let l=-12,r=12,t,p;
  for(let j=0;j<54;j++){
    t=(l+r)/2;const w=xs.map(x=>Math.exp(t*x)),z=w.reduce((x,y)=>x+y);
    p=w.map(v=>v/z);
    if(p.reduce((s,v,i)=>s+v*xs[i],0)<mu)l=t;else r=t;
  }
  const b=xs.map(x=>x===1?(m-mu)/(m-1):x===m?(mu-1)/(m-1):0);
  const H=v=>-v.reduce((h,x)=>h+(x?x*Math.log2(x):0),0);
  g.bars(xs,[{label:"最大熵",values:p},{label:"只取两端",values:b}],{x:"点数",y:"概率"});
  return [["指数系数 λ",t,""],["最大熵",H(p),"bit"],["两端分布熵",H(b),"bit"]];
});
register("P08",([h,t],g)=>{
  const p=h/(h+t),fn=x=>(x/p)**h*((1-x)/(1-p))**t;
  const v=Array.from({length:201},(_,i)=>[i/200,fn(i/200)]);v.push([p,1]);v.sort((a,b)=>a[0]-b[0]);
  g.lines([{label:"原样本",points:v},{label:"十倍样本",points:v.map(([x,y])=>[x,y**10])}],{x:"候选概率 p",y:"相对似然",xMin:0,xMax:1,yMin:0,yMax:1});
  return [["似然峰值位置",p,""],["p = 0.5 时",fn(.5),""],["原样本量",h+t,"次"]];
});
register("P09",([n,r],g)=>{
  const p=r/100,b=binomial(n,p),mu=p*n,v=mu*(1-p);
  const a=b.map((_,i)=>Math.exp(-.5*(i-mu)**2/v)/Math.sqrt(2*Math.PI*v));
  const line=(label,pts)=>({label,points:pts.map((y,i)=>[i,y]),dots:n<31});
  g.lines([line("二项概率",b),line("正态近似",a)],{x:"成功次数",y:"单位格质量",yMin:0});
  return [["均值",mu,""],["方差",v,""],["最大绝对误差",Math.max(...b.map((x,i)=>Math.abs(x-a[i]))),""]];
});
register("P10",([n,seed],g)=>{
  let state=seed;
  const rand=()=> (state=48271*state%2147483647)/2147483647,exact=35/(48*Math.PI);
  const both=[[],[]],s=[0,0],stride=Math.ceil(n/250);
  for(let i=1;i<=n;i++){
    const u=Array.from({length:3},()=>[rand(),2*Math.PI*rand()]);
    for(let m=0;m<2;m++){
      const [[x,y],[a,b],[c,d]]=u.map(([v,t])=>{const r=m?v:Math.sqrt(v);return [r*Math.cos(t),r*Math.sin(t)]});
      s[m]+=.5*Math.abs((a-x)*(d-y)-(b-y)*(c-x));
      if(i===n||i===1||i%stride===0)both[m].push([i,s[m]/i]);
    }
  }
  g.lines([{label:"面积均匀",points:both[0]},{label:"半径均匀",points:both[1]},{label:"理论均值",points:[[1,exact],[n,exact]],dash:true}],{x:"样本数",y:"面积均值",yMin:0});
  return [["面积均匀",s[0]/n,""],["半径均匀",s[1]/n,""],["理论均值",exact,""]];
});
