register("L11", ([a,b],g)=>{
  const queue=[a,b,4,2].map((w,i)=>({w,id:"ABCD"[i]}));
  let cost=0, leaf=0, edges="", nodes="";
  while(queue.length>1){
    queue.sort((l,r)=>l.w-r.w);
    const children=queue.splice(0,2), w=children[0].w+children[1].w;
    cost+=w;
    queue.push({w,children});
  }
  const [mint,orange]=g.colors;
  const label=(x,y,value,fill="#dde9f6",size=17)=>
    '<text x="'+x+'" y="'+y+'" text-anchor="middle" font-size="'+size+'" fill="'+fill+'">'+value+'</text>';
  function visit(node,bits){
    const x=48+bits.length*156;
    if(node.id){
      const y=36+leaf++*72;
      nodes+='<rect x="'+(x-22)+'" y="'+(y-22)+'" width="172" height="44" rx="9" fill="'+mint+'" fill-opacity="0.09" stroke="'+mint+'"/>';
      nodes+=label(x+21,y+6,node.id+" · "+node.w,mint,19)+label(x+110,y+6,bits,orange,19);
      return y;
    }
    const ys=node.children.map((c,i)=>visit(c,bits+i));
    const y=(ys[0]+ys[1])/2;
    ys.forEach((childY,i)=>{
      const color=i?orange:mint;
      edges+='<path d="M'+(x+22)+' '+y+' L'+(x+134)+' '+childY+'" stroke="'+color+'" stroke-width="1.8" fill="none"/>';
      const mid=(y+childY)/2;
      edges+='<circle cx="'+(x+78)+'" cy="'+mid+'" r="12" fill="#142337"/>'+label(x+78,mid+6,i,color);
    });
    nodes+='<circle cx="'+x+'" cy="'+y+'" r="22" fill="#142337" stroke="#93a6bd"/>'+label(x,y+6,node.w);
    return y;
  }
  visit(queue[0],"");
  g.custom(edges+nodes,["命令 · 次数","路径编码"]);
  return [["总按键",cost,"次"],["平均路径",cost/queue[0].w,"步"],["节省按键",2*queue[0].w-cost,"次"]];
});

register("L12", ([m,pos],g)=>{
  const columns=[1,2,3,4,5,6,7], checks=[1,2,4], sent=Array(8).fill(0);
  [3,5,6,7].forEach((index,j)=>sent[index]=(m>>(3-j))&1);
  const parity=(xs,k)=>columns.reduce((s,i)=>s^((i&k)?xs[i]:0),0);
  checks.forEach(k=>sent[k]=parity(sent,k));
  const received=sent.slice();
  if(pos) received[pos]^=1;
  const syndrome=checks.reduce((s,k)=>s+k*parity(received,k),0);
  const fixed=received.slice();
  if(syndrome) fixed[syndrome]^=1;
  const [mint,orange,blue]=g.colors;
  const text=(x,y,value,color="#dde9f6",size=17)=>
    '<text x="'+x+'" y="'+(y+6)+'" text-anchor="middle" font-size="'+size+'" fill="'+color+'">'+value+'</text>';
  let svg=text(67,23,"位置")+text(624,23,"校验余数");
  ["发送","接收","权重 1","权重 2","权重 4","复原"].forEach((s,j)=>svg+=text(67,63+j*40,s));
  columns.forEach(i=>{
    const x=96+i*63;
    svg+=text(x,23,i,checks.includes(i)?blue:mint);
    if(i===pos) svg+='<rect x="'+(x-24)+'" y="43" width="48" height="240" rx="8" fill="'+orange+'" fill-opacity="0.09" stroke="'+orange+'"/>';
    svg+=text(x,63,sent[i])+text(x,103,received[i],i===pos?orange:"#dde9f6",19)+text(x,263,fixed[i],mint);
  });
  checks.forEach((k,j)=>{
    const y=143+j*40, odd=parity(received,k), color=odd?orange:mint;
    columns.forEach(i=>{
      const x=96+i*63;
      if(i&k) svg+='<rect x="'+(x-19)+'" y="'+(y-14)+'" rx="5" width="38" height="28" fill="'+color+'" fill-opacity="0.17"/>'+text(x,y,received[i],color);
      else svg+=text(x,y,"·","#798ba4");
    });
    svg+=text(624,y,odd,color,21);
  });
  svg+=text(624,263,"→ "+syndrome,syndrome?orange:mint,20);
  g.custom(svg,["数据位或通过","翻转或失败","校验位"]);
  const recovered=[3,5,6,7].reduce((v,i)=>2*v+fixed[i],0);
  return [["发送数据",m,""],["校验定位",syndrome,""],["复原数据",recovered,""]];
});

register("L13", ([input,noise],g)=>{
  const p=input/100, q=noise/100;
  const term=x=>x>0?-x*Math.log2(x):0;
  const h=x=>term(x)+term(1-x);
  const output=x=>h(x*(1-q)+(1-x)*q);
  const info=x=>Math.max(0,output(x)-h(q));
  const curve=fn=>Array.from({length:101},(_,i)=>[i,fn(i/100)]);
  g.lines([{label:"输出熵",points:curve(output)},
           {label:"互信息",points:curve(info),dash:true},
           {label:"所选输入",points:[[input,info(p)]],scatter:true}],
          {x:"发送 1 的比例 / %",y:"bit / 次",yMin:0,yMax:1});
  return [["输出熵",output(p),"bit"],["互信息",info(p),"bit"],["信道容量",1-h(q),"bit/次"]];
});

register("L14", ([f,fs],g)=>{
  const alias=Math.abs(f-Math.round(f/fs)*fs);
  const wave=(freq,n)=>Array.from({length:n+1},(_,i)=>[i/n,Math.cos(2*Math.PI*freq*i/n)]);
  g.lines([{label:"输入",points:wave(f,600)},
           {label:"折回频率",points:wave(alias,600),dash:true},
           {label:"样本",points:wave(f,fs),scatter:true}],
          {x:"时间 / s",y:"幅值",yMin:-1.15,yMax:1.15});
  return [["奈奎斯特频率",fs/2,"Hz"],["折回频率",alias,"Hz"],["两频率相差",f-alias,"Hz"]];
});

register("L15", ([n,pct],g)=>{
  const peak=Math.PI/(2*n);
  function series(x,s){
    let v=0.5;
    for(let k=1;k<2*n;k+=2){
      const u=peak*s*k;
      v+=2*Math.sin(k*x)/(Math.PI*k)*(u===0?1:Math.sin(u)/u);
    }
    return v;
  }
  const grid=Array.from({length:601},(_,i)=>-1.2+2.4*i/600).concat([-peak,peak]).sort((a,b)=>a-b);
  const curve=s=>grid.map(x=>[x,series(x,s)]);
  g.lines([{label:"直接截断",points:curve(0)},
           {label:"平滑后",points:curve(pct/100),dash:true},
           {label:"目标",points:[[-1.2,0],[0,0],[0,1],[1.2,1]],dash:true}],
          {x:"相位 / rad",y:"幅值",yMin:-0.15,yMax:1.15});
  return [["原峰位置",peak,"rad"],["原峰高度",series(peak,0),""],["同处平滑值",series(peak,pct/100),""]];
});

register("L16", ([n,pct],g)=>{
  const a=pct/100, pi=Math.PI;
  const h=Array.from({length:n},(_,i)=>{
    const k=i+1;
    return Math.sin(0.4*pi*k)/(pi*k)*(a+(1-a)*Math.cos(pi*k/n));
  });
  const gain=f=>h.reduce((v,c,i)=>v+2*c*Math.cos(2*pi*f*(i+1)),0.4);
  const response=Array.from({length:501},(_,i)=>[i/1000,gain(i/1000)]);
  g.lines([{label:"有限长响应",points:response},
           {label:"理想低通",points:[[0,1],[0.2,1],[0.2,0],[0.5,0]],dash:true},
           {label:"检验频点",points:[[0.3,gain(0.3)]],scatter:true}],
          {x:"频率 / 周每采样间隔",y:"零相位响应",yMin:-0.18,yMax:1.18});
  return [["系数数量",2*n+1,"个"],["直流增益",gain(0),""],["0.3 处响应",gain(0.3),""]];
});

register("L17", ([pct,d],g)=>{
  function path(delay){
    const values=[1];
    for(let k=0;k<20;k++) values.push(values[k]-pct/100*values[Math.max(0,k-delay)]);
    return values;
  }
  const es=path(d), pairs=ys=>ys.map((y,i)=>[i,y]);
  g.lines([{label:"当前延迟",points:pairs(es),dots:true},
           {label:"立即反馈",points:pairs(path(0)),dash:true},
           {label:"目标",points:[[0,0],[20,0]],dash:true}],
          {x:"修正步数",y:"误差"});
  return [["第 3 步",es[3],""],["第 20 步",es[20],""],["最大绝对误差",Math.max(...es.map(Math.abs)),""]];
});

register("L18", ([capacity,rate],g)=>{
  const clamp=v=>Math.min(capacity,Math.max(0,v));
  const state=[[0,0]], display=[[0,0]];
  let tank=0,total=0;
  for(let i=1;i<=10;i++){
    const u=i<=6?rate:-4;
    tank=clamp(tank+u);
    total+=u;
    state.push([i,tank]);
    display.push([i,clamp(total)]);
  }
  g.lines([{label:"每步限容",points:state,dots:true},
           {label:"仅限制显示",points:display,dash:true},
           {label:"容量",points:[[0,capacity],[10,capacity]],dash:true}],
          {x:"步数",y:"水量 / L",yMin:0,yMax:capacity*1.1});
  return [["实际剩余",tank,"L"],["显示剩余",clamp(total),"L"],["多算水量",clamp(total)-tank,"L"]];
});

register("L19", ([a,b],g)=>{
  const ra=30+0.6*a, rb=20+0.6*b;
  g.bars(["宽松院系","严格院系","全校合计"],
         [{label:"A 组",values:[90,30,ra]},{label:"B 组",values:[80,20,rb]}],
         {x:"统计范围",y:"录取率 / %",yMin:0,yMax:100});
  return [["A 总录取率",ra,"%"],["B 总录取率",rb,"%"],["A − B",ra-rb,"百分点"]];
});

register("L20", ([a,pct],g)=>{
  const gain=(x,beta)=>x/(1+x*beta);
  const base=gain(a,0.1), error=g=>100*(g/base-1);
  const open=x=>error(gain(a*(1+x/100),0.1));
  const feedback=x=>error(gain(a,0.1*(1+x/100)));
  const curve=fn=>Array.from({length:61},(_,i)=>[i-30,fn(i-30)]);
  g.lines([{label:"开环增益偏差",points:curve(open)},
           {label:"反馈比例偏差",points:curve(feedback)},
           {label:"当前偏差",points:[[pct,open(pct)],[pct,feedback(pct)]],scatter:true}],
          {x:"单个元件偏差 / %",y:"输出相对变化 / %",yMin:-25,yMax:45});
  return [["标称闭环增益",base,"倍"],["改变开环增益",open(pct),"%"],["改变反馈比例",feedback(pct),"%"]];
});
