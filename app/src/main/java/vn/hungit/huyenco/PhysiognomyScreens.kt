package vn.hungit.huyenco

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.clickable
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private enum class AtlasTab(val title:String){ FACE("Khuôn mặt"), PALM("Bàn tay"), MOLE("Nốt ruồi"), INDEX("Tra cứu") }

@Composable internal fun PhysiognomyScreen(openSource:(Int)->Unit){
    Header("Nhân tướng học","Sách Coi Tướng · Huyền Mặc Đạo Nhân")
    var tabName by rememberSaveable{mutableStateOf(AtlasTab.FACE.name)}
    val tab=AtlasTab.valueOf(tabName)
    Row(horizontalArrangement=Arrangement.spacedBy(6.dp),modifier=Modifier.fillMaxWidth()){
        AtlasTab.entries.take(2).forEach{t->
            FilterChip(tab==t,{tabName=t.name},{Text(t.title)},modifier=Modifier.weight(1f))
        }
    }
    Row(horizontalArrangement=Arrangement.spacedBy(6.dp),modifier=Modifier.fillMaxWidth()){
        AtlasTab.entries.drop(2).forEach{t->
            FilterChip(tab==t,{tabName=t.name},{Text(t.title)},modifier=Modifier.weight(1f))
        }
    }
    when(tab){
        AtlasTab.FACE->FaceAtlas(openSource)
        AtlasTab.PALM->PalmAtlas(openSource)
        AtlasTab.MOLE->MoleAtlas(openSource)
        AtlasTab.INDEX->TopicIndex(openSource)
    }
    Text("Sơ đồ định vị do ứng dụng minh họa. Luận tướng là quan niệm cổ truyền, không phải phương pháp xác định nhân cách, sức khỏe hoặc vận mệnh bằng ngoại hình.",fontSize=12.sp,color=Muted)
}
@Composable private fun FaceAtlas(openSource:(Int)->Unit){
    var kindName by rememberSaveable{mutableStateOf(PhysiognomyCatalog.MapKind.PALACES.name)}
    var selectedId by rememberSaveable{mutableStateOf("mang")}
    val kind=PhysiognomyCatalog.MapKind.valueOf(kindName)
    val points=PhysiognomyCatalog.points(kind)
    val selected=points.firstOrNull{it.id==selectedId}?:points.first()
    Panel{
        Text("Bản đồ bộ vị",fontSize=20.sp,color=Gold,fontWeight=FontWeight.SemiBold)
        PhysiognomyCatalog.MapKind.entries.chunked(2).forEach{row->
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(6.dp)){
                row.forEach{k->FilterChip(kind==k,{kindName=k.name;selectedId=PhysiognomyCatalog.points(k).first().id},{Text(k.title)},modifier=Modifier.weight(1f))}
            }
        }
        FaceMap(points,selected.id){selectedId=it}
        Text("Chọn một vị trí trên hình hoặc trong danh sách.",fontSize=12.sp,color=Muted)
        LocationDetail(selected,openSource)
    }
    Panel{
        Text(kind.title,color=Gold,fontSize=19.sp)
        points.forEachIndexed{i,p->
            Row(Modifier.fillMaxWidth().clickable{selectedId=p.id}.padding(vertical=8.dp),verticalAlignment=Alignment.CenterVertically){
                Text("%02d".format(i+1),color=Gold,fontSize=12.sp)
                Spacer(Modifier.width(12.dp))
                Text(p.title,modifier=Modifier.weight(1f),color=if(p.id==selected.id)Gold else Paper)
                Text(if(p.id==selected.id)"●" else "›",color=Muted)
            }
            if(i<points.lastIndex)HorizontalDivider(color=Muted.copy(alpha=.17f))
        }
    }
}
@Composable private fun LocationDetail(p:PhysiognomyCatalog.Point,openSource:(Int)->Unit){
    Text(p.title,fontSize=22.sp,color=Gold,fontWeight=FontWeight.Medium)
    Text(p.location,color=Paper)
    Text("Sách Coi Tướng · trang in ${p.printedPage}",fontSize=12.sp,color=Muted)
    Button(onClick={openSource(p.pdfPage)},modifier=Modifier.fillMaxWidth()){Text("Đọc nguyên văn cổ thư")}
}
private fun DrawScope.linePath(vararg points:Pair<Float,Float>):Path=Path().apply{
    moveTo(points.first().first*size.width,points.first().second*size.height)
    points.drop(1).forEach{lineTo(it.first*size.width,it.second*size.height)}
}
@Composable private fun FaceMap(points:List<PhysiognomyCatalog.Point>,selected:String,change:(String)->Unit){
    BoxWithConstraints(Modifier.fillMaxWidth().aspectRatio(.86f).background(Ink,RoundedCornerShape(18.dp)).padding(5.dp)){
        Canvas(Modifier.fillMaxSize()){
            val w=size.width;val h=size.height
            val outline=Path().apply{
                moveTo(.50f*w,.045f*h)
                cubicTo(.12f*w,.045f*h,.13f*w,.31f*h,.17f*w,.56f*h)
                cubicTo(.18f*w,.79f*h,.34f*w,.95f*h,.50f*w,.95f*h)
                cubicTo(.66f*w,.95f*h,.82f*w,.79f*h,.83f*w,.56f*h)
                cubicTo(.87f*w,.31f*h,.88f*w,.045f*h,.50f*w,.045f*h)
                close()
            }
            drawPath(outline,Gold.copy(alpha=.08f))
            drawPath(outline,Gold.copy(alpha=.70f),style=Stroke(1.8.dp.toPx()))
            fun curve(x1:Float,y1:Float,cx:Float,cy:Float,x2:Float,y2:Float){
                val p=Path().apply{moveTo(x1*w,y1*h);quadraticTo(cx*w,cy*h,x2*w,y2*h)}
                drawPath(p,Gold.copy(alpha=.66f),style=Stroke(1.6.dp.toPx()))
            }
            curve(.24f,.35f,.33f,.29f,.43f,.35f)
            curve(.57f,.35f,.67f,.29f,.76f,.35f)
            curve(.24f,.43f,.33f,.38f,.43f,.43f)
            curve(.24f,.43f,.33f,.48f,.43f,.43f)
            curve(.57f,.43f,.67f,.38f,.76f,.43f)
            curve(.57f,.43f,.67f,.48f,.76f,.43f)
            drawCircle(Gold.copy(alpha=.6f),.018f*w,Offset(.335f*w,.43f*h))
            drawCircle(Gold.copy(alpha=.6f),.018f*w,Offset(.665f*w,.43f*h))
            curve(.46f,.43f,.46f,.56f,.42f,.60f)
            curve(.54f,.43f,.54f,.56f,.58f,.60f)
            curve(.42f,.60f,.50f,.66f,.58f,.60f)
            curve(.40f,.75f,.50f,.69f,.60f,.75f)
            curve(.40f,.75f,.50f,.81f,.60f,.75f)
            drawLine(Gold.copy(alpha=.45f),Offset(.40f*w,.75f*h),Offset(.60f*w,.75f*h),1.dp.toPx())
            curve(.17f,.37f,.04f,.30f,.12f,.57f)
            curve(.83f,.37f,.96f,.30f,.88f,.57f)
        }
        // Use the same fractional coordinate system for touch targets and drawing.
        points.forEachIndexed{i,p->
            val active=p.id==selected
            val diameter=if(points.size>10)24.dp else 30.dp
            Box(Modifier.offset(x=maxWidth*p.x-diameter/2,y=maxHeight*p.y-diameter/2)
                .size(diameter)
                .background(if(active)Gold else Jade,RoundedCornerShape(50))
                .border(1.dp,Gold,RoundedCornerShape(50))
                .clickable{change(p.id)}
                .semantics{contentDescription=p.title},contentAlignment=Alignment.Center){
                Text((i+1).toString(),color=if(active)Ink else Paper,fontSize=11.sp,fontWeight=FontWeight.Bold)
            }
        }
    }
}
@Composable private fun MoleAtlas(openSource:(Int)->Unit){
    val points=PhysiognomyCatalog.moleRegions
    var id by rememberSaveable{mutableStateOf(points.first().id)}
    val selected=points.firstOrNull{it.id==id}?:points.first()
    Panel{
        Text("Vị trí nốt ruồi",fontSize=20.sp,color=Gold)
        Text("Chọn vùng cần tra cứu trong mục 17 của sách.",color=Muted)
        FaceMap(points,id){id=it}
        LocationDetail(selected,openSource)
        OutlinedButton(onClick={openSource(33)},modifier=Modifier.fillMaxWidth()){Text("Đọc từ đầu mục Coi tướng nốt ruồi")}
    }
    Panel{
        points.forEach{p->TextButton(onClick={id=p.id},modifier=Modifier.fillMaxWidth()){Text(p.title+"  ›",color=if(id==p.id)Gold else Paper)}}
    }
    Text("Bản đồ này chỉ là chỉ mục vị trí, không chẩn đoán nốt ruồi hay suy đoán đặc điểm cá nhân.",fontSize=12.sp,color=Muted)
}
@Composable private fun PalmAtlas(openSource:(Int)->Unit){
    var query by rememberSaveable{mutableStateOf("")}
    var pageIndex by rememberSaveable{mutableIntStateOf(0)}
    Panel{
        Text("Tay và vân bàn tay",color=Gold,fontSize=20.sp,fontWeight=FontWeight.SemiBold)
        PalmSketch()
        Text("Hình bàn tay minh họa vị trí chung; không gán đường chỉ hiện đại vào hệ 72 vân của sách.",fontSize=12.sp,color=Muted)
        OutlinedButton(onClick={openSource(45)},modifier=Modifier.fillMaxWidth()){Text("Coi tướng tay · trang 95")}
        OutlinedButton(onClick={openSource(46)},modifier=Modifier.fillMaxWidth()){Text("Coi tướng vân bàn tay · trang 96")}
        OutlinedButton(onClick={openSource(51)},modifier=Modifier.fillMaxWidth()){Text("Coi tướng vân lưng tay · trang 101")}
    }
    Text("72 mục vân theo nguyên bản",color=Gold,fontSize=20.sp)
    OutlinedTextField(query,{query=it;pageIndex=0},singleLine=true,label={Text("Tìm tên hoặc số mục vân")},modifier=Modifier.fillMaxWidth())
    val all=PhysiognomyCatalog.palms.filter{PhysiognomyCatalog.matches(query,it.title,it.number.toString())}
    if(all.isEmpty())Text("Không tìm thấy mục vân.",color=Muted)
    else{
        val chunks=all.chunked(12)
        val page=pageIndex.coerceIn(0,chunks.lastIndex)
        Panel{
            Text("${all.size} mục · Trang ${page+1}/${chunks.size}",fontSize=12.sp,color=Muted)
            chunks[page].forEach{entry->
                Row(Modifier.fillMaxWidth().clickable{openSource(entry.pdfPage)}.padding(vertical=9.dp),verticalAlignment=Alignment.CenterVertically){
                    Text("%02d".format(entry.number),color=Gold,fontSize=13.sp)
                    Spacer(Modifier.width(12.dp))
                    Text(entry.title,modifier=Modifier.weight(1f))
                    Text("Tr. ${entry.printedPage} ›",fontSize=12.sp,color=Muted)
                }
                HorizontalDivider(color=Muted.copy(alpha=.16f))
            }
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
                TextButton(enabled=page>0,onClick={pageIndex=page-1}){Text("‹ Trước")}
                TextButton(enabled=page<chunks.lastIndex,onClick={pageIndex=page+1}){Text("Sau ›")}
            }
        }
    }
}
@Composable private fun PalmSketch(){
    Canvas(Modifier.fillMaxWidth().height(230.dp).background(Ink,RoundedCornerShape(16.dp)).padding(12.dp)){
        val w=size.width;val h=size.height
        val outline=Path().apply{
            moveTo(.36f*w,.95f*h);lineTo(.30f*w,.78f*h)
            cubicTo(.26f*w,.70f*h,.11f*w,.58f*h,.12f*w,.49f*h)
            cubicTo(.13f*w,.43f*h,.18f*w,.44f*h,.23f*w,.48f*h)
            lineTo(.33f*w,.58f*h);lineTo(.29f*w,.22f*h)
            quadraticTo(.29f*w,.13f*h,.34f*w,.14f*h)
            quadraticTo(.40f*w,.14f*h,.41f*w,.23f*h)
            lineTo(.43f*w,.43f*h);lineTo(.43f*w,.09f*h)
            quadraticTo(.44f*w,.03f*h,.49f*w,.03f*h)
            quadraticTo(.55f*w,.04f*h,.55f*w,.11f*h)
            lineTo(.56f*w,.42f*h);lineTo(.59f*w,.13f*h)
            quadraticTo(.60f*w,.08f*h,.65f*w,.09f*h)
            quadraticTo(.70f*w,.10f*h,.70f*w,.17f*h)
            lineTo(.70f*w,.46f*h);lineTo(.75f*w,.25f*h)
            quadraticTo(.77f*w,.20f*h,.81f*w,.23f*h)
            quadraticTo(.85f*w,.26f*h,.83f*w,.33f*h)
            lineTo(.81f*w,.64f*h)
            quadraticTo(.79f*w,.80f*h,.68f*w,.87f*h)
            lineTo(.65f*w,.95f*h);close()
        }
        drawPath(outline,Gold.copy(alpha=.08f));drawPath(outline,Gold,style=Stroke(1.5.dp.toPx()))
        fun line(x1:Float,y1:Float,cx:Float,cy:Float,x2:Float,y2:Float){
            val p=Path().apply{moveTo(x1*w,y1*h);quadraticTo(cx*w,cy*h,x2*w,y2*h)}
            drawPath(p,Gold.copy(alpha=.55f),style=Stroke(1.4.dp.toPx()))
        }
        line(.34f,.58f,.60f,.44f,.76f,.53f)
        line(.35f,.63f,.54f,.56f,.73f,.69f)
        line(.39f,.58f,.55f,.75f,.43f,.86f)
    }
}
@Composable private fun TopicIndex(openSource:(Int)->Unit){
    var query by rememberSaveable{mutableStateOf("")}
    var group by rememberSaveable{mutableStateOf("all")}
    var pageIndex by rememberSaveable{mutableIntStateOf(0)}
    OutlinedTextField(query,{query=it;pageIndex=0},singleLine=true,label={Text("Tìm lông mày, mắt, vân tay…")},modifier=Modifier.fillMaxWidth())
    val categories=listOf("all" to "Tất cả")+PhysiognomyCatalog.Group.entries.map{it.name to it.title}
    categories.chunked(2).forEach{row->
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(6.dp)){
            row.forEach{(id,title)->FilterChip(group==id,{group=id;pageIndex=0},{Text(title)},modifier=Modifier.weight(1f))}
        }
    }
    val found=PhysiognomyCatalog.topics.filter{(group=="all"||it.group.name==group)&&PhysiognomyCatalog.matches(query,it.title,it.aliases)}
    val chunks=found.chunked(12)
    if(chunks.isEmpty())Text("Không tìm thấy chủ đề.",color=Muted)
    else{
        val page=pageIndex.coerceIn(0,chunks.lastIndex)
        Text("${found.size} chủ đề · Trang ${page+1}/${chunks.size}",color=Muted,fontSize=12.sp)
        chunks[page].forEach{t->
            Panel{
                Text(t.title,color=Gold,fontSize=18.sp,fontWeight=FontWeight.Medium)
                Text("Trang in "+if(t.printedStart==t.printedEnd)t.printedStart.toString()else "${t.printedStart}–${t.printedEnd}",color=Muted,fontSize=12.sp)
                OutlinedButton(onClick={openSource(t.pdfPage)},modifier=Modifier.fillMaxWidth()){Text("Tra cổ thư ›")}
            }
        }
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
            TextButton(enabled=page>0,onClick={pageIndex=page-1}){Text("‹ Trước")}
            TextButton(enabled=page<chunks.lastIndex,onClick={pageIndex=page+1}){Text("Sau ›")}
        }
    }
}
