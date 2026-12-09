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
    val stateHolder=androidx.compose.runtime.saveable.rememberSaveableStateHolder()
    var featureBack by rememberSaveable{mutableStateOf("home")}
    val roots=listOf("home","calendar","explore","library","personal")
    LaunchedEffect(page){if(page !in roots&&FeatureCatalog.find(page)==null)page="library"}
    val base=page.substringBefore(":")
    val sub=page.substringAfter(":","").takeIf{it.isNotEmpty()}
    fun go(route:String){
        if(page in roots)featureBack=page
        if(route.substringBefore(":")=="auspicious"){auspiciousDay=null;auspiciousBack=featureBack}
        if(route.substringBefore(":")=="weight"){profileId=null;profileLaunch++}
        page=if(route in roots||FeatureCatalog.find(route)!=null)route else "library"
    }
    fun back(){
        page=when(base){
            "index"->if(featureBack=="explore")"explore" else "library"
            "auspicious"->auspiciousBack
            else->if(page in roots)"home" else featureBack
        }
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
            listOf(Triple("home","home","Trang chủ"),Triple("calendar","calendar","Lịch"),Triple("explore","grid","Khám phá"),Triple("library","book","Nội dung"),Triple("personal","person","Cá nhân")).forEach{(id,symbol,label)->
                val active=if(page in roots)page==id else featureBack==id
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
                    "explore"->ExploreScreen(::go)
                    "weight"->key(profileLaunch){WeightScreen(profile)}
                    "calendar"->CalendarScreen{d->auspiciousDay=d.toEpochDay();auspiciousBack="calendar";page="auspicious:WEDDING"}
                    "auspicious"->key(auspiciousDay){ClassicalDayScreen(auspiciousDay,sub)}
                    "elements"->ElementsScreen()
                    "classicaldestiny"->DaiDiecDestinyScreen()
                    "fengshui"->FengShuiScreen(sub)
                    "index"->WeightIndexScreen()
                    "cast"->OracleScreen()
                    "dream"->DreamScreen()
                    "library"->CoverageScreen(::go)
                    "personal"->PersonalScreen({p->profileId=p.id;profileLaunch++;featureBack="personal";page="weight"},{d->auspiciousDay=d;auspiciousBack="personal";page="auspicious:WEDDING"})
                    "settings"->SettingsScreen(offeredRelease)
                    else->UnavailableFeature("Nội dung đang phát triển")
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
@Composable private fun WeightScreen(initial:BirthProfile?){
    Header("Cân xương chuyên sâu","Đối chiếu Sách Coi Số và Đại Diệc Toàn Bộ")
    WeightGuide()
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
        val other=DaiDiecWeight.weight(selectedYear,selectedMonth,selectedDay,selectedHour,selectedLeap)
        Panel{
            Text("Thông tin dùng để luận",color=Gold,fontSize=20.sp)
            Text(ClassicEngine.years[selectedYear]+" · Ngày "+selectedDay+" tháng "+selectedMonth+(if(selectedLeap)" nhuận" else "")+" · Giờ "+ClassicEngine.branches[selectedHour])
            if(solarMode)Text("Dương lịch: "+birth.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))+" · "+birthTime+" · "+if(useLapXuan)"Năm theo Lập Xuân" else "Năm âm lịch",color=Muted,fontSize=13.sp)
            if(selectedLeap)Text("Sách Coi Số: dùng trọng lượng tháng "+(if(selectedDay>15)selectedMonth%12+1 else selectedMonth)+"; Đại Diệc chưa có quy ước tháng nhuận.",color=Muted)
            HorizontalDivider()
            Text("Đối chiếu hai bảng cân lượng",color=Gold,fontSize=18.sp)
            Row(Modifier.fillMaxWidth()){
                Text("Thành phần",Modifier.weight(1f),fontSize=12.sp,color=Muted)
                Text("Coi Số",Modifier.weight(1f),fontSize=12.sp,color=Muted)
                Text("Đại Diệc",Modifier.weight(1f),fontSize=12.sp,color=Muted)
            }
            listOf(Triple("Năm",w.year,other?.year),Triple("Tháng",w.month,other?.month),Triple("Ngày",w.day,other?.day),Triple("Giờ",w.hour,other?.hour),Triple("Tổng",w.total,other?.total)).forEach{(label,first,second)->
                Row(Modifier.fillMaxWidth()){
                    Text(label,Modifier.weight(1f))
                    Text(first.toString()+" chỉ",Modifier.weight(1f),color=Gold)
                    Text(second?.let{it.toString()+" chỉ"}?:"—",Modifier.weight(1f),color=if(second!=null&&second!=first)UiPalette.bad else Gold)
                }
            }
            if(other!=null){
                val dif=other.total-w.total
                Text(if(dif==0)"Cùng tổng lượng chỉ, nhưng lời luận của hai sách vẫn độc lập." else "Chênh lệch: "+kotlin.math.abs(dif)+" chỉ. Đại Diệc "+(if(dif>0)"cao hơn" else "thấp hơn")+". Không lấy trung bình.",color=Muted)
            }
        }
        Panel{
            WeightReadingContent(w.total,false)
        }
        Panel{
            if(other==null){
                Text("Đại Diệc Toàn Bộ · Bài 7",color=Gold,fontSize=20.sp)
                Text("Chưa áp dụng cho tháng nhuận",color=Muted)
                Text("Bài 7 không ghi quy ước tháng nhuận; không tự dùng cách tính của Sách Coi Số.")
            }else WeightReadingContent(other.total,true)
        }
        DetailDisclosure("Cách đọc kết quả và hai phương pháp"){
            Text("Cân lượng là phép cộng bốn trọng lượng năm, tháng, ngày, giờ (đơn vị chỉ). 10 chỉ là 1 lượng. Không phải cân nặng thật của cơ thể.")
            Text("Sách Coi Số tr. 7–9: Giáp Tý, tháng Giêng, ngày mùng một, giờ Tý: 12 + 6 + 5 + 16 = 39 chỉ.")
            Text("Đại Diệc Toàn Bộ bài 7 tr. 14–15: Bính Thân, tháng sáu, ngày 28, giờ Sửu: 5 + 16 + 8 + 6 = 35 chỉ. Ví dụ in ghi 3 giờ rưỡi là giờ Sửu; không tự đổi quy ước của sách. Có thể nhập chi giờ thủ công.")
            Text("Mỗi lời luận được diễn ý riêng theo đúng mục lượng chỉ của sách. Không lấy tổng cao hơn làm mặc định tốt hơn, không suy ra tuổi thọ, tuổi cưới, bệnh tật hay nghi thức khi đoạn sách không nêu.")
        }
    }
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
    LegacyStoragePanel()
    Panel{Text("Thông tin");Text("Nội dung tra cứu nằm trong ứng dụng. Kết nối mạng chỉ dùng để kiểm tra và tải bản cập nhật.",color=Muted)}
}

@Composable private fun LegacyStoragePanel(){
    val context=LocalContext.current
    val dir=java.io.File(context.filesDir,"sources")
    var revision by remember{mutableIntStateOf(0)}
    val old=remember(revision){dir.listFiles()?.filter{it.isFile&&it.extension.equals("pdf",ignoreCase=true)}.orEmpty()}
    if(old.isNotEmpty()){
        var confirm by remember{mutableStateOf(false)}
        var error by remember{mutableStateOf("")}
        Panel{
            Text("Dọn bản sao tài liệu cũ",color=Gold)
            Text("Có ${old.size} bản sao trong bộ nhớ riêng của ứng dụng. Có thể xóa để giải phóng dung lượng; không ảnh hưởng hồ sơ, nhật ký hoặc tài liệu gốc bên ngoài.",color=Muted)
            OutlinedButton(onClick={confirm=true},modifier=Modifier.fillMaxWidth()){Text("Dọn bản sao cũ")}
            if(error.isNotBlank())Text(error,color=Muted)
        }
        if(confirm)AlertDialog(onDismissRequest={confirm=false},title={Text("Xóa bản sao cũ?")},text={Text("Chỉ xóa các bản sao đã nhập trong Huyền Cơ. Hãy chắc chắn bạn còn bản gốc nếu cần.")},confirmButton={TextButton(onClick={
            val failed=old.count{!it.delete()};error=if(failed>0)"Không xóa được ${failed} tệp." else "";revision++;confirm=false
        }){Text("Xóa bản sao")}},dismissButton={TextButton(onClick={confirm=false}){Text("Hủy")}})
    }
}
