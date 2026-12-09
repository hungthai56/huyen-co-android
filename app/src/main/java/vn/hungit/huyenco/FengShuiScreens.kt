package vn.hungit.huyenco

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.view.Surface as AndroidSurface
import androidx.activity.ComponentActivity
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.math.*

private val Good get()=UiPalette.good
private val Bad get()=UiPalette.bad
private enum class FengTab(val title:String){ HOUSE("Hướng nhà"), COMPASS("La bàn"), RULER("Lỗ Ban"), AGE("Tuổi làm nhà"), PAIR("Hợp tuổi"), NAP("Nạp âm") }

@Composable internal fun FengShuiScreen(initialTab:String?=null,openSource:(Int)->Unit){
    Header("Phong thủy & Hợp tuổi","Tra cứu theo từng phương pháp cổ truyền")
    var name by rememberSaveable{mutableStateOf(FengTab.entries.firstOrNull{it.name==initialTab}?.name?:FengTab.HOUSE.name)}
    val tab=FengTab.valueOf(name)
    FengTab.entries.chunked(2).forEach{row->
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(8.dp)){
            row.forEach{t->FilterChip(tab==t,{name=t.name},{Text(t.title)},modifier=Modifier.weight(1f))}
        }
    }
    val holder=androidx.compose.runtime.saveable.rememberSaveableStateHolder()
    holder.SaveableStateProvider(name){
        when(tab){
            FengTab.HOUSE->ClassicalDirectionPanel()
            FengTab.COMPASS->CompassScreen()
            FengTab.RULER->RulerScreen()
            FengTab.AGE->ClassicalHouseAgeScreen()
            FengTab.PAIR->ClassicalMarriagePanel()
            FengTab.NAP->NapAmScreen()
        }
    }
    Text("Các phép tra cứu phản ánh quy ước phong tục, không bảo đảm kết quả đời sống. Quy tắc bổ sung được ghi riêng với cổ thư.",color=Muted,fontSize=12.sp)
}
@Composable private fun YearField(label:String,value:String,change:(String)->Unit){
    OutlinedTextField(value,{change(it.filter{c->c.isDigit()}.take(4))},label={Text(label)},singleLine=true,modifier=Modifier.fillMaxWidth(),keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(keyboardType=androidx.compose.ui.text.input.KeyboardType.Number))
}
@Composable private fun SexChoice(sex:String,change:(String)->Unit){
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
        FengShuiEngine.Sex.entries.forEach{s->FilterChip(sex==s.name,{change(s.name)},{Text(s.label)})}
    }
}
private fun validYear(s:String)=s.toIntOrNull()?.takeIf{it in 1900..2099}
@Composable private fun PalaceSummary(y:Int,sex:String){
    val index=VietCalendar.yearIndex(y)
    val p=FengShuiEngine.palace(y,FengShuiEngine.Sex.valueOf(sex))
    val n=FengShuiEngine.napAm(index)
    Text(ClassicEngine.years[index],fontSize=24.sp,color=Gold,fontWeight=FontWeight.SemiBold)
    Text("Nạp âm: "+n.name)
    Text("Cung phi: "+p.name+" · "+p.element)
    Text(if(p.east)"Đông tứ mệnh" else "Tây tứ mệnh",color=Gold)
}
@Composable private fun HouseDirection(){
    var year by rememberSaveable{mutableStateOf("1990")}
    var sex by rememberSaveable{mutableStateOf(FengShuiEngine.Sex.MALE.name)}
    val y=validYear(year)
    Panel{
        ProfilePicker{p->year=VietCalendar.fromSolar(java.time.LocalDate.ofEpochDay(p.day)).year.toString();sex=if(p.male)FengShuiEngine.Sex.MALE.name else FengShuiEngine.Sex.FEMALE.name}
        YearField("Năm sinh âm lịch (1900–2099)",year){year=it}
        SexChoice(sex){sex=it}
        Text("Nhập năm âm lịch đã xác định. Nếu sinh trước Tết, dùng năm âm lịch trước; trường phái Lập Xuân có thể khác.",color=Muted,fontSize=12.sp)
        if(y!=null)PalaceSummary(y,sex)
        else Text("Năm không hợp lệ.",color=Bad)
    }
    if(y!=null){
        val p=FengShuiEngine.palace(y,FengShuiEngine.Sex.valueOf(sex))
        val directions=FengShuiEngine.directions(p)
        Panel{
            Text("Bát trạch · Cung "+p.name,color=Gold,fontSize=20.sp)
            DirectionWheel(directions,null)
            FengShuiEngine.Fortune.entries.forEach{f->
                val d=directions.entries.first{it.value==f}.key
                Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
                    Text(d.label);Text(f.label,color=if(f.good)Good else Bad)
                }
            }
        }
    }
}
@Composable private fun DirectionWheel(fortunes:Map<FengShuiEngine.Direction,FengShuiEngine.Fortune>?,bearing:Double?){
    BoxWithConstraints(Modifier.fillMaxWidth().aspectRatio(1f).background(Ink,RoundedCornerShape(20.dp)).padding(16.dp)){
        Canvas(Modifier.fillMaxSize()){
            val r=size.minDimension*.39f
            if(fortunes!=null)FengShuiEngine.Direction.entries.forEach{d->
                val f=fortunes.getValue(d)
                drawArc(if(f.good)Good.copy(alpha=.23f)else Bad.copy(alpha=.22f),d.bearing-112.5f,45f,true,
                    topLeft=Offset(center.x-r,center.y-r),size=androidx.compose.ui.geometry.Size(r*2,r*2))
            }
            drawCircle(Gold,r,style=Stroke(1.4.dp.toPx()))
            drawCircle(Gold.copy(alpha=.45f),r*.85f,style=Stroke(1.dp.toPx()))
            for(i in 0 until 72)rotate(i*5f){
                drawLine(Gold.copy(alpha=if(i%9==0)1f else .45f),Offset(center.x,center.y-r),Offset(center.x,center.y-r+if(i%9==0)12.dp.toPx() else 5.dp.toPx()),1.dp.toPx())
            }
            if(bearing!=null)rotate(bearing.toFloat()){
                drawLine(Gold,center,Offset(center.x,center.y-r*.78f),4.dp.toPx())
                drawCircle(Gold,5.dp.toPx())
            }else drawCircle(Gold.copy(alpha=.6f),r*.15f,style=Stroke(1.dp.toPx()))
        }
        val labels=listOf("B","ĐB","Đ","ĐN","N","TN","T","TB")
        labels.forEachIndexed{i,label->
            val angle=Math.toRadians(i*45.0)
            Box(Modifier.offset(maxWidth*(.5f+.46f*sin(angle).toFloat())-14.dp,maxHeight*(.5f-.46f*cos(angle).toFloat())-12.dp).size(28.dp,24.dp),contentAlignment=Alignment.Center){
                Text(label,color=Gold,fontSize=12.sp,fontWeight=FontWeight.Bold)
            }
        }
    }
}
@Composable private fun CompassScreen(){
    val context=LocalContext.current
    val activity=context as? ComponentActivity
    val manager=remember(context){context.getSystemService(Context.SENSOR_SERVICE) as SensorManager}
    val sensor=remember(manager){manager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)?:manager.getDefaultSensor(Sensor.TYPE_GEOMAGNETIC_ROTATION_VECTOR)}
    var live by remember{mutableStateOf<Double?>(null)}
    var unreliable by remember{mutableStateOf(false)}
    var active by remember{mutableStateOf(false)}
    var manual by rememberSaveable{mutableStateOf(sensor==null)}
    var input by rememberSaveable{mutableStateOf("0")}
    DisposableEffect(sensor,manual,activity){
        live=null;unreliable=false;active=false
        val listener=object:SensorEventListener{
            override fun onAccuracyChanged(sensor:Sensor?,accuracy:Int){unreliable=accuracy==SensorManager.SENSOR_STATUS_UNRELIABLE || accuracy==SensorManager.SENSOR_STATUS_ACCURACY_LOW}
            override fun onSensorChanged(event:SensorEvent){
                val matrix=FloatArray(9);val mapped=FloatArray(9);val angles=FloatArray(3)
                SensorManager.getRotationMatrixFromVector(matrix,event.values)
                @Suppress("DEPRECATION")
                val axes=when(activity?.windowManager?.defaultDisplay?.rotation){
                    AndroidSurface.ROTATION_90->SensorManager.AXIS_Y to SensorManager.AXIS_MINUS_X
                    AndroidSurface.ROTATION_180->SensorManager.AXIS_MINUS_X to SensorManager.AXIS_MINUS_Y
                    AndroidSurface.ROTATION_270->SensorManager.AXIS_MINUS_Y to SensorManager.AXIS_X
                    else->SensorManager.AXIS_X to SensorManager.AXIS_Y
                }
                if(!SensorManager.remapCoordinateSystem(matrix,axes.first,axes.second,mapped))return
                SensorManager.getOrientation(mapped,angles)
                val degrees=Math.toDegrees(angles[0].toDouble())
                if(degrees.isFinite())live=FengShuiEngine.normalizeBearing(degrees)
            }
        }
        fun start(){if(!manual&&sensor!=null&&!active)active=manager.registerListener(listener,sensor,SensorManager.SENSOR_DELAY_UI)}
        fun stop(){manager.unregisterListener(listener);active=false;live=null}
        val observer=LifecycleEventObserver{_,event->when(event){
            Lifecycle.Event.ON_RESUME->start()
            Lifecycle.Event.ON_PAUSE->stop()
            else->Unit
        }}
        activity?.lifecycle?.addObserver(observer)
        if(activity?.lifecycle?.currentState?.isAtLeast(Lifecycle.State.RESUMED)==true)start()
        onDispose{activity?.lifecycle?.removeObserver(observer);manager.unregisterListener(listener)}
    }
    val bearing=if(manual)input.replace(',','.').toDoubleOrNull()?.takeIf{it.isFinite()&&it>=0&&it<360}else live
    Panel{
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
            FilterChip(!manual,{manual=false},{Text("Cảm biến")},enabled=sensor!=null)
            FilterChip(manual,{manual=true},{Text("Nhập góc")})
        }
        if(manual)OutlinedTextField(input,{input=it.take(10)},label={Text("Góc phương vị 0–359,99°")},singleLine=true,modifier=Modifier.fillMaxWidth(),keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(keyboardType=androidx.compose.ui.text.input.KeyboardType.Decimal))
        DirectionWheel(null,bearing)
        if(bearing!=null){
            Text("%.1f°".format(bearing),color=Gold,fontSize=36.sp,fontWeight=FontWeight.Bold)
            Text(FengShuiEngine.direction(bearing).label,fontSize=22.sp)
        }else Text(if(manual)"Góc không hợp lệ." else if(sensor==null)"Thiết bị không hỗ trợ la bàn." else "Chưa có số đo cảm biến.",color=Muted)
        if(!manual&&unreliable)Text("Cảm biến có độ tin cậy thấp. Hiệu chỉnh theo hình số 8, tránh kim loại và nam châm.",color=Bad,fontSize=13.sp)
        Text(if(manual)"Chế độ nhập tay, không phải số đo cảm biến." else "Phương vị theo Bắc từ. Đặt điện thoại nằm ngang, hướng cạnh trên về phía cần đo; không dùng làm thiết bị khảo sát xây dựng.",color=Muted,fontSize=12.sp)
    }
    ClassicalDirectionPanel(bearing)
}
private fun cm(mm:BigDecimal)=mm.movePointLeft(1).stripTrailingZeros().toPlainString().replace('.',',')
@Composable private fun RulerScreen(){
    var rulerName by rememberSaveable{mutableStateOf(FengShuiEngine.Ruler.CLEAR.name)}
    var input by rememberSaveable{mutableStateOf("81")}
    var unit by rememberSaveable{mutableStateOf("cm")}
    val r=FengShuiEngine.Ruler.valueOf(rulerName)
    val mm=input.replace(',','.').toBigDecimalOrNull()?.let{if(unit=="cm")it.movePointRight(1)else it}
    val result=mm?.takeIf{it.signum()>0&&it<=BigDecimal("1000000")}?.let{FengShuiEngine.ruler(it,r)}
    Panel{
        FengShuiEngine.Ruler.entries.forEach{v->
            Row(verticalAlignment=Alignment.CenterVertically){RadioButton(v==r,{rulerName=v.name});Text(v.label+" · "+v.use)}
        }
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
            FilterChip(unit=="cm",{if(unit!="cm"){input=mm?.movePointLeft(1)?.stripTrailingZeros()?.toPlainString()?:input;unit="cm"}},{Text("cm")})
            FilterChip(unit=="mm",{if(unit!="mm"){input=mm?.stripTrailingZeros()?.toPlainString()?:input;unit="mm"}},{Text("mm")})
        }
        OutlinedTextField(input,{input=it.filter{c->c.isDigit()||c=='.'||c==','}.take(14)},label={Text("Kích thước ("+unit+")")},singleLine=true,modifier=Modifier.fillMaxWidth(),keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(keyboardType=androidx.compose.ui.text.input.KeyboardType.Decimal))
        if(result!=null){
            Text(result.name,fontSize=30.sp,color=if(result.good)Good else Bad,fontWeight=FontWeight.Bold)
            Text(if(result.good)"Cung cát" else "Cung hung")
            Text("Khoảng: "+cm(result.startMm)+" đến dưới "+cm(result.endMm)+" cm",color=Muted)
            Row(Modifier.fillMaxWidth().height(34.dp)){
                r.names.indices.forEach{i->Box(Modifier.weight(1f).fillMaxHeight().padding(1.dp).background(if(i in r.good)Good else Bad,RoundedCornerShape(4.dp)),contentAlignment=Alignment.Center){if(i==result.index)Text("●",color=Ink)}}
            }
            r.names.forEachIndexed{i,n->Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
                Text(if(i==result.index)"● "+n else n,color=if(i==result.index)Gold else Paper)
                Text(if(i in r.good)"Cát" else "Hung",color=if(i in r.good)Good else Bad)
            }}
        }else Text("Nhập kích thước dương, tối đa 100.000 cm.",color=Bad)
        Text("Chỉ tra cung lớn. Mép trái thuộc cung đang xét; đúng vạch chuyển sang cung sau. Không thay thế kích thước kỹ thuật.",color=Muted,fontSize=12.sp)
    }
}
@Composable private fun HouseAgeScreen(){
    var birth by rememberSaveable{mutableStateOf("1990")}
    var year by rememberSaveable{mutableStateOf(todayVN().year.toString())}
    val b=validYear(birth);val y=validYear(year)
    val result=if(b!=null&&y!=null&&y-b+1 in 10..150)FengShuiEngine.houseAge(b,y)else null
    Panel{
        ProfilePicker{p->birth=VietCalendar.fromSolar(java.time.LocalDate.ofEpochDay(p.day)).year.toString()}
        YearField("Năm sinh âm lịch",birth){birth=it}
        YearField("Năm âm lịch dự định làm nhà",year){year=it}
        if(result!=null){
            Text("Tuổi mụ: "+result.age,color=Gold,fontSize=26.sp)
            Text(result.kimLau?:"Không phạm Kim Lâu",color=if(result.kimLau==null)Good else Bad)
            Text("Hoang Ốc: "+FengShuiEngine.hoangOcNames[result.hoangOc],color=if(result.hoangOcGood)Good else Bad)
            Text(if(result.tamTai)"Phạm Tam Tai" else "Không phạm Tam Tai",color=if(result.tamTai)Bad else Good)
            HorizontalDivider()
            Text(if(result.matches)"Đạt cả ba bộ lọc" else "Có điều kiêng theo bộ lọc",color=if(result.matches)Good else Bad)
        }else Text("Nhập năm hợp lệ; tuổi mụ từ 10 đến 150.",color=Bad)
    }
    if(result!=null&&b!=null&&y!=null)Panel{
        Text("Tra cứu 12 năm tiếp theo",fontSize=19.sp,color=Gold)
        (y..minOf(y+11,2099)).filter{it-b+1 in 10..150}.forEach{n->
            val a=FengShuiEngine.houseAge(b,n)
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
                Text(n.toString()+" · "+ClassicEngine.years[VietCalendar.yearIndex(n)])
                Text(if(a.matches)"Đạt" else "Có điều kỵ",color=if(a.matches)Good else Bad)
            }
        }
    }
    Text("Đây là phép tính tuổi làm nhà, không phải quy tắc chung cho cưới hỏi. Không tự chọn phương pháp hóa giải.",color=Muted,fontSize=12.sp)
}
@Composable private fun PairScreen(openSource:(Int)->Unit){
    var a by rememberSaveable{mutableStateOf("1990")}
    var b by rememberSaveable{mutableStateOf("1992")}
    var sa by rememberSaveable{mutableStateOf(FengShuiEngine.Sex.MALE.name)}
    var sb by rememberSaveable{mutableStateOf(FengShuiEngine.Sex.FEMALE.name)}
    val y1=validYear(a);val y2=validYear(b)
    Panel{
        Text("Người thứ nhất",color=Gold)
        ProfilePicker{p->a=VietCalendar.fromSolar(java.time.LocalDate.ofEpochDay(p.day)).year.toString();sa=if(p.male)FengShuiEngine.Sex.MALE.name else FengShuiEngine.Sex.FEMALE.name}
        YearField("Năm sinh âm lịch",a){a=it};SexChoice(sa){sa=it}
        if(y1!=null)PalaceSummary(y1,sa)
        HorizontalDivider()
        Text("Người thứ hai",color=Gold)
        ProfilePicker{p->b=VietCalendar.fromSolar(java.time.LocalDate.ofEpochDay(p.day)).year.toString();sb=if(p.male)FengShuiEngine.Sex.MALE.name else FengShuiEngine.Sex.FEMALE.name}
        YearField("Năm sinh âm lịch",b){b=it};SexChoice(sb){sb=it}
        if(y2!=null)PalaceSummary(y2,sb)
    }
    if(y1!=null&&y2!=null)Panel{
        Text("Đối chiếu theo Sách Coi Bói · tr.179",fontSize=20.sp,color=Gold)
        val original=ClassicalRelations.compare(VietCalendar.yearIndex(y1),VietCalendar.yearIndex(y2))
        if(original.isEmpty())Text("Không có cặp được ghi nhận trong các bảng đã nhập.",color=Muted)
        original.forEach{Text(it)}
        HorizontalDivider()
        Text("Phương pháp bổ sung: can chi & nạp âm",fontSize=18.sp,color=Gold)
        FengShuiEngine.compare(VietCalendar.yearIndex(y1),VietCalendar.yearIndex(y2)).forEach{r->
            Text(r.label,color=Muted,fontSize=12.sp);Text(r.detail)
        }
        val f=FengShuiEngine.pairFortune(FengShuiEngine.palace(y1,FengShuiEngine.Sex.valueOf(sa)),FengShuiEngine.palace(y2,FengShuiEngine.Sex.valueOf(sb)))
        HorizontalDivider()
        Text("Du niên Bát trạch: "+f.label,color=if(f.good)Good else Bad)
        OutlinedButton(onClick={openSource(91)},modifier=Modifier.fillMaxWidth()){Text("Tra bảng hợp, xung, hại, hình trong cổ thư")}
        Text("Hiển thị từng quan hệ riêng, không chấm điểm hay kết luận hôn nhân/làm ăn thành bại. Nam/nữ chỉ dùng theo quy ước cung phi truyền thống.",color=Muted,fontSize=12.sp)
    }
}
@Composable private fun NapAmScreen(){
    var query by rememberSaveable{mutableStateOf("")}
    var page by rememberSaveable{mutableIntStateOf(0)}
    OutlinedTextField(query,{query=it;page=0},label={Text("Tìm can chi, nạp âm hoặc hành")},singleLine=true,modifier=Modifier.fillMaxWidth())
    val rows=(0..29).filter{i->
        val n=FengShuiEngine.napAm(i*2)
        PhysiognomyCatalog.matches(query,ClassicEngine.years[i*2],ClassicEngine.years[i*2+1],n.name)
    }.chunked(10)
    if(rows.isEmpty())Text("Không có kết quả.",color=Muted)
    else{
        val p=page.coerceIn(0,rows.lastIndex)
        Panel{
            rows[p].forEach{i->
                val n=FengShuiEngine.napAm(i*2)
                Text(n.name,color=Gold,fontSize=18.sp)
                Text(ClassicEngine.years[i*2]+" · "+ClassicEngine.years[i*2+1],color=Muted,fontSize=13.sp)
                HorizontalDivider()
            }
        }
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
            TextButton(enabled=p>0,onClick={page=p-1}){Text("‹ Trước")}
            Text("${p+1}/${rows.size}",modifier=Modifier.padding(top=12.dp),color=Muted)
            TextButton(enabled=p<rows.lastIndex,onClick={page=p+1}){Text("Sau ›")}
        }
    }
}
