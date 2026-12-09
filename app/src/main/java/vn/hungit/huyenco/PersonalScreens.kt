package vn.hungit.huyenco

import android.content.Context
import android.content.Intent
import android.provider.CalendarContract
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.ZoneOffset

@Composable internal fun ProfilePicker(onPick:(BirthProfile)->Unit){
    val context=LocalContext.current
    val profiles=remember(context){runCatching{PersonalStore(context).profiles()}.getOrDefault(emptyList())}
    var open by remember{mutableStateOf(false)}
    if(profiles.isNotEmpty())Box{
        OutlinedButton(onClick={open=true},modifier=Modifier.fillMaxWidth()){Text("Chọn hồ sơ đã lưu")}
        DropdownMenu(open,{open=false},modifier=Modifier.heightIn(max=340.dp)){
            profiles.forEach{p->DropdownMenuItem(text={Text(p.name)},onClick={open=false;onPick(p)})}
        }
    }
}
@Composable internal fun PersonalScreen(openSource:(SourceBook,Int)->Unit,openChart:(BirthProfile)->Unit,openWeight:(BirthProfile)->Unit,openDay:(Long)->Unit){
    Header("Cá nhân","Hồ sơ, sự kiện và thư viện của bạn")
    var tab by rememberSaveable{mutableIntStateOf(0)}
    val context=LocalContext.current
    val store=remember(context){PersonalStore(context)}
    listOf(listOf("Hồ sơ","Sự kiện"),listOf("Yêu thích","Sao lưu")).forEachIndexed{r,row->
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(8.dp)){
            row.forEachIndexed{i,label->val n=r*2+i;FilterChip(tab==n,{tab=n},{Text(label)},modifier=Modifier.weight(1f))}
        }
    }
    when(tab){
        0->Profiles(store,openChart,openWeight)
        1->Events(store,openDay)
        2->Bookmarks(store,openSource)
        3->Backup(store)
    }
    if(tab==0){
        WidgetSetup()
    }
}
@Composable private fun WidgetSetup(){
    val context=LocalContext.current
    val manager=android.appwidget.AppWidgetManager.getInstance(context)
    var message by remember{mutableStateOf("")}
    Panel{
        Text("Widget lịch âm",color=Gold,fontSize=20.sp)
        Text("Xem lịch âm, can chi và giờ hoàng đạo ngay trên màn hình chính.",color=Muted)
        if(manager.isRequestPinAppWidgetSupported)OutlinedButton(onClick={
            val ok=runCatching{manager.requestPinAppWidget(android.content.ComponentName(context,LunarWidget::class.java),null,null)}.getOrDefault(false)
            message=if(ok)"Xác nhận thêm widget trên màn hình điện thoại." else "Hãy thêm widget từ menu màn hình chính."
        },modifier=Modifier.fillMaxWidth()){Text("Thêm widget")}
        else Text("Nhấn giữ màn hình chính → Widget → Huyền Cơ.",color=Muted)
        if(message.isNotBlank())Text(message,color=Muted,fontSize=12.sp)
    }
}
@Composable private fun Profiles(store:PersonalStore,openChart:(BirthProfile)->Unit,openWeight:(BirthProfile)->Unit){
    var rev by remember{mutableIntStateOf(0)}
    val loaded=remember(rev){runCatching{store.profiles()}}
    if(loaded.isFailure){Text("Không đọc được hồ sơ. Dữ liệu không bị ghi đè.");return}
    val profiles=loaded.getOrThrow()
    var editing by rememberSaveable{mutableStateOf<String?>(null)}
    var name by rememberSaveable{mutableStateOf("")}
    var day by rememberSaveable{mutableStateOf(LocalDate.of(1990,1,1).toEpochDay())}
    var h by rememberSaveable{mutableIntStateOf(12)}
    var m by rememberSaveable{mutableIntStateOf(0)}
    var male by rememberSaveable{mutableStateOf(true)}
    var remove by rememberSaveable{mutableStateOf<String?>(null)}
    var error by remember{mutableStateOf("")}
    fun edit(p:BirthProfile?){editing=p?.id?:"";name=p?.name?:"";day=p?.day?:LocalDate.of(1990,1,1).toEpochDay();h=p?.hour?:12;m=p?.minute?:0;male=p?.male?:true}
    Button(onClick={edit(null)},modifier=Modifier.fillMaxWidth()){Text("Thêm hồ sơ")}
    if(editing!=null)Panel{
        OutlinedTextField(name,{name=it.take(100)},label={Text("Tên hồ sơ")},singleLine=true,modifier=Modifier.fillMaxWidth())
        SolarPicker(LocalDate.ofEpochDay(day)){day=it.toEpochDay()}
        BirthTimePicker(h,m){a,b->h=a;m=b}
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
            FilterChip(male,{male=true},{Text("Nam")})
            FilterChip(!male,{male=false},{Text("Nữ")})
        }
        Text("Ngày giờ sinh theo UTC+7, dùng cho các phép tính truyền thống.",color=Muted,fontSize=12.sp)
        Row{Button(enabled=name.isNotBlank(),onClick={
            try{store.saveProfile(BirthProfile(editing!!.ifEmpty{PersonalStore.newId()},name.trim(),day,h,m,male));editing=null;rev++;error=""}
            catch(e:Exception){error=e.message?:"Không lưu được"}
        }){Text("Lưu hồ sơ")};TextButton(onClick={editing=null}){Text("Hủy")}}
    }
    if(error.isNotBlank())Text(error,color=MaterialTheme.colorScheme.error)
    profiles.forEach{p->Panel{
        Text(p.name,color=Gold,fontSize=20.sp)
        Text(LocalDate.ofEpochDay(p.day).toString()+" · "+"%02d:%02d".format(p.hour,p.minute)+" · "+if(p.male)"Nam" else "Nữ",color=Muted)
        Row{TextButton(onClick={openChart(p)}){Text("Lá số")};TextButton(onClick={openWeight(p)}){Text("Cân xương")}}
        Row{TextButton(onClick={edit(p)}){Text("Sửa")};TextButton(onClick={remove=p.id}){Text("Xóa")}}
    }}
    if(remove!=null)AlertDialog(onDismissRequest={remove=null},title={Text("Xóa hồ sơ?")},text={Text("Chỉ xóa hồ sơ đã lưu.")},confirmButton={TextButton(onClick={
        runCatching{store.removeProfile(remove!!)}.onSuccess{rev++}.onFailure{error=it.message?:"Không xóa được"};remove=null
    }){Text("Xóa")}},dismissButton={TextButton(onClick={remove=null}){Text("Hủy")}})
}
internal fun addToDeviceCalendar(context:Context,e:SavedEvent){
    val start=LocalDate.ofEpochDay(e.day).atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli()
    val intent=Intent(Intent.ACTION_INSERT,CalendarContract.Events.CONTENT_URI)
        .putExtra(CalendarContract.Events.TITLE,e.title)
        .putExtra(CalendarContract.Events.DESCRIPTION,e.note)
        .putExtra(CalendarContract.EXTRA_EVENT_ALL_DAY,true)
        .putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME,start)
        .putExtra(CalendarContract.EXTRA_EVENT_END_TIME,start+86400000L)
    context.startActivity(intent)
}
@Composable private fun Events(store:PersonalStore,openDay:(Long)->Unit){
    val context=LocalContext.current
    var rev by remember{mutableIntStateOf(0)}
    val loaded=remember(rev){runCatching{store.events()}}
    if(loaded.isFailure){Text("Không đọc được sự kiện.");return}
    val events=loaded.getOrThrow()
    var editing by rememberSaveable{mutableStateOf<String?>(null)}
    var name by rememberSaveable{mutableStateOf("")}
    var day by rememberSaveable{mutableStateOf(todayVN().toEpochDay())}
    var note by rememberSaveable{mutableStateOf("")}
    var remove by rememberSaveable{mutableStateOf<String?>(null)}
    var error by remember{mutableStateOf("")}
    var filter by rememberSaveable{mutableStateOf(true)}
    fun edit(e:SavedEvent?){editing=e?.id?:"";name=e?.title?:"";day=e?.day?:todayVN().toEpochDay();note=e?.note?:""}
    Button(onClick={edit(null)},modifier=Modifier.fillMaxWidth()){Text("Thêm sự kiện")}
    if(editing!=null)Panel{
        OutlinedTextField(name,{name=it.take(100)},label={Text("Tên sự kiện")},modifier=Modifier.fillMaxWidth())
        SolarPicker(LocalDate.ofEpochDay(day)){day=it.toEpochDay()}
        OutlinedTextField(note,{note=it.take(1000)},label={Text("Ghi chú")},modifier=Modifier.fillMaxWidth())
        Row{Button(enabled=name.isNotBlank(),onClick={
            try{store.saveEvent(SavedEvent(editing!!.ifEmpty{PersonalStore.newId()},name.trim(),day,note,-1));editing=null;rev++;error=""}
            catch(e:Exception){error=e.message?:"Không lưu được"}
        }){Text("Lưu")};TextButton(onClick={editing=null}){Text("Hủy")}}
    }
    Row{FilterChip(filter,{filter=true},{Text("Sắp tới")});Spacer(Modifier.width(8.dp));FilterChip(!filter,{filter=false},{Text("Tất cả")})}
    if(error.isNotBlank())Text(error,color=MaterialTheme.colorScheme.error)
    val visible=events.filter{!filter||it.day>=todayVN().toEpochDay()}
    if(visible.isEmpty())Text("Chưa có sự kiện.",color=Muted)
    visible.forEach{e->Panel{
        Text(e.title,color=Gold,fontSize=20.sp)
        Text(LocalDate.ofEpochDay(e.day).toString(),color=Muted)
        if(e.note.isNotBlank())Text(e.note)
        TextButton(onClick={openDay(e.day)}){Text("Xem ngày giờ")}
        OutlinedButton(onClick={runCatching{addToDeviceCalendar(context,e)}.onFailure{error="Không mở được ứng dụng lịch."}},modifier=Modifier.fillMaxWidth()){Text("Thêm vào lịch điện thoại / nhắc lịch")}
        Row{TextButton(onClick={edit(e)}){Text("Sửa")};TextButton(onClick={remove=e.id}){Text("Xóa")}}
    }}
    Text("Đặt thời gian nhắc trong ứng dụng Lịch của điện thoại và xác nhận lưu. Xóa trong Huyền Cơ không xóa bản sao bên Lịch.",fontSize=12.sp,color=Muted)
    if(remove!=null)AlertDialog(onDismissRequest={remove=null},title={Text("Xóa sự kiện?")},confirmButton={TextButton(onClick={
        runCatching{store.removeEvent(remove!!)}.onSuccess{rev++}.onFailure{error=it.message?:"Không xóa được"};remove=null
    }){Text("Xóa")}},dismissButton={TextButton(onClick={remove=null}){Text("Hủy")}})
}
@Composable private fun Bookmarks(store:PersonalStore,openSource:(SourceBook,Int)->Unit){
    var rev by remember{mutableIntStateOf(0)}
    val result=remember(rev){runCatching{store.favorites()}}
    var error by remember{mutableStateOf("")}
    if(result.isFailure){Text("Không đọc được yêu thích.");return}
    val entries=result.getOrThrow()
    if(entries.isEmpty())Text("Đánh dấu trang trong trình đọc cổ thư để lưu tại đây.",color=Muted)
    entries.forEach{f->Panel{
        Text(f.book.title,color=Gold)
        Text("Trang PDF "+f.page,color=Muted)
        Row{TextButton(onClick={openSource(f.book,f.page)}){Text("Đọc")};TextButton(onClick={runCatching{store.toggleFavorite(f.book,f.page)}.onSuccess{rev++}.onFailure{error=it.message?:"Không xóa được"}}){Text("Bỏ lưu")}}
    }}
    if(error.isNotBlank())Text(error,color=MaterialTheme.colorScheme.error)
}
@Composable private fun Backup(store:PersonalStore){
    val context=LocalContext.current
    val scope=rememberCoroutineScope()
    var busy by remember{mutableStateOf(false)}
    var message by remember{mutableStateOf("")}
    var pending by remember{mutableStateOf<String?>(null)}
    var summary by remember{mutableStateOf("")}
    val export=rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")){uri->
        if(uri!=null){busy=true;scope.launch{
            try{withContext(Dispatchers.IO){val raw=store.export();context.contentResolver.openOutputStream(uri,"wt")?.use{it.write(raw.toByteArray(Charsets.UTF_8))}?:error("Không mở được tệp")};message="Đã xuất bản sao lưu."}
            catch(e:Exception){message=e.message?:"Không xuất được"}finally{busy=false}
        }}
    }
    val import=rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()){uri->
        if(uri!=null){busy=true;scope.launch{
            try{
                val raw=withContext(Dispatchers.IO){
                    context.contentResolver.openInputStream(uri)?.use{input->
                        val out=java.io.ByteArrayOutputStream();val buf=ByteArray(8192)
                        while(true){val n=input.read(buf);if(n<0)break;require(out.size()+n<=16*1024*1024){"Tệp vượt 16 MB"};out.write(buf,0,n)}
                        out.toString("UTF-8")
                    }?:error("Không đọc được tệp")
                }
                val counts=withContext(Dispatchers.IO){store.inspect(raw)}
                summary="Hồ sơ: "+counts["profiles"]+" · Sự kiện: "+counts["events"]+" · Nhật ký: "+counts["dream"]+" · Quẻ: "+counts["oracle"]+" · Trang yêu thích: "+counts["favorites"]
                pending=raw
            }catch(e:Exception){message=e.message?:"Tệp sao lưu không hợp lệ"}finally{busy=false}
        }}
    }
    Panel{
        Text("Sao lưu dữ liệu cá nhân",color=Gold,fontSize=20.sp)
        Text("Bao gồm hồ sơ, sự kiện, nhật ký, quẻ và trang yêu thích. Không gồm PDF gốc. JSON không mã hóa; chỉ lưu ở nơi tin cậy.",color=Muted)
        Button(enabled=!busy,onClick={export.launch("HuyenCo-"+todayVN()+".json")},modifier=Modifier.fillMaxWidth()){Text("Xuất bản sao lưu")}
        OutlinedButton(enabled=!busy,onClick={import.launch(arrayOf("application/json","text/plain"))},modifier=Modifier.fillMaxWidth()){Text("Khôi phục từ tệp")}
        if(message.isNotBlank())Text(message)
    }
    if(pending!=null)AlertDialog(onDismissRequest={pending=null},title={Text("Thay thế dữ liệu cá nhân?")},text={Text(summary+"\nToàn bộ dữ liệu hiện tại thuộc năm nhóm trên sẽ được thay bằng nội dung tệp. Nên sao lưu trước.")},confirmButton={TextButton(onClick={
        val raw=pending!!;pending=null;busy=true;scope.launch{
            try{withContext(Dispatchers.IO){store.restore(raw)};message="Đã khôi phục."}
            catch(e:Exception){message=e.message?:"Không khôi phục được"}finally{busy=false}
        }
    }){Text("Khôi phục")}},dismissButton={TextButton(onClick={pending=null}){Text("Hủy")}})
}
@Composable internal fun SaveDayButton(day:LocalDate,title:String){
    val context=LocalContext.current
    var message by remember(day,title){mutableStateOf("")}
    OutlinedButton(onClick={
        try{
            val store=PersonalStore(context)
            val d=day.toEpochDay()
            if(store.events().any{it.day==d&&it.title==title})message="Ngày này đã được lưu."
            else{store.saveEvent(SavedEvent(PersonalStore.newId(),title,d,"",-1));message="Đã lưu vào Sự kiện."}
        }catch(e:Exception){message=e.message?:"Không lưu được"}
    },modifier=Modifier.fillMaxWidth()){Text("Lưu ngày vào sự kiện")}
    if(message.isNotBlank())Text(message,color=Muted,fontSize=12.sp)
}
