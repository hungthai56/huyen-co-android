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
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

class MainActivity:ComponentActivity(){
    override fun onCreate(savedInstanceState:Bundle?){
        super.onCreate(savedInstanceState)
        initPalette(this)
        setContent{
            CommercialTheme{
                val dark=UiPalette.dark
                SideEffect{
                    androidx.core.view.WindowCompat.getInsetsController(window,window.decorView).apply{
                        isAppearanceLightStatusBars=!dark
                        isAppearanceLightNavigationBars=!dark
                    }
                }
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
    var featureBack by rememberSaveable{mutableStateOf("home")}
    val roots=listOf("home","calendar","explore","library","personal")
    val base=page.substringBefore(":")
    val sub=page.substringAfter(":","").takeIf{it.isNotEmpty()}
    fun go(route:String){
        if(page in roots)featureBack=page
        if(route.substringBefore(":")=="auspicious"){auspiciousDay=null;auspiciousBack=featureBack}
        if(route.substringBefore(":") in listOf("weight","destiny")){profileId=null;profileLaunch++}
        page=route
    }
    fun back(){
        page=when(base){
            "source"->sourceBack
            "index"->if(featureBack=="explore")"explore" else "library"
            "auspicious"->auspiciousBack
            else->if(page in roots)"home" else featureBack
        }
    }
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
    BackHandler(page!="home"){back()}
    Scaffold(containerColor=Ink,bottomBar={
        NavigationBar(containerColor=Jade,tonalElevation=0.dp){
            listOf(Triple("home","home","Trang chủ"),Triple("calendar","calendar","Lịch"),Triple("explore","grid","Khám phá"),Triple("library","book","Cổ thư"),Triple("personal","person","Cá nhân")).forEach{(id,symbol,label)->
                val active=if(page in roots)page==id else if(base=="source"&&sourceBack in roots)sourceBack==id else featureBack==id
                val iconColor by androidx.compose.animation.animateColorAsState(if(active)Gold else Muted,label="navigationTint")
                NavigationBarItem(selected=active,onClick={page=id;featureBack=id},
                    icon={AppIcon(symbol,color=iconColor)},label={Text(label,fontSize=10.sp)},
                    colors=NavigationBarItemDefaults.colors(indicatorColor=Gold.copy(alpha=.13f),selectedTextColor=Gold,unselectedTextColor=Muted))
            }
        }
    }){padding->
        stateHolder.SaveableStateProvider(page){
            Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(horizontal=16.dp,vertical=14.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
                if(page !in roots)Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically){
                    IconButton(onClick={back()},modifier=Modifier.semantics{contentDescription="Quay lại"}){AppIcon("back")}
                    Text("Quay lại",color=Muted,style=MaterialTheme.typography.labelLarge)
                }
                when(base){
                    "home"->CommercialHome(::go)
                    "explore"->ExploreScreen(::go){b,p->openSource(b,p,"explore")}
                    "weight"->key(profileLaunch){WeightScreen(profile){openSource(SourceBook.SO,it,page)}}
                    "calendar"->CalendarScreen{d->auspiciousDay=d.toEpochDay();auspiciousBack="calendar";page="auspicious:GENERAL"}
                    "auspicious"->key(auspiciousDay){ClassicalDayScreen(auspiciousDay,sub)}
                    "elements"->ElementsScreen()
                    "destiny"->UnverifiedChartScreen{go("classicaldestiny")}
                    "classicaldestiny"->DaiDiecDestinyScreen()
                    "fengshui"->FengShuiScreen(sub){openSource(SourceBook.BOI,it,page)}
                    "physiognomy"->PhysiognomyScreen(sub){openSource(SourceBook.TUONG,it,page)}
                    "index"->WeightIndexScreen{openSource(SourceBook.SO,it,page)}
                    "source"->key(bookName,sourcePage){SourceReader(SourceBook.valueOf(bookName),sourcePage)}
                    "cast"->OracleScreen{openSource(SourceBook.BOI,it,page)}
                    "dream"->DreamScreen{openSource(SourceBook.MONG,it,page)}
                    "library"->LibraryScreen({b->openSource(b,1,"library")},{go("index")},{go("physiognomy:FACE")},{go("dream")},{go("cast")})
                    "personal"->PersonalScreen({b,p->openSource(b,p,"personal")},{p->profileId=p.id;profileLaunch++;featureBack="personal";page="destiny:0"},{p->profileId=p.id;profileLaunch++;featureBack="personal";page="weight"},{d->auspiciousDay=d;auspiciousBack="personal";page="auspicious:GENERAL"})
                    "settings"->SettingsScreen(offeredRelease)
                }
            }
        }
    }
}
@Composable internal fun Panel(content:@Composable ColumnScope.()->Unit){
    Card(colors=CardDefaults.cardColors(containerColor=Jade),shape=RoundedCornerShape(18.dp),border=androidx.compose.foundation.BorderStroke(1.dp,UiPalette.outline),modifier=Modifier.fillMaxWidth()){
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp),content=content)
    }
}
@Composable internal fun Header(title:String,subtitle:String){
    Text(title,color=Paper,style=MaterialTheme.typography.headlineSmall)
    Text(subtitle,color=Muted,fontSize=14.sp)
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
    Header("Cân xương luận số","Đối chiếu Sách Coi Số và Đại Diệc Toàn Bộ")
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
                Text("Lấy năm Can Chi theo Lập Xuân (quy ước nhập liệu)")
            }
            Text("Năm dùng để tính: "+ClassicEngine.years[selectedYear]+" · Giờ "+ClassicEngine.branches[selectedHour],color=Muted,fontSize=13.sp)
            Text("Hai sách dùng cùng Can Chi, tháng, ngày và chi giờ đã chọn để đối chiếu. Nếu giờ cổ thư khác giờ đồng hồ, hãy chọn Nhập âm lịch và nhập chi giờ theo sách.",color=Muted,fontSize=12.sp)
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
            Text("SÁCH COI SỐ · tr. 7–17",color=Muted,fontSize=12.sp)
            Text(ClassicEngine.display(w.total),fontSize=32.sp,color=Gold,fontWeight=FontWeight.Bold)
            listOf("Năm" to w.year,"Tháng" to w.month,"Ngày" to w.day,"Giờ" to w.hour).forEach{(label,n)->
                Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){Text(label);Text(ClassicEngine.display(n),color=Gold)}
            }
            HorizontalDivider()
            val reading=WeightReadings.find(w.total)
            if(reading!=null){
                Text("Lời tổng đoán theo cổ thư",color=Gold,fontSize=20.sp)
                Text(reading,style=MaterialTheme.typography.bodyLarge)
                Text("Lược giải theo Sách Coi Số, mục "+(w.total-21)+". Ý cát hung của sách được giữ lại; đây là quan niệm truyền thống.",fontSize=12.sp,color=Muted)
            }
            val entry=WeightSource.find(w.total)
            if(entry!=null){
                Text("Lời tổng đoán · trang in ${entry.printedPage}",color=Gold)
                OutlinedButton(onClick={openSource(entry.pdfPage)},modifier=Modifier.fillMaxWidth()){Text("Xem nguyên văn cổ thư")}
            }else Text("Tổng này không có mục tương ứng trong ấn bản.",color=Muted)
        }
        val other=DaiDiecWeight.weight(selectedYear,selectedMonth,selectedDay,selectedHour,selectedLeap)
        Panel{
            Text("ĐẠI DIỆC TOÀN BỘ · BÀI 7",color=Muted,fontSize=12.sp)
            if(other==null){
                Text("Chưa áp dụng cho tháng nhuận",color=Gold,fontSize=20.sp)
                Text("Bài 7 không ghi cách xử lý tháng nhuận. Không lấy quy tắc của Sách Coi Số để thay thế.",color=Muted)
            }else{
                Text(ClassicEngine.display(other.total),fontSize=32.sp,color=Gold,fontWeight=FontWeight.Bold)
                listOf(Triple("Năm",w.year,other.year),Triple("Tháng",w.month,other.month),Triple("Ngày",w.day,other.day),Triple("Giờ",w.hour,other.hour)).forEach{(label,first,second)->
                    Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
                        Text(label)
                        Text(ClassicEngine.display(second)+if(first!=second)" (khác Sách Coi Số: "+ClassicEngine.display(first)+")" else "",color=Gold,fontSize=13.sp)
                    }
                }
                HorizontalDivider()
                val reading=DaiDiecWeight.reading(other.total)
                if(reading!=null){
                    Text("Lời tổng đoán theo Đại Diệc Toàn Bộ",color=Gold,fontSize=20.sp)
                    Text(reading.summary,style=MaterialTheme.typography.bodyLarge)
                    Text("Lược giải Bài 7 · Số "+reading.total+" chỉ · tr. in "+reading.printedPage+" (PDF "+reading.pdfPage+").",color=Muted,fontSize=12.sp)
                }else Text("Tổng này nằm ngoài khoảng 22–71 chỉ có lời đoán trong sách.",color=Muted)
                Text("Bảng lượng chỉ: tr. in 14–15 (PDF 15–16).",color=Muted,fontSize=12.sp)
            }
        }
        DetailDisclosure("Vì sao hai sách có thể khác nhau?"){
            Text("Hai ấn bản có bảng trọng lượng và lời tổng đoán riêng. Không lấy tổng trung bình, không trộn lời giải. Cùng số chỉ vẫn có thể có lời đoán khác nhau. Đây là các lời luận cổ truyền, không phải dự báo được kiểm chứng.",color=Muted)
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
    AppearancePanel()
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
