package vn.hungit.huyenco

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

internal val Ink=Color(0xFF10241F)
internal val Jade=Color(0xFF20382F)
internal val Gold=Color(0xFFD8B779)
internal val Paper=Color(0xFFF4E8D2)
internal val Muted=Color(0xFFB2C1AF)
class MainActivity:ComponentActivity(){
    override fun onCreate(savedInstanceState:Bundle?){
        super.onCreate(savedInstanceState)
        setContent{
            MaterialTheme(colorScheme=darkColorScheme(primary=Gold,onPrimary=Ink,background=Ink,onBackground=Paper,surface=Jade,onSurface=Paper,secondary=Muted)){
                HuyenCo()
            }
        }
    }
}
@Composable private fun HuyenCo(){
    var page by rememberSaveable{mutableStateOf("home")}
    var profileId by rememberSaveable{mutableStateOf<String?>(null)}
    var profileLaunch by rememberSaveable{mutableIntStateOf(0)}
    val context=LocalContext.current
    val profile=remember(profileId,profileLaunch){runCatching{PersonalStore(context).profiles().firstOrNull{it.id==profileId}}.getOrNull()}
    var auspiciousDay by rememberSaveable{mutableStateOf<Long?>(null)}
    var auspiciousBack by rememberSaveable{mutableStateOf("home")}
    var bookName by rememberSaveable{mutableStateOf(SourceBook.SO.name)}
    var sourcePage by rememberSaveable{mutableIntStateOf(1)}
    var sourceBack by rememberSaveable{mutableStateOf("library")}
    val stateHolder=androidx.compose.runtime.saveable.rememberSaveableStateHolder()
    fun openSource(book:SourceBook,p:Int,back:String){
        bookName=book.name;sourcePage=p;sourceBack=back;page="source"
    }
    var offeredRelease by remember { mutableStateOf<Release?>(null) }
    var showUpdate by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        try { offeredRelease=Updater.check(); showUpdate=offeredRelease!=null }
        catch(e:Exception) { /* offline startup remains available */ }
    }
    if(showUpdate) {
        AlertDialog(onDismissRequest={showUpdate=false},
            title={Text("Đã có phiên bản mới")},
            text={Text("Huyền Cơ "+offeredRelease?.tag)},
            confirmButton={TextButton(onClick={showUpdate=false;page="settings"}){Text("Cập nhật")}},
            dismissButton={TextButton(onClick={showUpdate=false}){Text("Để sau")}})
    }
    BackHandler(page!="home"){page=if(page=="source")sourceBack else if(page=="index")"library" else if(page=="auspicious")auspiciousBack else "home"}
    Scaffold(containerColor=Ink,bottomBar={
        NavigationBar(containerColor=Jade){
            listOf(Triple("home","⌂","Trang chủ"),Triple("calendar","▦","Lịch"),Triple("library","冊","Cổ thư"),Triple("personal","♙","Cá nhân"),Triple("settings","⚙","Cài đặt")).forEach{(id,symbol,label)->
                NavigationBarItem(selected=page==id,onClick={page=id},icon={Text(symbol,fontSize=22.sp)},label={Text(label)})
            }
        }
    }){padding->
        stateHolder.SaveableStateProvider(page){ Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(horizontal=20.dp,vertical=18.dp),verticalArrangement=Arrangement.spacedBy(16.dp)){
            if(page!="home")TextButton(onClick={page=if(page=="source")sourceBack else if(page=="index")"library" else if(page=="auspicious")auspiciousBack else "home"}){Text("‹ Quay lại")}
            when(page){
                "home"->Home{if(it=="auspicious"){auspiciousDay=null;auspiciousBack="home"};if(it=="weight"||it=="destiny"){profileId=null;profileLaunch++};page=it}
                "weight"->key(profileLaunch){WeightScreen(profile){openSource(SourceBook.SO,it,"weight")}}
                "calendar"->CalendarScreen{d->auspiciousDay=d.toEpochDay();auspiciousBack="calendar";page="auspicious"}
                "auspicious"->key(auspiciousDay){AuspiciousScreen(auspiciousDay)}
                "elements"->ElementsScreen()
                "destiny"->key(profileLaunch){DestinyScreen(profile)}
                "fengshui"->FengShuiScreen{openSource(SourceBook.BOI,it,"fengshui")}
                "physiognomy"->PhysiognomyScreen{openSource(SourceBook.TUONG,it,"physiognomy")}
                "index"->WeightIndexScreen{openSource(SourceBook.SO,it,"index")}
                "source"->key(bookName,sourcePage){SourceReader(SourceBook.valueOf(bookName),sourcePage)}
                "cast"->OracleScreen{openSource(SourceBook.BOI,it,"cast")}
                "dream"->DreamScreen{openSource(SourceBook.MONG,it,"dream")}
                "library"->LibraryScreen({b->openSource(b,1,"library")},{page="index"},{page="physiognomy"},{page="dream"},{page="cast"})
                "personal"->PersonalScreen({b,p->openSource(b,p,"personal")},{p->profileId=p.id;profileLaunch++;page="destiny"},{p->profileId=p.id;profileLaunch++;page="weight"},{d->auspiciousDay=d;auspiciousBack="personal";page="auspicious"})
                "settings"->SettingsScreen(offeredRelease)
            }
        } }
    }
}
@Composable internal fun Panel(content:@Composable ColumnScope.()->Unit){
    Card(colors=CardDefaults.cardColors(containerColor=Jade),shape=RoundedCornerShape(20.dp),modifier=Modifier.fillMaxWidth()){
        Column(Modifier.padding(18.dp),verticalArrangement=Arrangement.spacedBy(9.dp),content=content)
    }
}
@Composable internal fun Header(title:String,subtitle:String){
    Text(title,color=Gold,fontSize=30.sp,fontWeight=FontWeight.SemiBold)
    Text(subtitle,color=Muted,fontSize=14.sp)
}
@Composable private fun Home(go:(String)->Unit){
    Header("HUYỀN CƠ","Tinh hoa huyền học phương Đông")
    Panel{
        Text("今日   ·   HÔM NAY",color=Gold,fontSize=12.sp)
        val date=todayVN()
        val lunar=remember(date){VietCalendar.fromSolar(date)}
        Text(date.format(DateTimeFormatter.ofPattern("EEEE, dd/MM/yyyy",Locale("vi","VN"))),fontSize=21.sp)
        Text("Âm lịch: "+lunar.label(),fontSize=18.sp,color=Gold)
        Text("Ngày "+ClassicEngine.years[VietCalendar.dayIndex(date)]+" · "+VietCalendar.term(date.atTime(12,0)),color=Muted)
        OutlinedButton(onClick={go("calendar")},modifier=Modifier.fillMaxWidth()){Text("Xem lịch âm dương")}
    }
    Text("Khám phá",fontSize=21.sp,fontWeight=FontWeight.Medium)
    Panel{
        Text("吉 日",color=Gold,fontSize=27.sp)
        Text("Vạn sự cát hung",fontSize=21.sp)
        Text("Chọn ngày cưới hỏi, động thổ, nhập trạch và việc lớn.",color=Muted)
        Button(onClick={go("auspicious")},modifier=Modifier.fillMaxWidth()){Text("Tìm ngày tốt")}
    }
    Panel{
        Text("秤 骨",color=Gold,fontSize=27.sp)
        Text("Cân xương luận số",fontSize=21.sp)
        Text("Tính theo năm, tháng, ngày và giờ sinh âm lịch.",color=Muted)
        Button(onClick={go("weight")},modifier=Modifier.fillMaxWidth()){Text("Xem cân xương")}
    }
    Panel{
        Text("紫 微 · 八 字",color=Gold,fontSize=27.sp)
        Text("Tử vi & Bát tự",fontSize=21.sp)
        Text("Lập lá số 12 cung, tứ trụ, thập thần và đại vận.",color=Muted)
        Button(onClick={go("destiny")},modifier=Modifier.fillMaxWidth()){Text("Lập lá số")}
    }
    Panel{
        Text("相 法",color=Gold,fontSize=27.sp)
        Text("Nhân tướng học",fontSize=21.sp)
        Text("Bản đồ bộ vị, 12 cung, nốt ruồi và vân bàn tay.",color=Muted)
        Button(onClick={go("physiognomy")},modifier=Modifier.fillMaxWidth()){Text("Khám phá nhân tướng")}
    }
    Panel{
        Text("五 色",color=Gold,fontSize=27.sp)
        Text("Ngũ sắc chiêm vận",fontSize=21.sp)
        Text("Gieo ba lượt, tra đủ 125 quẻ theo mục lục cổ thư.",color=Muted)
        Button(onClick={go("cast")},modifier=Modifier.fillMaxWidth()){Text("Gieo quẻ")}
    }
    Panel{
        Text("夢 占",color=Gold,fontSize=27.sp)
        Text("Giải mã giấc mơ",fontSize=21.sp)
        Text("27 nhóm mộng theo cổ thư và nhật ký riêng tư.",color=Muted)
        Button(onClick={go("dream")},modifier=Modifier.fillMaxWidth()){Text("Tra cứu giấc mơ")}
    }
    Panel{
        Text("風 水",color=Gold,fontSize=27.sp)
        Text("Phong thủy & Hợp tuổi",fontSize=21.sp)
        Text("Hướng nhà, la bàn, thước Lỗ Ban, tuổi làm nhà và nạp âm.",color=Muted)
        Button(onClick={go("fengshui")},modifier=Modifier.fillMaxWidth()){Text("Khám phá phong thủy")}
    }
    Panel{
        Text("Can chi & Ngũ hành",fontSize=21.sp,color=Gold)
        Text("Tra cứu 10 thiên can, 12 địa chi, âm dương và ngũ hành.",color=Muted)
        OutlinedButton(onClick={go("elements")},modifier=Modifier.fillMaxWidth()){Text("Tra cứu")}
    }
    OutlinedButton(onClick={go("library")},modifier=Modifier.fillMaxWidth()){Text("Khám phá thư viện cổ thư")}
    Text("Nội dung theo quan niệm cổ truyền, dùng để tham khảo.",fontSize=12.sp,color=Muted)
}
@Composable private fun Choice(label:String,options:List<String>,selected:Int,onChange:(Int)->Unit){
    var open by remember{mutableStateOf(false)}
    Text(label,color=Muted,fontSize=13.sp)
    Box{
        OutlinedButton(onClick={open=true},modifier=Modifier.fillMaxWidth()){Text(options[selected]+"   ▾")}
        DropdownMenu(expanded=open,onDismissRequest={open=false},modifier=Modifier.heightIn(max=320.dp)){
            options.forEachIndexed{index,option->DropdownMenuItem(text={Text(option)},onClick={onChange(index);open=false})}
        }
    }
}
@Composable private fun WeightScreen(initial:BirthProfile?,openSource:(Int)->Unit){
    Header("Cân xương luận số","Sách Coi Số · trang in 7–17")
    var year by rememberSaveable{mutableIntStateOf(0)}
    var month by rememberSaveable{mutableIntStateOf(0)}
    var day by rememberSaveable{mutableIntStateOf(0)}
    var hour by rememberSaveable{mutableIntStateOf(0)}
    var leap by rememberSaveable{mutableStateOf(false)}
    var result by rememberSaveable{mutableStateOf(false)}
    var solarMode by rememberSaveable{mutableStateOf(true)}
    var birthDay by rememberSaveable{mutableStateOf(initial?.day?:LocalDate.of(1990,1,1).toEpochDay())}
    var hh by rememberSaveable{mutableIntStateOf(initial?.hour?:12)}
    var mm by rememberSaveable{mutableIntStateOf(initial?.minute?:0)}
    var useLapXuan by rememberSaveable{mutableStateOf(true)}
    val birth=LocalDate.ofEpochDay(birthDay)
    val birthTime=java.time.LocalTime.of(hh,mm)
    val lunar=remember(birth){VietCalendar.fromSolar(birth)}
    val selectedYear=if(solarMode)VietCalendar.yearIndex(if(useLapXuan)VietCalendar.solarYear(birth.atTime(birthTime)) else lunar.year)else year
    val selectedMonth=if(solarMode)lunar.month else month+1
    val selectedDay=if(solarMode)lunar.day else day+1
    val selectedHour=if(solarMode)VietCalendar.hourBranch(birthTime)else hour
    val selectedLeap=if(solarMode)lunar.leap else leap
    Panel{
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
            FilterChip(selected=solarMode,onClick={solarMode=true;result=false},label={Text("Ngày dương")})
            FilterChip(selected=!solarMode,onClick={solarMode=false;result=false},label={Text("Nhập âm lịch")})
        }
        if(solarMode){
            ProfilePicker{p->birthDay=p.day;hh=p.hour;mm=p.minute;result=false}
            Text("Ngày sinh dương lịch",color=Muted)
            SolarPicker(birth){birthDay=it.toEpochDay();result=false}
            Text("Giờ sinh (giờ Việt Nam)",color=Muted)
            BirthTimePicker(hh,mm){h,m->hh=h;mm=m;result=false}
            Text("Âm lịch: "+lunar.label(),color=Gold)
            Row(verticalAlignment=Alignment.CenterVertically){
                Checkbox(useLapXuan,{useLapXuan=it;result=false})
                Text("Lấy năm can chi theo Lập Xuân (cổ thư)")
            }
            Text("Năm dùng để tính: "+ClassicEngine.years[selectedYear],color=Muted,fontSize=13.sp)
            Text("Nếu sinh sát thời điểm giao tiết hoặc trước 1976, cần đối chiếu và nhập âm lịch thủ công.",color=Muted,fontSize=12.sp)
        }else{
            Choice("Năm sinh (can chi)",ClassicEngine.years,year){year=it;result=false}
            Choice("Tháng âm lịch",List(12){"Tháng ${it+1}"},month){month=it;result=false}
            Row(verticalAlignment=Alignment.CenterVertically){Checkbox(checked=leap,onCheckedChange={leap=it;result=false});Text("Tháng nhuận")}
            Choice("Ngày âm lịch",List(30){"Ngày ${it+1}"},day){day=it;result=false}
            Choice("Giờ sinh",ClassicEngine.branches,hour){hour=it;result=false}
        }
        Button(onClick={result=true},modifier=Modifier.fillMaxWidth()){Text("Luận số")}
    }
    if(result){
        val w=ClassicEngine.weight(selectedYear,selectedMonth,selectedDay,selectedHour,selectedLeap)
        Panel{
            Text("TỔNG TRỌNG LƯỢNG",color=Muted,fontSize=12.sp)
            Text(ClassicEngine.display(w.total),fontSize=32.sp,color=Gold,fontWeight=FontWeight.Bold)
            listOf("Năm" to w.year,"Tháng" to w.month,"Ngày" to w.day,"Giờ" to w.hour).forEach{(label,n)->
                Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){Text(label);Text(ClassicEngine.display(n),color=Gold)}
            }
            HorizontalDivider()
            val excerpt=ClassicEngine.excerpts[w.total]
            if(excerpt!=null){
                Text("Trích nguyên văn cổ thư",color=Gold)
                Text("“"+excerpt.text+"…”")
                Text("Sách Coi Số, trang in ${excerpt.page}. Trích đoạn, chưa phải toàn văn.",fontSize=12.sp,color=Muted)
            }
            val entry=WeightSource.find(w.total)
            if(entry!=null){
                Text("Lời tổng đoán · trang in ${entry.printedPage}",color=Gold)
                OutlinedButton(onClick={openSource(entry.pdfPage)},modifier=Modifier.fillMaxWidth()){Text("Xem nguyên văn cổ thư")}
            }else Text("Tổng này không có mục tương ứng trong ấn bản.",color=Muted)
        }
    }
}
@Composable private fun LibraryScreen(open:(SourceBook)->Unit,openIndex:()->Unit,openAtlas:()->Unit,openDream:()->Unit,openOracle:()->Unit){
    Header("Thư viện cổ thư","Tướng Mạng Mộng Bốc – Yếu Pháp Lập Thành")
    listOf(
        "01  ·  Sách Coi Số" to "56 trang PDF. Can chi, tiết khí, cân xương, phép đo tay.",
        "02  ·  Sách Coi Tướng" to "76 trang PDF. Bộ vị, tam đình, ngũ nhạc, 12 cung, nốt ruồi và vân tay.",
        "03  ·  Sách Đoán Mộng" to "58 trang PDF. 27 nhóm mộng; lời dặn và khảo về nghĩa mộng.",
        "04  ·  Sách Coi Bói" to "98 trang PDF. Phép cầu tài chiêm vận và 125 quẻ ngũ sắc."
    ).forEachIndexed{i,(title,description)->Panel{
        Text(title,color=Gold,fontSize=19.sp);Text(description)
        Text("Huyền Mặc Đạo Nhân · Tín Đức Thư Xã",color=Muted,fontSize=12.sp)
        OutlinedButton(onClick={open(SourceBook.entries[i])},modifier=Modifier.fillMaxWidth()){Text("Đọc bản gốc")}
        if(i==0)TextButton(onClick=openIndex){Text("50 mục lời tổng đoán ›")}
        if(i==1)TextButton(onClick=openAtlas){Text("Bản đồ & tra cứu nhân tướng ›")}
        if(i==2)TextButton(onClick=openDream){Text("27 nhóm giải mộng ›")}
        if(i==3)TextButton(onClick=openOracle){Text("125 quẻ ngũ sắc ›")}
    }}
    Text("Giữ nguyên lời cổ thư khi số hóa; chú giải (nếu có) được ghi riêng. Các lời đoán phản ánh quan niệm cổ truyền, không phải kết luận khoa học.",color=Muted,fontSize=13.sp)
}
@Composable private fun SettingsScreen(initialRelease:Release?){
    Header("Cài đặt","Huyền Cơ v"+BuildConfig.VERSION_NAME)
    val context=LocalContext.current
    val scope=rememberCoroutineScope()
    var busy by remember{mutableStateOf(false)}
    var message by remember{mutableStateOf("")}
    var release by remember(initialRelease){mutableStateOf(initialRelease)}
    Panel{
        Text("Cập nhật ứng dụng",color=Gold,fontSize=20.sp)
        Text("Kiểm tra phiên bản chính thức từ GitHub.",color=Muted)
        Button(enabled=!busy,onClick={
            busy=true;message="";release=null;scope.launch{
                try{release=Updater.check();message=if(release==null)"Không có bản phát hành mới." else "Đã tìm thấy "+release!!.tag}
                catch(e:Exception){message=e.message?:"Không thể kiểm tra"}
                finally{busy=false}
            }
        },modifier=Modifier.fillMaxWidth()){Text(if(busy)"Đang xử lý…" else "Kiểm tra cập nhật")}
        if(message.isNotBlank())Text(message)
        release?.let{r->
            Text(r.notes.take(1200),color=Muted)
            Button(enabled=!busy,onClick={
                if(!context.packageManager.canRequestPackageInstalls()){
                    context.startActivity(Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,Uri.parse("package:"+context.packageName)))
                    message="Cho phép cài ứng dụng từ nguồn này, rồi bấm tải lại."
                }else{
                    busy=true;scope.launch{
                        try{val file=Updater.download(context,r);Updater.install(context,file);message="Hãy xác nhận cài đặt trong Android."}
                        catch(e:Exception){message=e.message?:"Không thể cập nhật"}
                        finally{busy=false}
                    }
                }
            },modifier=Modifier.fillMaxWidth()){Text("Tải và cài "+r.tag)}
        }
    }
    Panel{Text("Thông tin");Text("Ứng dụng tra cứu ngoại tuyến. Kết nối mạng chỉ cần cho chức năng kiểm tra và tải bản cập nhật.",color=Muted)}
}
