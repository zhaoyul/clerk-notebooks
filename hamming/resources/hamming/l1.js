register("L01", ([t, d, h], g) => {
  const growth = x => 2 ** (x / d);
  const left = x => 100 * 2 ** (-x / h);
  const curve = f => Array.from({length: t + 1}, (_, x) => [x, f(x)]);
  g.lines([
    {label:"旧知保留率", points:curve(left)},
    {label:"领域覆盖率", points:curve(x => left(x) / growth(x))}
  ], {x:"毕业后 / 年", y:"比例 / %", yMin:0, yMax:100});
  return [["知识总量",growth(t),"倍"], ["旧知保留",left(t),"%"], ["领域覆盖",left(t) / growth(t),"%"]];
});

register("L02", ([e, pulse], g) => {
  const incoming = 100 - e - pulse;
  const analog = Array.from({length:7}, (_, k) => [k, 100 - k * e - (k >= 3 ? pulse : 0)]);
  const digital = analog.map(([k]) => [k, k >= 3 && incoming < 50 ? 0 : 100]);
  g.lines([
    {label:"连续传递", points:analog, dots:true},
    {label:"再生输出", points:digital, dots:true},
    {label:"门限", points:[[0,50],[6,50]], dash:true},
    {label:"判决前", points:[[3,incoming]], scatter:true}
  ], {x:"站序", y:"脉冲电平", yMin:Math.min(0,analog[6][1]), yMax:110});
  return [["连续链终点",analog[6][1],""],["第 3 站输入",incoming,""],["再生链终点",digital[6][1],""]];
});

register("L03", ([h, n], g) => {
  const [mint, orange, blue] = g.colors;
  const text = (x,y,v,c="#dde9f6",s=16) =>
    `<text x="${x}" y="${y}" text-anchor="middle" font-size="${s}" fill="${c}">${v}</text>`;
  const u = h * h;
  let value = 0, delta = u;
  const table = Array.from({length:7}, (_, i) => {
    const row = [i, i*h, value, delta, 2*u];
    value += delta;
    delta += 2*u;
    return row;
  });
  const [, , y, d] = table[n];
  const xs = [36,105,185,270,357];
  let svg = ["n","x","y","Δy","Δ²y"].map((v,i) => text(xs[i],24,v,blue,17)).join("");
  table.forEach((row,i) => {
    const cy = 50 + i*34, active = i === n, next = i === n + 1;
    if(active || next) svg += `<rect x="8" y="${cy-21}" width="391" height="31" rx="6" fill="${active ? mint : orange}" fill-opacity=".13"/>`;
    row.forEach((v,j) => svg += text(xs[j],cy,v,active ? mint : next ? orange : "#dde9f6",17));
  });
  svg += `<path d="M415 16 V274" stroke="${blue}" opacity=".32"/>`;
  svg += text(555,49,"由第 " + n + " 步推进",mint);
  svg += text(555,98,"y  +  Δy",blue,18) + text(555,133,`${y} + ${d} = ${y + d}`,orange,22);
  svg += text(555,192,"Δy  +  Δ²y",blue,18) + text(555,227,`${d} + ${2*u} = ${d + 2*u}`,orange,22);
  g.custom(svg,["当前行","下一行"]);
  return [["平方值",y,""],["一阶差分",d,""],["下一行平方值",y+d,""]];
});

register("L04", ([k,m],g) => {
  const [mint, orange, blue] = g.colors;
  const targets = [1,2,3,3,5,6,7,7];
  const x = i => 117 + 48*i;
  const label = (x,y,v,c="#dde9f6",sz=16) =>
    `<text x="${x}" y="${y}" text-anchor="middle" font-size="${sz}" fill="${c}">${v}</text>`;
  const block = (x,y,v,c) =>
    `<rect x="${x-20}" y="${y-19}" width="40" height="38" rx="5" fill="${c}" fill-opacity=".12" stroke="${c}"/>` +
    label(x,y+6,v,c,18);
  let svg = label(46,24,"地址") + label(46,63,"插入前") + label(46,173,"插入后");
  for(let i=0; i<8+m; i++) svg += label(x(i),24,i);
  for(let i=0; i<8; i++) {
    const next = i < k ? i : i+m, c = i < k ? mint : orange;
    const v = "ABCDEFGH"[i];
    svg += block(x(i),57,v,c) + block(x(next),167,v,c);
    svg += `<path d="M${x(i)} 78 L${x(next)} 146" fill="none" stroke="${c}" opacity=".7" stroke-width="2"/>`;
  }
  for(let i=k; i<k+m; i++) svg += block(x(i),167,"+",blue);
  svg += label(46,233,"外部引用") + label(46,265,"地址");
  targets.forEach((v,i) => {
    const xp = 124 + i*75;
    svg += label(xp,233,"ABCDEFGH"[v]);
    svg += label(xp,265, v < k ? String(v) : `${v}→${v+m}`, v < k ? mint : orange,17);
  });
  g.custom(svg,["保留原址","地址移动","新单元"]);
  return [["移动单元",8-k,"个"],["改写引用",targets.filter(t=>t>=k).length,"处"],["H 的新地址",7+m,""]];
});

register("L05", ([pct,t,c],g) => {
  const avg = p => 60 + c + (t - 60) * p/100;
  const a = avg(pct);
  g.lines([
    {label:"在线检查",points:[[0,avg(0)],[90,avg(90)]]},
    {label:"整轮结束再查",points:[[0,60],[90,60]],dash:true},
    {label:"当前参数",points:[[pct,a]],scatter:true}
  ],{x:"无效运行 / %",y:"每轮用时 / 分",yMin:0,yMax:85});
  return [["平均用时",a,"分"],["每轮节省",60-a,"分"],["有效产出",60/a,"倍"]];
});

register("L06", ([x,y,z],g) => {
  const [mint, orange, blue] = g.colors;
  const origin = [x,y,z];
  // Only full four-cell lines count. Positive first nonzero components avoid duplicates.
  const rays = new Set();
  let n = 0;
  for(let a=-1;a<=1;a++) for(let b=-1;b<=1;b++) for(let c=-1;c<=1;c++) {
    if((a||b||c)<=0) continue;
    const dir=[a,b,c], cells=[];
    for(let t=-3;t<=3;t++){
      const point = origin.map((v,i)=>v+t*dir[i]);
      if(point.every(v=>v>=1 && v<=4)) cells.push(point.join(","));
    }
    if(cells.length===4){
      n++;
      cells.forEach(p=>rays.add(p));
    }
  }
  let svg="";
  for(let layer=1; layer<=4; layer++){
    const left = 10 + 173*(layer-1), col = layer === z ? orange : "#dde9f6";
    svg += `<text x="${left+78}" y="42" text-anchor="middle" font-size="17" fill="${col}">第 ${layer} 层</text>`;
    svg += `<rect x="${left}" y="67" width="156" height="156" rx="10" fill="none" stroke="${col}" stroke-opacity=".45"/>`;
    for(let row=1; row<=4; row++) for(let i=1; i<=4; i++){
      const coord = [i,row,layer].join(",");
      const match = origin.join(",") === coord, lit = rays.has(coord);
      const cx = left+21+(i-1)*38, cy = 88+(row-1)*38;
      svg += `<circle cx="${cx}" cy="${cy}" r="${match ? 13 : lit ? 10 : 5}" fill="${match ? orange : lit ? mint : blue}" opacity="${lit ? 1 : .35}"/>`;
      if(match) svg += `<circle cx="${cx}" cy="${cy}" r="6" fill="#132336"/>`;
    }
  }
  svg += `<text x="348" y="266" text-anchor="middle" font-size="17" fill="#dde9f6">(${x}, ${y}, ${z})　·　3 条轴线 + ${n-3} 条斜线</text>`;
  g.custom(svg,["与所选格共线","当前格"]);
  return [["经过此格",n,"条"],["其中斜线",n-3,"条"],["共线邻格",rays.size-1,"个"]];
});

register("L07", ([u,h],g) => {
  const [mint,orange,blue] = g.colors;
  const radA = Math.atan2(h,10+u), radC = Math.atan2(h,10-u);
  const a = radA * 180/Math.PI, c = radC * 180/Math.PI;
  const x = 350 + 12*u, y = 234 - 12*h;
  // Compare ABC against CBA with equal units on the two axes.
  const txt=(x,y,v,col="#dde9f6",s=17)=>
    `<text x="${x}" y="${y}" text-anchor="middle" font-size="${s}" fill="${col}">${v}</text>`;
  let svg=`
    <path d="M350 24V245" stroke="${blue}" stroke-dasharray="5 5" opacity=".65"/>
    <path d="M230 234 L${x} ${y} L470 234 Z" fill="${blue}" fill-opacity=".09" stroke="#dde9f6" stroke-width="2"/>
    <path d="M263 234 A33 33 0 0 0 ${230+33*Math.cos(radA)} ${234-33*Math.sin(radA)}" stroke="${mint}" fill="none" stroke-width="4"/>
    <path d="M437 234 A33 33 0 0 1 ${470-33*Math.cos(radC)} ${234-33*Math.sin(radC)}" stroke="${orange}" fill="none" stroke-width="4"/>
    <circle cx="${x}" cy="${y}" r="5" fill="${blue}"/>
    <circle cx="230" cy="234" r="5" fill="${mint}"/>
    <circle cx="470" cy="234" r="5" fill="${orange}"/>`;
  svg += txt(230,259,"A",mint) + txt(470,259,"C",orange) + txt(x, y-13, "B") + txt(350,259,"0");
  svg += txt(100,107,"∠A",mint) + txt(100,145,a.toFixed(2)+"°",mint,24);
  svg += txt(600,107,"∠C",orange) + txt(600,145,c.toFixed(2)+"°",orange,24);
  svg += txt(100,180,"AB = "+Math.hypot(h,10+u).toFixed(2));
  svg += txt(600,180,"CB = "+Math.hypot(h,10-u).toFixed(2));
  g.custom(svg,["底角 A","底角 C","底边中垂线"]);
  return [["底角 A",a,"°"],["底角 C",c,"°"],["角差",Math.abs(a-c),"°"]];
});

register("L08", ([correct,errors,penalty],g) => {
  const review=100-correct-errors, cost = w => review + errors*w;
  g.lines([
    {label:"人机协作",points:[[1,cost(1)],[60,cost(60)]]},
    {label:"全部人工",points:[[1,100],[60,100]],dash:true},
    {label:"当前取值",points:[[penalty,cost(penalty)]],scatter:true}
  ],{x:"误放代价 / 次",y:"总代价",yMin:0,yMax:Math.max(120, cost(60)*1.08)});
  return [["人工复核",review,"份"],["协作总代价",cost(penalty),"单位"],["节省代价",100-cost(penalty),"单位"]];
});

register("L09", ([n,pct],g) => {
  const r = 1-pct/100, inner = 100*r**n;
  const dist = dim => Array.from({length:201}, (_,i) => [i/200,100*(i/200)**dim]);
  g.lines([
    {label:n+" 维球",points:dist(n)},
    {label:"二维圆盘",points:dist(2),dash:true},
    {label:"内球边界",points:[[r,inner]],scatter:true}
  ],{x:"距球心的距离 r",y:"累积体积 / %",xMin:0,xMax:1,yMin:0,yMax:100});
  return [["内球占比",inner,"%"],["外壳占比",100-inner,"%"],["等分半径",0.5**(1/n),""]];
});

register("L10", ([k,mode],g) => {
  const [mint, orange, blue] = g.colors;
  const msg="0101101110", words = ["0",mode ? "1" : "10","110","111"];
  const ways=[1], samples=[[""]];
  for(let i=1;i<=k;i++){
    let n=0;
    const paths=[];
    words.forEach((w,j)=>{
      if(msg.slice(0,i).endsWith(w)){
        n += ways[i-w.length];
        samples[i-w.length].forEach(s => paths.push(s+"ABCD"[j]));
      }
    });
    ways.push(n);
    samples.push(paths);
  }
  const txt = (x,y,v,c="#dde9f6",s=16)=>
    `<text x="${x}" y="${y}" text-anchor="middle" font-size="${s}" fill="${c}">${v}</text>`;
  let svg=words.map((w,i)=>txt(127+i*146,30,"ABCD"[i]+" = "+w,blue,18)).join("");
  svg += txt(58,82,"位次") + txt(58,121,"比特") + txt(58,164,"切分数");
  for(let i=1;i<=10;i++){
    const x = 84+56*i, col = i > k ? "#8898ac" : ways[i]>1 ? orange : mint;
    svg += txt(x,82,i,col);
    svg += `<rect x="${x-21}" y="94" width="42" height="38" rx="5" stroke="${col}" fill="${col}" fill-opacity="${i===k ? .25 : .06}"/>`;
    svg += txt(x,121,msg[i-1],col,21) + txt(x,164,i<=k ? ways[i] : "·",col,18);
  }
  svg += `<path d="M35 189H665" stroke="${blue}" opacity=".32"/>`;
  if(!ways[k]){
    svg += txt(350,234,"末尾仍缺少比特, 等待下一位",mint,18);
  } else {
    const examples=samples[k].slice(0,2);
    examples.forEach((s,j)=>{
      const bits=Array.from(s, v=>words["ABCD".indexOf(v)]).join(" | ");
      svg += txt(350,226+j*35,s + "　→　" + bits,j ? orange : mint,17);
    });
    if(ways[k]>2) svg += txt(607,212,"仅列两种",blue,15);
  }
  g.custom(svg,["已接收","多种切分","码表"]);
  return [["已接收",k,"bit"],["完整切分",ways[k],"种"],["至今最多",Math.max(...ways),"种"]];
});
