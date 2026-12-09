package vn.hungit.huyenco

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable internal fun AppIcon(name:String,modifier:Modifier=Modifier.size(24.dp),color:Color=Gold){
    Canvas(modifier){
        val w=size.width;val h=size.height;val sw=1.7.dp.toPx()
        fun pt(x:Float,y:Float)=Offset(x*w,y*h)
        fun line(x:Float,y:Float,a:Float,b:Float)=drawLine(color,pt(x,y),pt(a,b),sw,StrokeCap.Round)
        fun path(vararg xy:Float){val p=Path().apply{moveTo(xy[0]*w,xy[1]*h);for(i in 2 until xy.size step 2)lineTo(xy[i]*w,xy[i+1]*h)};drawPath(p,color,style=Stroke(sw,cap=StrokeCap.Round))}
        fun circle(x:Float,y:Float,r:Float)=drawCircle(color,r*minOf(w,h),pt(x,y),style=Stroke(sw))
        fun rect(x:Float,y:Float,a:Float,b:Float)=drawRoundRect(color,pt(x,y),Size((a-x)*w,(b-y)*h),CornerRadius(.06f*w),style=Stroke(sw))
        when(name){
            "home","house"->{path(.12f,.45f,.5f,.12f,.88f,.45f);path(.22f,.4f,.22f,.88f,.78f,.88f,.78f,.4f);rect(.42f,.61f,.58f,.88f)}
            "calendar"->{rect(.14f,.22f,.86f,.86f);line(.14f,.42f,.86f,.42f);line(.32f,.12f,.32f,.31f);line(.68f,.12f,.68f,.31f);path(.35f,.65f,.46f,.75f,.66f,.54f)}
            "search"->{circle(.42f,.42f,.27f);line(.62f,.62f,.86f,.86f)}
            "person"->{circle(.5f,.3f,.17f);val p=Path().apply{moveTo(.16f*w,.86f*h);cubicTo(.16f*w,.48f*h,.84f*w,.48f*h,.84f*w,.86f*h)};drawPath(p,color,style=Stroke(sw))}
            "book"->{path(.5f,.28f,.13f,.17f,.13f,.78f,.5f,.88f,.87f,.78f,.87f,.17f,.5f,.28f,.5f,.88f);line(.23f,.38f,.4f,.43f);line(.6f,.43f,.77f,.38f)}
            "grid"->{rect(.13f,.13f,.44f,.44f);rect(.56f,.13f,.87f,.44f);rect(.13f,.56f,.44f,.87f);rect(.56f,.56f,.87f,.87f)}
            "settings"->{circle(.5f,.5f,.27f);circle(.5f,.5f,.10f);for(i in 0..7){val a=i*Math.PI/4;line((.5+.27*kotlin.math.cos(a)).toFloat(),(.5+.27*kotlin.math.sin(a)).toFloat(),(.5+.41*kotlin.math.cos(a)).toFloat(),(.5+.41*kotlin.math.sin(a)).toFloat())}}
            "compass"->{circle(.5f,.5f,.38f);path(.65f,.28f,.57f,.57f,.28f,.72f,.43f,.43f,.65f,.28f)}
            "orbit"->{circle(.5f,.5f,.37f);circle(.5f,.5f,.14f);line(.5f,.13f,.5f,.25f);line(.5f,.75f,.5f,.87f);line(.13f,.5f,.25f,.5f);line(.75f,.5f,.87f,.5f)}
            "scale"->{line(.5f,.17f,.5f,.82f);line(.28f,.82f,.72f,.82f);line(.15f,.31f,.85f,.31f);path(.24f,.31f,.10f,.59f,.38f,.59f,.24f,.31f);path(.76f,.31f,.62f,.59f,.90f,.59f,.76f,.31f)}
            "heart"->{val p=Path().apply{moveTo(.5f*w,.85f*h);cubicTo(-.2f*w,.34f*h,.24f*w,.04f*h,.5f*w,.32f*h);cubicTo(.76f*w,.04f*h,1.2f*w,.34f*h,.5f*w,.85f*h);close()};drawPath(p,color,style=Stroke(sw))}
            "moon"->{val p=Path().apply{moveTo(.62f*w,.12f*h);cubicTo(.04f*w,.02f*h,.03f*w,.92f*h,.65f*w,.88f*h);cubicTo(.97f*w,.83f*h,.92f*w,.52f*h,.92f*w,.52f*h);cubicTo(.56f*w,.75f*h,.3f*w,.33f*h,.62f*w,.12f*h)};drawPath(p,color,style=Stroke(sw))}
            "spark"->{path(.48f,.1f,.58f,.39f,.87f,.49f,.58f,.59f,.48f,.89f,.38f,.59f,.09f,.49f,.38f,.39f,.48f,.1f);line(.8f,.12f,.8f,.31f);line(.7f,.22f,.9f,.22f)}
            "ruler"->{rect(.12f,.29f,.88f,.71f);for(i in 1..6){val x=.12f+.76f*i/7;line(x,.3f,x,if(i%2==0).53f else .43f)}}
            "shop"->{path(.1f,.43f,.2f,.15f,.8f,.15f,.9f,.43f,.1f,.43f);rect(.19f,.43f,.81f,.87f);rect(.43f,.61f,.65f,.87f)}
            "hand"->{path(.30f,.85f,.14f,.53f,.25f,.45f,.36f,.6f,.36f,.16f,.46f,.16f,.46f,.48f,.51f,.1f,.61f,.1f,.61f,.49f,.67f,.2f,.76f,.2f,.76f,.55f,.82f,.36f,.9f,.39f,.85f,.68f,.67f,.85f,.30f,.85f)}
            "back"->path(.63f,.16f,.29f,.5f,.63f,.84f)
            else->circle(.5f,.5f,.32f)
        }
    }
}
@Composable private fun FeatureTile(feature:Feature,modifier:Modifier=Modifier,go:(String)->Unit){
    Surface(onClick={go(feature.route)},modifier=modifier,shape=RoundedCornerShape(18.dp),color=Jade,
        border=androidx.compose.foundation.BorderStroke(1.dp,UiPalette.outline)){
        Column(Modifier.padding(14.dp).heightIn(min=86.dp),verticalArrangement=Arrangement.spacedBy(6.dp)){
            Box(Modifier.size(36.dp).background(Gold.copy(alpha=.12f),RoundedCornerShape(12.dp)),contentAlignment=Alignment.Center){AppIcon(feature.icon,Modifier.size(22.dp))}
            Text(feature.title,style=MaterialTheme.typography.titleMedium,color=Paper)
            Text(feature.subtitle,style=MaterialTheme.typography.bodySmall,color=Muted,maxLines=2,overflow=TextOverflow.Ellipsis)
        }
    }
}
@Composable private fun SectionHeading(title:String,action:String?=null,onClick:()->Unit={}){
    Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically){
        Text(title,style=MaterialTheme.typography.titleLarge,color=Paper,modifier=Modifier.weight(1f))
        if(action!=null)TextButton(onClick=onClick){Text(action)}
    }
}
@Composable internal fun CommercialHome(go:(String)->Unit){
    val context=LocalContext.current
    val date=todayVN()
    val facts=remember(date){runCatching{AuspiciousEngine.day(date)}.getOrNull()}
    val profiles=remember{runCatching{PersonalStore(context).profiles()}.getOrDefault(emptyList())}
    val events=remember{runCatching{PersonalStore(context).events().filter{it.day>=date.toEpochDay()}}.getOrDefault(emptyList())}
    Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically){
        Column(Modifier.weight(1f)){
            Text("HUYỀN CƠ",fontWeight=FontWeight.Bold,fontSize=27.sp,letterSpacing=2.sp,color=Gold)
            Text("Tinh hoa huyền học phương Đông",style=MaterialTheme.typography.bodySmall,color=Muted)
        }
        IconButton(onClick={go("settings")},modifier=Modifier.semantics{contentDescription="Cài đặt"}){AppIcon("settings")}
    }
    Surface(onClick={go("explore")},shape=RoundedCornerShape(16.dp),color=Jade,border=androidx.compose.foundation.BorderStroke(1.dp,UiPalette.outline)){
        Row(Modifier.fillMaxWidth().padding(14.dp),verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(12.dp)){
            AppIcon("search");Text("Tìm ngày cưới, tử vi, thước Lỗ Ban…",color=Muted,style=MaterialTheme.typography.bodyMedium)
        }
    }
    Surface(onClick={go("calendar")},shape=RoundedCornerShape(24.dp),color=Color(0xFF17352B)){
        Column(Modifier.fillMaxWidth().padding(20.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){
            Row(verticalAlignment=Alignment.CenterVertically){
                Text("HÔM NAY",color=Color(0xFFD8B779),fontSize=11.sp,letterSpacing=1.8.sp,modifier=Modifier.weight(1f))
                AppIcon("calendar",color=Color(0xFFD8B779))
            }
            Text(date.format(DateTimeFormatter.ofPattern("EEEE · dd/MM/yyyy",Locale("vi","VN"))),color=Color(0xFFDFE5D9),fontSize=14.sp)
            Row(verticalAlignment=Alignment.Bottom,horizontalArrangement=Arrangement.spacedBy(10.dp)){
                Text(facts?.lunar?.let{"${it.day}/${it.month}"}?:"—",color=Color(0xFFD8B779),fontSize=44.sp,fontWeight=FontWeight.SemiBold)
                Text("Âm lịch",color=Color(0xFFDFE5D9),modifier=Modifier.padding(bottom=8.dp))
            }
            if(facts!=null){
                Text(facts.canChi+" · Trực "+AuspiciousEngine.officers[facts.officer],color=Color(0xFFF4E8D2))
                Text((if(facts.isGood)"Hoàng đạo" else "Hắc đạo")+" · "+VietCalendar.term(date.atTime(12,0)),color=Color(0xFFB2C1AF),fontSize=13.sp)
            }
        }
    }
    SectionHeading("Tra cứu nhanh","Tất cả"){go("explore")}
    FeatureCatalog.quick.mapNotNull{FeatureCatalog.find(it)}.chunked(2).forEach{row->
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(10.dp)){
            row.forEach{f->FeatureTile(f,Modifier.weight(1f),go)}
        }
    }
    SectionHeading("Không gian cá nhân","Mở"){go("personal")}
    Panel{
        Text(if(profiles.isEmpty())"Tạo hồ sơ bản mệnh" else "${profiles.size} hồ sơ đã lưu",style=MaterialTheme.typography.titleMedium,color=Paper)
        Text(if(events.isEmpty())"Lưu ngày sinh và những ngày quan trọng." else "Sắp tới: "+events.first().title+" · "+java.time.LocalDate.ofEpochDay(events.first().day).format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),color=Muted)
        OutlinedButton(onClick={go("personal")},modifier=Modifier.fillMaxWidth()){Text("Quản lý cá nhân")}
    }
}
@Composable internal fun ExploreScreen(go:(String)->Unit,openSource:(SourceBook,Int)->Unit){
    Header("Khám phá","Tất cả công cụ và nội dung tra cứu")
    var q by rememberSaveable{mutableStateOf("")}
    OutlinedTextField(q,{q=it.take(150)},singleLine=true,modifier=Modifier.fillMaxWidth(),
        leadingIcon={AppIcon("search")},label={Text("Tìm chức năng hoặc chủ đề")},trailingIcon={if(q.isNotEmpty())TextButton(onClick={q=""}){Text("Xóa")}})
    var category by rememberSaveable{mutableStateOf("Tất cả")}
    if(q.isBlank()){
        Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(8.dp)){
            (listOf("Tất cả")+FeatureCatalog.features.map{it.group}.distinct()).forEach{group->
                FilterChip(selected=category==group,onClick={category=group},label={Text(group)})
            }
        }
    }
    val found=remember(q,category){FeatureCatalog.search(q).filter{q.isNotBlank()||category=="Tất cả"||it.group==category}}
    found.groupBy{it.group}.forEach{(group,items)->
        SectionHeading(group)
        items.chunked(2).forEach{row->
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(10.dp)){
                row.forEach{f->FeatureTile(f,Modifier.weight(1f),go)}
                if(row.size==1)Spacer(Modifier.weight(1f))
            }
        }
    }
    if(q.isNotBlank()){
        val topics=remember(q){PhysiognomyCatalog.topics.filter{PhysiognomyCatalog.matches(q,it.title,it.aliases)}.take(8)}
        val dreams=remember(q){DreamCatalog.search(q).filter{PhysiognomyCatalog.matches(q,it.title,it.keywords)||q.trim().split(" ").size>1}.take(6)}
        if(topics.isNotEmpty()||dreams.isNotEmpty()){
            SectionHeading("Chỉ mục cổ thư")
            Panel{
                topics.forEach{t->TextButton(onClick={openSource(SourceBook.TUONG,t.pdfPage)}){Text(t.title+" · tr. "+t.printedStart)}}
                dreams.forEach{t->TextButton(onClick={openSource(SourceBook.MONG,t.pdfPage)}){Text(t.title+" · tr. "+t.printedPage)}}
            }
        }
        if(found.isEmpty()&&topics.isEmpty()&&dreams.isEmpty())Text("Không tìm thấy. Thử từ khóa ngắn hơn.",color=Muted)
    }
    Text("Tìm kiếm theo tên, từ khóa và chỉ mục; không tìm toàn văn PDF.",style=MaterialTheme.typography.bodySmall,color=Muted)
}

@Composable internal fun DetailDisclosure(title:String,content:@Composable ColumnScope.()->Unit){
    var expanded by rememberSaveable{mutableStateOf(false)}
    Panel{
        Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically){
            Text(title,style=MaterialTheme.typography.titleMedium,color=Paper,modifier=Modifier.weight(1f))
            TextButton(onClick={expanded=!expanded}){Text(if(expanded)"Thu gọn" else "Chi tiết")}
        }
        androidx.compose.animation.AnimatedVisibility(visible=expanded){
            Column(verticalArrangement=Arrangement.spacedBy(8.dp),content=content)
        }
    }
}
