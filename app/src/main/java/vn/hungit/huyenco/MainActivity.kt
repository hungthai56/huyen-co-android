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

private val Ink=Color(0xFF10241F)
private val Jade=Color(0xFF20382F)
private val Gold=Color(0xFFD8B779)
private val Paper=Color(0xFFF4E8D2)
private val Muted=Color(0xFFB2C1AF)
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
    BackHandler(page!="home"){page="home"}
    Scaffold(containerColor=Ink,bottomBar={
        NavigationBar(containerColor=Jade){
            listOf(Triple("home","⌂","Trang chủ"),Triple("library","冊","Cổ thư"),Triple("settings","⚙","Cài đặt")).forEach{(id,symbol,label)->
                NavigationBarItem(selected=page==id,onClick={page=id},icon={Text(symbol,fontSize=22.sp)},label={Text(label)})
            }
        }
    }){padding->
        Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(horizontal=20.dp,vertical=18.dp),verticalArrangement=Arrangement.spacedBy(16.dp)){
            if(page!="home")TextButton(onClick={page="home"}){Text("‹ Trang chủ")}
            when(page){
                "home"->Home{page=it}
                "weight"->WeightScreen()
                "cast"->CastScreen()
                "library"->LibraryScreen()
                "settings"->SettingsScreen(offeredRelease)
            }
        }
    }
}
@Composable private fun Panel(content:@Composable ColumnScope.()->Unit){
    Card(colors=CardDefaults.cardColors(containerColor=Jade),shape=RoundedCornerShape(20.dp),modifier=Modifier.fillMaxWidth()){
        Column(Modifier.padding(18.dp),verticalArrangement=Arrangement.spacedBy(9.dp),content=content)
    }
}
@Composable private fun Header(title:String,subtitle:String){
    Text(title,color=Gold,fontSize=30.sp,fontWeight=FontWeight.SemiBold)
    Text(subtitle,color=Muted,fontSize=14.sp)
}
@Composable private fun Home(go:(String)->Unit){
    Header("HUYỀN CƠ","Tinh hoa huyền học phương Đông")
    Panel{
        Text("今日   ·   HÔM NAY",color=Gold,fontSize=12.sp)
        Text(LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, dd/MM/yyyy",Locale("vi","VN"))),fontSize=21.sp)
        Text("Khám phá cổ thư, hiểu thêm phong tục.",color=Muted)
    }
    Text("Khám phá",fontSize=21.sp,fontWeight=FontWeight.Medium)
    Panel{
        Text("秤 骨",color=Gold,fontSize=27.sp)
        Text("Cân xương luận số",fontSize=21.sp)
        Text("Tính theo năm, tháng, ngày và giờ sinh âm lịch.",color=Muted)
        Button(onClick={go("weight")},modifier=Modifier.fillMaxWidth()){Text("Xem cân xương")}
    }
    Panel{
        Text("五 色",color=Gold,fontSize=27.sp)
        Text("Ngũ sắc chiêm vận",fontSize=21.sp)
        Text("Mô phỏng phép gieo ba lượt theo Sách Coi Bói.",color=Muted)
        Button(onClick={go("cast")},modifier=Modifier.fillMaxWidth()){Text("Gieo quẻ")}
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
@Composable private fun WeightScreen(){
    Header("Cân xương luận số","Sách Coi Số · trang in 7–9")
    var year by rememberSaveable{mutableIntStateOf(0)}
    var month by rememberSaveable{mutableIntStateOf(0)}
    var day by rememberSaveable{mutableIntStateOf(0)}
    var hour by rememberSaveable{mutableIntStateOf(0)}
    var leap by rememberSaveable{mutableStateOf(false)}
    var result by remember{mutableStateOf<ClassicEngine.Weight?>(null)}
    Panel{
        Choice("Năm sinh (can chi)",ClassicEngine.years,year){year=it;result=null}
        Choice("Tháng âm lịch",List(12){"Tháng ${it+1}"},month){month=it;result=null}
        Row(verticalAlignment=Alignment.CenterVertically){Checkbox(checked=leap,onCheckedChange={leap=it;result=null});Text("Tháng nhuận")}
        Choice("Ngày âm lịch",List(30){"Ngày ${it+1}"},day){day=it;result=null}
        Choice("Giờ sinh",ClassicEngine.branches,hour){hour=it;result=null}
        Text("Chọn can chi và ngày âm lịch đã biết. Chưa tự chuyển đổi dương lịch.",fontSize=12.sp,color=Muted)
        Button(onClick={result=ClassicEngine.weight(year,month+1,day+1,hour,leap)},modifier=Modifier.fillMaxWidth()){Text("Luận số")}
    }
    result?.let{w->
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
            }else Text("Lời tổng đoán tương ứng chưa được số hóa.",color=Muted)
        }
    }
}
@Composable private fun CastScreen(){
    Header("Ngũ sắc chiêm vận","Sách Coi Bói · trang in 180–183")
    var cast by remember{mutableStateOf(emptyList<Int>())}
    val colors=listOf(Color(0xFFAD4646),Color(0xFFE0B64C),Color(0xFF4C9876),Color(0xFFF1EDE1),Color(0xFF202020))
    Panel{
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceEvenly){
            repeat(3){i->
                val v=cast.getOrNull(i)
                Column(horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.spacedBy(8.dp)){
                    Box(Modifier.size(76.dp).background(v?.let{colors[it]}?:Ink,RoundedCornerShape(16.dp)),contentAlignment=Alignment.Center){
                        Text(v?.let{ClassicEngine.colors[it]}?:"?",color=if(v==1||v==3)Ink else Paper)
                    }
                    Text("Lần ${i+1}",fontSize=12.sp,color=Muted)
                }
            }
        }
        Button(onClick={cast=if(cast.size==3)emptyList()else cast+ClassicEngine.cast()},modifier=Modifier.fillMaxWidth()){Text(if(cast.size==3)"Gieo lại" else "Gieo lần ${cast.size+1}")}
        if(cast.size==3){
            Text(cast.joinToString(" · "){ClassicEngine.colors[it]},color=Gold,fontSize=20.sp)
            Text("Lời giải của tổ hợp này đang chờ đối chiếu cổ thư.",color=Muted)
        }
    }
    Panel{
        Text("Năm màu · Ngũ hành",color=Gold,fontSize=18.sp)
        ClassicEngine.colors.forEachIndexed{i,name->
            Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(12.dp)){
                Box(Modifier.size(18.dp).background(colors[i],RoundedCornerShape(9.dp)))
                Text(name);Spacer(Modifier.weight(1f));Text(ClassicEngine.elements[i],color=Muted)
            }
        }
        Text("Mỗi lượt chọn một màu ngẫu nhiên. Ba lượt tạo 125 tổ hợp có thứ tự.",fontSize=12.sp,color=Muted)
    }
}
@Composable private fun LibraryScreen(){
    Header("Thư viện cổ thư","Tướng Mạng Mộng Bốc – Yếu Pháp Lập Thành")
    listOf(
        "01  ·  Sách Coi Số" to "56 trang PDF. Can chi, tiết khí, cân xương, phép đo tay.",
        "02  ·  Sách Coi Tướng" to "76 trang PDF. Bộ vị, tam đình, ngũ nhạc, 12 cung, nốt ruồi và vân tay.",
        "03  ·  Sách Đoán Mộng" to "58 trang PDF. 27 nhóm mộng; lời dặn và khảo về nghĩa mộng.",
        "04  ·  Sách Coi Bói" to "98 trang PDF. Phép cầu tài chiêm vận và 125 quẻ ngũ sắc."
    ).forEach{(title,description)->Panel{Text(title,color=Gold,fontSize=19.sp);Text(description);Text("Huyền Mặc Đạo Nhân · Tín Đức Thư Xã",color=Muted,fontSize=12.sp)}}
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
