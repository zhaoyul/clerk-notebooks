register("L21", ([L,d,k],g)=>{
  const count=Math.ceil(L/d)-1, loss=k/100, total=0.2*L+count*loss;
  const path=[[0,0]];
  for(let i=1;i<=count;i++){
    const x=i*d;
    path.push([x,0.2*x+(i-1)*loss],[x,0.2*x+i*loss]);
  }
  path.push([L,total]);
  g.lines([{label:"光纤与接头",points:path},
           {label:"损耗预算",points:[[0,20],[L,20]],dash:true},
           {label:"仅光纤",points:[[0,0],[L,0.2*L]],dash:true}],
          {x:"距离 / km",y:"损耗 / dB",xMin:0,xMax:L,yMin:0,yMax:Math.max(23,1.08*total)});
  return [["内部接头",count,"个"],["总损耗",total,"dB"],["余量",20-total,"dB"]];
});

register("L22", ([v,r,n],g)=>{
  const [c,o]=g.colors, h=(r-1)/n, x=i=>68+i*588/n, y=t=>232-188/t;
  let area=0, graph=`<g stroke="#496077" fill="none"><path d="M68 23 V232 H670"/></g>`;
  for(let i=0;i<n;i++){
    const t=1+i*h;
    area+=h/t;
    graph+=`<rect x="${x(i)}" y="${y(t)}" width="${588/n}" height="${232-y(t)}" stroke="${c}" fill="${c}" fill-opacity="0.18"/>`;
  }
  const curve=Array.from({length:161},(_,i)=>[x(n*i/160),y(1+(r-1)*i/160)].join(","));
  graph+=`<polyline points="${curve.join(" ")}" fill="none" stroke="${o}" stroke-width="3"/>
    <g fill="#dde9f6" font-size="16"><text x="18" y="19">1/V (L⁻¹)</text>
    <text x="58" y="50" text-anchor="end">${+(1/v).toFixed(3)}</text>
    <text x="68" y="258" text-anchor="middle">${v}</text>
    <text x="656" y="258" text-anchor="middle">${v*r}</text>
    <text x="362" y="270" text-anchor="middle">体积 V / L</text>
    <text x="660" y="30" text-anchor="end">ΔV = ${+((r-1)*v/n).toFixed(3)} L</text></g>`;
  g.custom(graph,["左端矩形","1/V 曲线"]);
  return [["积分真值",Math.log(r),""],["矩形总面积",area,""],["高估量",area-Math.log(r),""]];
});

register("L23", ([theta,r],g)=>{
  const [c,o]=g.colors, rad=Math.PI/180, cx=196, cy=149, a=119, tilt=0.36;
  const pt=(lon,lat)=>[cx+a*Math.cos(lat*rad)*Math.sin(lon*rad),
                      cy-a*Math.sin(lat*rad)*Math.cos(tilt)+a*Math.cos(lat*rad)*Math.cos(lon*rad)*Math.sin(tilt)];
  const arc=f=>Array.from({length:51},(_,i)=>f(i/50).join(",")).join(" ");
  const left=arc(t=>pt(-theta/2,90*(1-t))), right=arc(t=>pt(theta/2,90*t));
  const bottom=arc(t=>pt((t-0.5)*theta,0)), A=pt(-theta/2,0), B=pt(theta/2,0);
  const svg=`<circle cx="${cx}" cy="${cy}" r="${a}" fill="#153452" stroke="#54738f" stroke-width="1.6"/>
    <ellipse cx="${cx}" cy="${cy}" rx="${a}" ry="${a*Math.sin(tilt)}" fill="none" stroke="#7892aa" stroke-dasharray="4 5"/>
    <polyline points="${arc(t=>pt(t*180-90,0))}" fill="none" stroke="#7892aa"/>
    <polygon points="${left} ${bottom} ${right}" stroke="${c}" stroke-width="2.5" fill="${c}" fill-opacity="0.22"/>
    <polyline points="${bottom}" fill="none" stroke="${o}" stroke-width="4"/>
    ${[pt(0,90),A,B].map(([x,y])=>`<circle cx="${x}" cy="${y}" r="4.5" fill="white"/>`).join("")}
    <g fill="#dde9f6" font-size="17">
      <text x="196" y="22" text-anchor="middle">N</text>
      <text x="${A[0]-9}" y="${A[1]+24}" text-anchor="end">A</text>
      <text x="${B[0]+9}" y="${B[1]+24}">B</text>
      <text x="383" y="74" fill="${c}">北极角 N</text><text x="590" y="74">${theta}°</text>
      <text x="383" y="119">赤道角 A, B</text><text x="590" y="119">各 90°</text>
      <path d="M383 147H645" stroke="#55728c"/>
      <text x="383" y="185" fill="${o}">赤道弧长 AB</text><text x="590" y="185">${(r*theta*rad).toFixed(2)}</text>
      <text x="383" y="230">球半径 R</text><text x="590" y="230">${r}</text>
    </g>`;
  g.custom(svg,["大圆三角形","赤道短弧"]);
  return [["内角和",180+theta,"°"],["占北半球",100*theta/360,"%"],["面积",r*r*theta*rad,"平方单位"]];
});

register("L24", ([deg,vis],g)=>{
  const p=t=>50+0.5*vis*Math.cos(t*Math.PI/180);
  const curve=f=>Array.from({length:181},(_,i)=>[2*i,f(2*i)]);
  const a=p(deg);
  g.lines([{label:"出口 A",points:curve(p)},
           {label:"出口 B",points:curve(t=>100-p(t)),dash:true},
           {label:"指定相位",points:[[deg,0],[deg,100]],dash:true}],
          {x:"相位差 / °",y:"概率 / %",xMin:0,xMax:360,yMin:0,yMax:100});
  return [["出口 A",a,"%"],["出口 B",100-a,"%"],["A 减 B",2*a-100,"百分点"]];
});

register("L25", ([m,k,n],g)=>{
  const fresh=i=>100*Math.pow(1-1/m,i-1), hit=i=>100*(1-Math.pow(1-k/m,i));
  const points=f=>Array.from({length:n},(_,i)=>[i+1,f(i+1)]);
  g.lines([{label:"当次为新卡",points:points(fresh),dots:n<9},
           {label:"累计达标",points:points(hit),dots:n<9}],
          {x:"抽取次数",y:"概率 / %",xMin:0,xMax:Math.max(n,2),yMin:0,yMax:100});
  return [["当次见新",fresh(n),"%"],["已达标概率",hit(n),"%"],["不同卡数期望",m*(1-(1-1/m)**n),"张"]];
});
register("L26", ([atm,top,extra],g)=>{
  const [c,o]=g.colors, base=(atm-top)/9.81, gain=extra/9.81, height=base+gain;
  const y=h=>233-h*7.2;
  let svg="";
  for(let h=0;h<=25;h+=5){
    svg+=`<path d="M65 ${y(h)}H666" stroke="#496077" stroke-dasharray="3 6"/>
          <text x="57" y="${y(h)+5}" fill="#a5bcd1" font-size="15" text-anchor="end">${h} m</text>`;
  }
  for(const [x,h,p] of [[214,base,atm],[501,height,atm+extra]]){
    svg+=`<rect x="${x-52}" y="${y(base)}" width="104" height="${base*7.2}" fill="${c}" fill-opacity="0.7"/>
      <rect x="${x-52}" y="${y(h)}" width="104" height="${(h-base)*7.2}" fill="${o}" fill-opacity="0.83"/>
      <path d="M${x-52} 30 V233 h104 V30" fill="none" stroke="#a2bed7" stroke-width="2"/>
      <path d="M${x-52} ${y(h)}h104" stroke="#e7f7ff" stroke-width="2.5"/>
      <g fill="#dde9f6" font-size="17" text-anchor="middle">
        <text x="${x}" y="${y(h)-9}">${h.toFixed(2)} m</text>
        <text x="${x}" y="263">${x===214?"大气":"可加压"} · ${p} kPa</text>
      </g>`;
  }
  svg+=`<text x="355" y="21" fill="#dde9f6" font-size="16" text-anchor="middle">柱顶绝对压力均为 ${top} kPa</text>`;
  g.custom(svg,["原有压差支撑","附加压力支撑"]);
  return [["开放液面",base,"m"],["增加高度",gain,"m"],["当前高度",height,"m"]];
});

register("L27", ([stock,qty,delay],g)=>{
  const ledger=d=>Array.from({length:11},(_,t)=>[t,stock-6*t+(t>=3+d?qty:0)]);
  const observed=ledger(delay), values=observed.map(p=>p[1]);
  g.lines([{label:"实际库存",points:ledger(0),dots:true},
           {label:"账面库存",points:observed,dots:true,dash:true},
           {label:"零库存",points:[[0,0],[10,0]],dash:true}],
          {x:"日结序号",y:"库存 / 件",yMin:Math.min(-6,Math.min(...values)-5),xMin:0,xMax:10});
  return [["账面最低值",Math.min(...values),"件"],["负库存天数",values.filter(v=>v<0).length,"天"],["期末库存",values[10],"件"]];
});

register("L28", ([pct,n],g)=>{
  const [c,o,b]=g.colors, factor=1+pct/100, radius=factor**n;
  const scale=119/Math.max(1,radius), cx=203, cy=145;
  const points=Array.from({length:n*128+1},(_,i)=>{
    const t=i/128, r=scale*factor**t;
    return [cx+r*Math.cos(t*2*Math.PI),cy+r*Math.sin(t*2*Math.PI)].map(x=>x.toFixed(2)).join(",");
  }).join(" ");
  const x0=cx+scale, x1=cx+scale*radius;
  const svg=`<path d="M54 145H352 M203 10V280" stroke="#526e8b"/>
    <circle cx="203" cy="145" r="${scale}" stroke="${c}" stroke-width="3" fill="none"/>
    <polyline points="${points}" stroke="${o}" stroke-width="2" fill="none" stroke-linejoin="round"/>
    <path d="M${x0} 145H${x1}" stroke="${b}" stroke-width="4"/>
    <circle cx="${x0}" cy="145" r="6" fill="${c}"/>
    <circle cx="${x1}" cy="145" r="4" fill="${o}"/>
    <g fill="#dde9f6" font-size="17">
      <text x="356" y="150">x</text><text x="214" y="20">y</text>
      <text x="416" y="59">正半轴上的半径</text>
      <text x="416" y="104" fill="${c}">起点</text><text x="627" y="104" text-anchor="end">1.000</text>
      <text x="416" y="143" fill="${o}">第 ${n} 圈</text><text x="627" y="143" text-anchor="end">${radius.toFixed(3)}</text>
      <path d="M416 165H627" stroke="#506780"/>
      <text x="416" y="202" fill="${b}">闭合误差</text><text x="627" y="202" text-anchor="end">${Math.abs(radius-1).toFixed(3)}</text>
      <text x="416" y="249" fill="#a6bece">单圈倍率 ${factor.toFixed(2)}</text>
    </g>`;
  g.custom(svg,["单位圆","模拟轨迹","闭合误差"]);
  return [["终点半径",radius,""],["闭合误差",Math.abs(radius-1),""],["总漂移",(radius-1)*100,"%"]];
});

register("L29", ([pct,b],g)=>{
  const w=pct/100, s1=20*w+90*(1-w), s2=80*w+b*(1-w);
  g.bars(["行数分","验收分","综合分"],[{label:"精简方案",values:[20,90,s1]},
         {label:"扩写方案",values:[80,b,s2]}],{x:"评分项",y:"分数",yMin:0,yMax:100});
  return [["精简方案",s1,"分"],["扩写方案",s2,"分"],["平分权重",100*(90-b)/(150-b),"%"]];
});

register("L30", ([pct,n],g)=>{
  const mu=pct/50-1, rms=i=>Math.sqrt(i*(1-mu*mu)+(mu*i)**2);
  const steps=f=>Array.from({length:n+1},(_,i)=>[i,f(i)]);
  g.lines([{label:"平均位移",points:steps(i=>i*mu)},
           {label:"均方根距离",points:steps(rms)},
           {label:"无偏基线",points:steps(Math.sqrt),dash:true}],
          {x:"步数",y:"步长单位",xMin:0,xMax:n,yMin:0});
  return [["平均位移",n*mu,""],["均方根距离",rms(n),""],["无偏基线",Math.sqrt(n),""]];
});
