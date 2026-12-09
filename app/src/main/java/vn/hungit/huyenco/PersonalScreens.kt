package vn.hungit.huyenco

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
@Composable internal fun PersonalScreen(openWeight:(BirthProfile)->Unit,openDay:(Long)->Unit){
    Header("Cá nhân","Hồ sơ, sự kiện và sao lưu cá nhân")
    var tab by rememberSaveable{mutableIntStateOf(0)}
    val context=LocalContext.current
    val store=remember(context){PersonalStore(context)}
    if(tab==2)tab=0
    Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(8.dp)){
        listOf(0 to "Hồ sơ",1 to "Sự kiện",3 to "Sao lưu").forEach{(n,label)->
            FilterChip(tab==n,{tab=n},{Text(label)},modifier=Modifier.weight(1f))
        }
    }
    when(tab){
        1->Events(store,openDay)
        3->Backup(store)
        else->Profiles(store,openWeight)
    }
}
@Composable private fun Profiles(store:PersonalStore,openWeight:(BirthProfile)->Unit){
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
        TextButton(onClick={openWeight(p)}){Text("Cân xương")}
        Row{TextButton(onClick={edit(p)}){Text("Sửa")};TextButton(onClick={remove=p.id}){Text("Xóa")}}
    }}
    if(remove!=null)AlertDialog(onDismissRequest={remove=null},title={Text("Xóa hồ sơ?")},text={Text("Chỉ xóa hồ sơ đã lưu.")},confirmButton={TextButton(onClick={
        runCatching{store.removeProfile(remove!!)}.onSuccess{rev++}.onFailure{error=it.message?:"Không xóa được"};remove=null
    }){Text("Xóa")}},dismissButton={TextButton(onClick={remove=null}){Text("Hủy")}})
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
        Row{TextButton(onClick={edit(e)}){Text("Sửa")};TextButton(onClick={remove=e.id}){Text("Xóa")}}
    }}
    if(remove!=null)AlertDialog(onDismissRequest={remove=null},title={Text("Xóa sự kiện?")},confirmButton={TextButton(onClick={
        runCatching{store.removeEvent(remove!!)}.onSuccess{rev++}.onFailure{error=it.message?:"Không xóa được"};remove=null
    }){Text("Xóa")}},dismissButton={TextButton(onClick={remove=null}){Text("Hủy")}})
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
                summary="Hồ sơ: "+counts["profiles"]+" · Sự kiện: "+counts["events"]+" · Nhật ký: "+counts["dream"]+" · Quẻ: "+counts["oracle"]+" · Dấu trang cũ: "+counts["favorites"]
                pending=raw
            }catch(e:Exception){message=e.message?:"Tệp sao lưu không hợp lệ"}finally{busy=false}
        }}
    }
    Panel{
        Text("Sao lưu dữ liệu cá nhân",color=Gold,fontSize=20.sp)
        Text("Bao gồm hồ sơ, sự kiện, nhật ký, quẻ và dấu trang cũ để tương thích bản sao lưu. JSON không mã hóa; chỉ lưu ở nơi tin cậy.",color=Muted)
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
