// Original pixel tiles for Forge. Run from repository root with Node 18+.
// All coordinates are discrete texels. No interpolation, filters or runtime generator.
const {deflateSync}=require('node:zlib'), fs=require('node:fs');
const dir='src/main/resources/assets/tribesofmca/textures/block/';
function word(x){const b=Buffer.alloc(4);b.writeUInt32BE(x>>>0);return b}
function chunk(name,data){
 const payload=Buffer.concat([Buffer.from(name),data]); let crc=-1;
 for(const byte of payload){crc^=byte;for(let i=0;i<8;i++)crc=(crc>>>1)^((crc&1)?0xedb88320:0)}
 return Buffer.concat([word(data.length),payload,word(~crc)])
}
const clamp=v=>Math.max(0,Math.min(255,Math.round(v)));
const rgb=(c,l=0)=>[clamp((c>>16)+l),clamp(((c>>8)&255)+l),clamp((c&255)+l),255];
const mod=(i,n=16)=>(i%n+n)%n;
function noise(x,y,s=0){
 let v=Math.imul(mod(x)+19*mod(y)+337*s,0x45d9f3b);
 v=Math.imul(v^(v>>>16),0x45d9f3b);return (v^(v>>>16))>>>0
}
const grain=(x,y,s=0)=>noise(x,y,s)%5-2;
const cluster=(x,y,s=0)=>grain(mod(x)>>1,mod(y)>>1,s)*3+grain(x,y,s)*2;
const tile=(name,fn)=>{
 const data=[];
 for(let y=0;y<16;y++){
  data.push(0);
  for(let x=0;x<16;x++)data.push(...fn(x,y))
 }
 const ihdr=Buffer.from([0,0,0,16,0,0,0,16,8,6,0,0,0]);
 fs.writeFileSync(dir+name+'.png',Buffer.concat([Buffer.from('89504e470d0a1a0a','hex'),
  chunk('IHDR',ihdr),chunk('IDAT',deflateSync(Buffer.from(data))),chunk('IEND',Buffer.alloc(0))]));
};
const cut=(n,starts)=>{const j=starts.findLastIndex(a=>n>=a);return [n-starts[j],(starts[j+1]??16)-n-1,j]};
// Broken courses, a one-pixel mortar joint and occasional chips. Adjacent
// blocks continue the same course. Broad highlights stay inside each stone.
function masonry(name,color,rows,starts,shift,contrast){
 tile(name,(x,y)=>{
  const [v,end,row]=cut(y,rows),[u,right,id]=cut(mod(x+shift[row]),starts[row]);
  const chip=(u===1||right===0)&&(v===1||end===0)&&noise(id,row,5)%3===1;
  const level=(!u||!v||chip)?-contrast+grain(x,y)*3:
   grain(id,row,12)*5+cluster(x,y)+(v===1?14:end===0?-10:u===1?8:right===0?-6:0);
  return rgb(color,level)
 })
}
masonry('pirate_fort_stone',0x888477,[0,5,11],[[0,7],[0,6,12],[0,9]],[1,4,6],38);
masonry('norse_stone_foundation',0x656974,[0,6,11],[[0,6,11],[0,9],[0,7]],[3,6,0],34);
masonry('limestone_bricks',0xd4cbb1,[0,5,10],[[0,9],[0,7],[0,8]],[0,3,6],32);
masonry('pirate_colonial_brick',0xae5940,[0,4,8,12],[[0,8],[0,7],[0,9],[0,8]],[1,5,0,4],32);
masonry('adobe_bricks',0xa34f2e,[0,5,10],[[0,8],[0,6,11],[0,9]],[2,4,6],30);
function plaster(name,color,seed,wear=1){
 tile(name,(x,y)=>{
  const patch=grain(mod(x+1)>>2,mod(y+2)>>2,seed);
  const pock=noise(x,y,seed)%32;
  return rgb(color,patch*2+cluster(x,y,seed)*.7+wear*(pock===0?-14:pock===1?9:0))
 })
}
plaster('adobe_block',0xb66739,3,1.2);
plaster('adobe_plaster',0xdcc49b,4);
plaster('limestone_block',0xd6cdb6,8);
plaster('white_stucco',0xede6d5,9,.6);
plaster('ochre_stucco',0xd7a151,12);
plaster('red_stucco',0xa04032,14);
plaster('pirate_white_plaster',0xf0e9d8,10,.65);
plaster('pirate_weathered_plaster',0xd9c7a9,15,1.65);
tile('weathered_limestone',(x,y)=>{
 const m=grain((x+1)>>1,y>>1,33)+grain(x>>2,(y+1)>>2,6);
 return rgb(m>=3?0x9f9b70:m===2?0xbeb696:0xd1c9b0,cluster(x,y,3))
});
// Hue stays warm in the wood shadows. Grain runs along, never across, a beam.
function wood(name,c,vertical,seams,seed,bolts=false){
 tile(name,(x,y)=>{
  const [u,v]=vertical?[y,x]:[x,y];
  const [d,,i]=cut(v,seams.length?seams:[0]);
  const knot=mod(u-(4+7*i+seed)),dy=d-2;
  if(bolts&&d===2&&(u===1||u===13))return rgb(0x463b32);
  let l=grain(u>>2,v,seed)*4+grain(u,v,3)*2+grain(i,1,seed)*3;
  if(seams.length&&d===0)l=-31+grain(u>>1,v,seed)*3;
  else if(d===1)l+=9;
  else if(dy===0&&(knot<2))l-=22;
  else if(dy===1&&knot<3)l+=9;
  return rgb(c,l)
 })
}
wood('norse_vertical_planks',0x543923,true,[0,5,11],2);
wood('norse_timber',0x503523,false,[],5);
wood('wooden_roof_beam',0x664429,false,[],8);
wood('bent_wood',0x82542f,false,[],3);
wood('palm_wood',0x765131,false,[0,8],6);
wood('pirate_dock_planks',0x896240,false,[0,4,8,12],2,true);
wood('pirate_weathered_wood',0x805738,false,[0,5,11],8);
tile('norse_timber_end',(x,y)=>{
 const u=Math.abs(x-7),v=Math.abs(y-8),r=Math.max(u,v)+Math.floor(Math.min(u,v)/4);
 return rgb(0x835b39,grain(x,y)*3+(r%3===0?-22:r%3===1?6:-3)-(y===7&&x>10||x===5&&y<3?27:0))
});
for(const [name,c,seed] of [['bark_aged',0x51453c,1],['palisade_bark',0x5b4939,9],['palisade_tip',0xb18a55,11],['bark_sheathing',0x605043,12],['bark_lashing',0x5c4c40,12]]){
 tile(name,(x,y)=>{
  if(name==='bark_lashing'&&(y===5||y===6||y===7))return rgb(0xb3986b,(x+y)%3===0?-18:y===5?14:-3);
  const u=mod(x+(grain(x>>2,y>>2,seed)===2?1:0)+seed);
  return rgb(c,grain(u,y>>2,seed)*7+grain(x,y,seed)*2+grain(x,0,seed)*4-(name==='bark_sheathing'&&y%8===0?18:0))
 })
}
function weave(name,c,step,depth){
 tile(name,(x,y)=>{
  const a=x%step,b=y%step,over=((x/step|0)+(y/step|0))%2;
  const [across,along]=over?[a,b]:[b,a];
  return rgb(c,grain(x,y)*3+(across===0?-depth:across===1?depth*.7:along===step-1?-9:2)+(over?5:-6))
 })
}
weave('woven_panel',0xb59160,4,34);
weave('woven_wooden_wall',0x91693f,4,29);
weave('woven_bark',0x6c3823,4,28);
weave('decorative_mat',0xb7794b,4,36);
weave('market_awning',0xddc396,4,14);
for(const [name,c] of [['fiber_lashing',0xcdb887],['pirate_rope',0xb79762]])
 tile(name,(x,y)=>rgb(c,[-29,5,23,1][(x+y)%4]+grain(x,y)*3));
// Stagger the shadows instead of drawing an unbroken dark line at each edge.
for(const [name,c] of [['pirate_clay_tile',0xb45b3d],['pirate_clay_tile_weathered',0x93503b]]){
 tile(name,(x,y)=>{
  const u=x%4,v=mod(y+[0,1,1,0][u],8);
  return rgb(c,[-19,14,6,-6][u]+(v===0?-30:v===7?12:v===1?-12:0)+grain(x,y)*3+grain(x>>2,v>>2)*3)
 })
}
tile('norse_wooden_shingle',(x,y)=>{
 const row=y>>3,u=mod(x+row*2,4),v=y%8;
 return rgb(0x503624,grain(x,row)*4+grain(x,y)*2+(u===0?-20:u===1?7:0)+(v===0?-24:v===7?12:v===1?-8:0))
});
tile('norse_hay',(x,y)=>rgb(0xb3943d,grain(x,y>>2)*8+grain(x,y)*4));
const grass=(x,y)=>rgb(0x567137,cluster(x,y,13)+grain(x>>1,y>>1,10)*6);
tile('norse_turf_top',grass);
tile('norse_turf_side',(x,y)=>{
 const depth=6+grain(x,2);
 return y<depth?grass(x,y):rgb(0x65442f,cluster(x,y,7)+(y===depth?-18:0))
});
function straw(x,y){
 const end=mod(y+grain(x,1),8);
 return rgb(0xc7a165,grain(x,y>>2,2)*6+grain(x,y)*3+(end===0?-18:end===7?12:0))
}
tile('thatch',straw);
tile('thatch_top',(x,y)=>rgb(0xcca96c,grain(x>>1,y)*6+grain(x,y)*3+grain(x>>2,y>>2)*4));
tile('thatch_fringe',(x,y)=>y<8+[4,7,5,3,4,6,8,5,4,2,6,5,7,3,5,4][x]?straw(x,y):[0,0,0,0]);
tile('clay_jar',(x,y)=>rgb(0xa35333,grain(x,y)*3+(y===2?19:y===3?-20:y>12?-11:0)+(x===4?8:0)));
tile('carved_limestone',(x,y)=>{
 const groove=(x,y)=>x>=1&&x<=14&&y>=1&&y<=14&&
  (x===1||y===14||x===14||y===1&&x>=4||x===4&&y<=11||y===11&&x>=4&&x<=11||x===11&&y>=4&&y<=11||y===4&&x>=7&&x<=11||x===7&&y>=4&&y<=8||y===8&&x>=7&&x<=8);
 return rgb(0xded1b5,cluster(x,y)+(groove(x,y)?-48:groove(x,y-1)?19:0))
});
tile('hausa_frieze',(x,y)=>{
 const u=x%4,arch=y>=5&&y<11&&u!==0&&(u===2||y>5);
 return rgb(arch?0xdba36b:0xb76c43,grain(x,y)*3+([3,12].includes(y)?19:[4,13].includes(y)?-22:u===1&&arch?10:0))
});
tile('maya_frieze',(x,y)=>{
 const d=Math.max(Math.abs((x%8)-3.5),Math.abs(y-7.5));
 const c=d<1.6?0x3b8086:d<2.6||y===2||y===13?0xe0c79c:0xa74837;
 return rgb(c,grain(x,y)*3+(y===3||y===11?-18:0))
});
tile('painted_clay',(x,y)=>rgb(mod(x+y,4)<2&&y>=6&&y<=9?0xecd5a9:0xa35837,cluster(x,y)));
tile('pirate_awning',(x,y)=>rgb(0xa6322c,grain(x,y)*3+[-16,1,7,12,10,6,0,-5][x%8]+(y===14?12:0)));
tile('hanging_fabric',(x,y)=>{
 const u=Math.abs(x-7.5)+Math.abs(y-8.5);
 return rgb(y===3||y===13||u<3?0xe2b77c:0x9c352d,grain(x,y)*3+[-14,-4,6,8,3,0,-3,-7][x%8])
});
tile('pirate_crate',(x,y)=>{
 const d=Math.min(x,15-x,y,15-y);
 if((x===1||x===14)&&(y===1||y===14))return rgb(0x433634);
 return rgb(d<2||Math.abs(x-y)<2?0xa27445:0x6c4726,grain(x,y)*4+(d===0||x-y===2?-19:y%4===0?-9:0))
});
tile('norse_shield',(x,y)=>{
 const r=Math.hypot(x-7.5,y-7.5),light=x+y<15?12:-12;
 if(r<2.4)return rgb(0xa6a6a0,light*2);
 if(r<3.1||r>7.3)return rgb(0x493831,grain(x,y)*3);
 if(r>6)return rgb(0x858685,light+(x===7||y===7?34:0));
 return rgb((x<8)===(y<8)?0xaa4034:0xdcc696,grain(x,y)*3+(x%4===1?-20:0))
});
tile('pirate_chart',(x,y)=>{
 const coast=[7,6,6,7,5,4,4,3,3,4,5,4,3,3,4,6][y];
 const mark=Math.abs(x-11)===Math.abs(y-10)&&Math.abs(x-11)<=1;
 const path=[[6,6],[7,6],[8,7],[9,8],[10,8]].some(([u,v])=>u===x&&v===y);
 return rgb(mark?0x9c3524:path?0x644027:x<coast?0x89a09a:x===coast?0x93815e:0xe4c699,grain(x,y)*3)
});
tile('pirate_bottles',(x,y)=>{
 if([0,7,14,15].includes(y)||x===0||x===15)return rgb(0x785133,grain(x,y)*5-(y===15?20:0));
 const u=(x+2)%5,v=y%7,c=[0x41704d,0xad7036,0x34607b,0x91432d][((x+2)/5|0)+(y>>3)];
 if(u===2&&v===1)return rgb(0xb88853);
 if((v>=4&&u>=1&&u<=3)||u===2&&v<=3)return rgb(c,v===6?-19:u===1?45:u===3?-17:0);
 return rgb(0x402c22,grain(x,y)*2)
});
tile('norse_provisions',(x,y)=>{
 const u=x%5,v=(y+(x/5|0))%8;
 if(!u||!v||v===1&&u!==2)return rgb(0x442c1f,grain(x,y)*2);
 return rgb(v===2?0xd4ab6b:x<5?0x9d4c34:x<10?0xb37d48:0x98715a,grain(x,y)*3+(u===1?14:u===4?-22:0))
});

masonry('pirate_fort_stone_alt',0x868272,[0,5,11],[[0,9],[0,7],[0,6,11]],[5,1,3],38);
masonry('norse_stone_foundation_alt',0x646872,[0,6,11],[[0,9],[0,5,10],[0,8]],[0,2,5],34);
masonry('limestone_bricks_alt',0xd1c8ae,[0,5,10],[[0,7],[0,9],[0,6]],[4,0,3],32);
plaster('adobe_block_alt',0xb76a3c,9,1.2);
plaster('pirate_white_plaster_alt',0xede6d6,5,1);
wood('norse_vertical_planks_alt',0x573b25,true,[0,5,11],10);
wood('pirate_weathered_wood_alt',0x835937,false,[0,5,11],13);
