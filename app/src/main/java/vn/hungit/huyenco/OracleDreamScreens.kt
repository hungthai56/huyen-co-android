package vn.hungit.huyenco

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate
import java.util.UUID

private val oracleColors=listOf(Color(0xFFAD4646),Color(0xFFE0B64C),Color(0xFF4C9876),Color(0xFFF1EDE1),Color(0xFF202020))

private data class LocalNote(val id:String,val date:String,val title:String,val body:String,val oracle:Int=0)
private class ReflectionStore(context:Context){
    private val prefs=context.getSharedPreferences("huyen_co_reflections",Context.MODE_PRIVATE)
    fun read(key:String):List<LocalNote>{
        val raw=prefs.getString(key,"[]")?:"[]"
        val a=JSONArray(raw)
        return (0 until a.length()).map{ i->
            val o=a.getJSONObject(i)
            LocalNote(o.getString("id"),o.getString("date"),o.getString("title"),o.getString("body"),o.optInt("oracle"))
        }
    }
    fun write(key:String,notes:List<LocalNote>){
        val a=JSONArray()
        notes.forEach{n->a.put(JSONObject().put("id",n.id).put("date",n.date).put("title",n.title).put("body",n.body).put("oracle",n.oracle))}
        check(prefs.edit().putString(key,a.toString()).commit()){"Không lưu được dữ liệu"}
    }
}
@Composable private fun OracleTokens(colors:List<Int>){
    Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceEvenly){
        repeat(3){i->
            val v=colors.getOrNull(i)
            Column(horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.spacedBy(6.dp)){
                Surface(color=v?.let{oracleColors[it]}?:Ink,shape=RoundedCornerShape(28.dp),modifier=Modifier.size(68.dp)){
                    Box(contentAlignment=Alignment.Center){
                        Text(v?.let{ClassicEngine.colors[it]}?:"?",color=if(v==null)Paper else if(v==1||v==3)Color(0xFF10241F) else Color(0xFFF4E8D2),fontWeight=FontWeight.Medium)
                    }
                }
                Text("Lần ${i+1}",color=Muted,fontSize=12.sp)
            }
        }
    }
}
@Composable internal fun OracleScreen(){
    Header("Ngũ sắc chiêm vận","Sách Coi Bói · Phép cầu tài chiêm vận")
    var tab by rememberSaveable{mutableIntStateOf(0)}
    var castText by rememberSaveable{mutableStateOf("")}
    val cast=castText.mapNotNull{it.digitToIntOrNull()?.takeIf{n->n in 0..4}}
    var manual by rememberSaveable{mutableStateOf(false)}
    var question by rememberSaveable{mutableStateOf("")}
    var saved by rememberSaveable{mutableStateOf(false)}
    var message by remember{mutableStateOf("")}
    val context=LocalContext.current
    val store=remember(context){ReflectionStore(context)}
    Row(horizontalArrangement=Arrangement.spacedBy(6.dp)){
        listOf("Gieo quẻ","125 quẻ","Đã lưu").forEachIndexed{i,label->
            FilterChip(tab==i,{tab=i;message=""},{Text(label)})
        }
    }
    when(tab){
        0->{
            Panel{
                Text("Tĩnh tâm trước khi gieo",color=Gold,fontSize=19.sp)
                OutlinedTextField(question,{question=it.take(500)},label={Text("Việc muốn chiêm nghiệm (không bắt buộc)")},modifier=Modifier.fillMaxWidth(),maxLines=3,enabled=cast.isEmpty())
                Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
                    FilterChip(!manual,{if(cast.isEmpty())manual=false},{Text("Gieo mô phỏng")},enabled=cast.isEmpty())
                    FilterChip(manual,{if(cast.isEmpty())manual=true},{Text("Nhập màu")},enabled=cast.isEmpty())
                }
                OracleTokens(cast)
                if(cast.size<3){
                    if(manual){
                        Text("Chọn màu lần ${cast.size+1}",color=Muted)
                        ClassicEngine.colors.indices.chunked(3).forEach{row->
                            Row(horizontalArrangement=Arrangement.spacedBy(5.dp)){
                                row.forEach{i->OutlinedButton(onClick={castText+=i.toString()},modifier=Modifier.weight(1f)){Text(ClassicEngine.colors[i])}}
                            }
                        }
                    }else Button(onClick={castText+=ClassicEngine.cast().toString()},modifier=Modifier.fillMaxWidth()){Text("Gieo lần ${cast.size+1}")}
                }
                if(cast.isNotEmpty())TextButton(onClick={castText="";saved=false;message=""}){Text("Bắt đầu lại")}
                Text("Mỗi lượt mô phỏng một trong năm màu; nhập tay nếu đã gieo bằng dụng cụ thật. "+OracleReadings.count+"/125 quẻ có lời luận.",color=Muted,fontSize=12.sp)
            }
            OracleCatalog.find(cast)?.let{e->
                Panel{
                    OracleResult(e)
                    OutlinedButton(enabled=!saved,onClick={
                        try{
                            val notes=store.read("oracle")
                            require(notes.size<500){"Đã đủ 500 mục. Xóa mục cũ trước khi lưu."}
                            store.write("oracle",listOf(LocalNote(UUID.randomUUID().toString(),todayVN().toString(),e.title,question,e.number))+notes)
                            saved=true;message="Đã lưu quẻ."
                        }catch(ex:Exception){message=ex.message?:"Không lưu được"}
                    },modifier=Modifier.fillMaxWidth()){Text(if(saved)"Đã lưu" else "Lưu vào lịch sử")}
                    if(message.isNotBlank())Text(message,color=Muted)
                }
            }
        }
        1->OracleIndex()
        2->NoteList(store,"oracle")
    }
    DetailDisclosure("Lời dặn cuối sách · tr. 262"){
        Text("Tác giả đề cao lòng thành, không xem đùa hoặc cầu việc trái đạo. Khi luận phải xét địa vị, hoàn cảnh, việc đang hỏi và thời thế; không dựa vào vài chữ của tượng quẻ để định chắc một kết cục.")
        Text("Diễn ý lời dặn của dịch giả; đây là quan niệm tín ngưỡng, không phải cơ chế kiểm chứng dự báo.",color=Muted,fontSize=12.sp)
    }
    Text("Luận giải theo cổ thư, dùng để chiêm nghiệm; không bảo đảm kết quả thực tế.",color=Muted,fontSize=12.sp)
}
@Composable private fun OracleResult(e:OracleCatalog.Entry){
    Text("QUẺ SỐ ${e.number}",color=Gold,fontSize=12.sp)
    Text(e.title,fontSize=25.sp,color=Gold,fontWeight=FontWeight.SemiBold)
    val reading=OracleReadings.find(e.number)
    (reading?.grade?:e.grade)?.let{Text("Quẻ "+it,color=Paper)}
    Text("Sách Coi Bói · trang in "+(reading?.pages?:e.printedPage.toString()),fontSize=12.sp,color=Muted)
    if(reading!=null){
        Text("Tượng quẻ",color=Gold,fontSize=18.sp)
        Text(reading.image)
        Text("Lời giải",color=Gold,fontSize=18.sp)
        Text(reading.explanation)
        Text("Lời đoán",color=Gold,fontSize=18.sp)
        Text(reading.prediction)
        reading.conditions?.let{conditions->
            HorizontalDivider()
            Text("Thời điểm và phương hướng",color=Gold,fontSize=18.sp)
            Text(conditions)
        }
        HorizontalDivider()
        Text("Dưỡng cát – Tránh hung",color=Gold,fontSize=18.sp)
        Text(reading.advice?:"Sách không nêu lời khuyên hoặc nghi thức riêng cho quẻ này trong đoạn đã nhập.")
        Text("Lời diễn giải đầy đủ ý theo trang in "+reading.pages+" · không phải nguyên văn thơ. Đây là quan niệm cổ truyền, không bảo đảm kết quả thực tế.",fontSize=12.sp,color=Muted)
    }else{
        Text("Chức năng luận giải quẻ này chưa có dữ liệu. Nội dung sẽ được bổ sung từ cổ thư; hiện chỉ xác định được số và tổ hợp màu.",color=Muted)
    }
}
@Composable private fun OracleIndex(){
    var query by rememberSaveable{mutableStateOf("")}
    var page by rememberSaveable{mutableIntStateOf(0)}
    var selected by rememberSaveable{mutableIntStateOf(0)}
    OutlinedTextField(query,{query=it;page=0;selected=0},label={Text("Tìm số quẻ hoặc tổ hợp màu")},singleLine=true,modifier=Modifier.fillMaxWidth())
    val entries=OracleCatalog.entries.filter{e->
        query.trim().toIntOrNull()?.let{it==e.number}?:PhysiognomyCatalog.matches(query,e.title,e.grade?:"")
    }
    val chunks=entries.chunked(10)
    if(chunks.isEmpty())Text("Không tìm thấy quẻ.",color=Muted)
    else{
        val p=page.coerceIn(0,chunks.lastIndex)
        Text("${entries.size} quẻ · Trang ${p+1}/${chunks.size} · ${OracleReadings.count}/125 có luận giải trực tiếp",color=Muted,fontSize=12.sp)
        chunks[p].forEach{e->Panel{
            Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically){
                Column(Modifier.weight(1f)){
                    Text("#${e.number}  ${e.title}",color=Gold)
                    Text(if(OracleReadings.find(e.number)!=null)"Có luận giải" else "Chưa nhập lời luận",color=Muted,fontSize=12.sp)
                }
                TextButton(onClick={selected=if(selected==e.number)0 else e.number}){Text(if(selected==e.number)"Ẩn" else "Xem")}
            }
            if(selected==e.number)OracleResult(e)
        }}
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
            TextButton(enabled=p>0,onClick={page=p-1;selected=0}){Text("‹ Trước")}
            TextButton(enabled=p<chunks.lastIndex,onClick={page=p+1;selected=0}){Text("Sau ›")}
        }
    }
}
@Composable internal fun DreamScreen(){
    Header("Giải mộng cổ thư","Tra từng tình huống và ghi nhật ký riêng tư")
    var tab by rememberSaveable{mutableIntStateOf(0)}
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
        FilterChip(tab==0,{tab=0},{Text("Tra cứu")})
        FilterChip(tab==1,{tab=1},{Text("Nhật ký")})
        FilterChip(tab==2,{tab=2},{Text("Lời dặn")})
    }
    when(tab){
        1->{
            val context=LocalContext.current
            val store=remember(context){ReflectionStore(context)}
            NoteList(store,"dream")
        }
        2->DreamGuidance()
        else->DreamLookup()
    }
}
@Composable private fun DreamGuidance(){
    Panel{
        Text("Trước khi giải mộng",color=Gold,fontSize=20.sp)
        Text(DreamReadings.advice)
        Text("Sách Đoán Mộng · tr. in 148",color=Muted,fontSize=12.sp)
    }
    Panel{
        Text("Sửa đức trừ mộng",color=Gold,fontSize=20.sp)
        Text(DreamReadings.ethics)
        HorizontalDivider()
        Text("Phun nước giải mộng",color=Gold,fontSize=20.sp)
        Text(DreamReadings.ritual)
        Text("Sách Đoán Mộng · Khảo về Nghĩa Mộng · tr. in 149",color=Muted,fontSize=12.sp)
    }
    Text("Những lời luận là tín ngưỡng cổ, không xác định bệnh tật, cái chết, thai kỳ hoặc sự kiện tương lai. Không cần thực hiện nghi thức hay mua vật phẩm vì một giấc mơ.",color=Muted,fontSize=13.sp)
}
private fun groupsLabel(group:Int)=DreamCatalog.topics.firstOrNull{it.number==group}?.title.orEmpty()

@Composable private fun DreamLookup(){
    var query by rememberSaveable{mutableStateOf("")}
    var group by rememberSaveable{mutableIntStateOf(0)}
    var page by rememberSaveable{mutableIntStateOf(0)}
    var selected by rememberSaveable{mutableIntStateOf(-1)}
    val matches=remember(query,group){DreamReadings.search(query,group.takeIf{it!=0})}
    val pages=remember(matches){matches.chunked(15)}
    val activePage=page.coerceIn(0,(pages.size-1).coerceAtLeast(0))
    Panel{
        Text("${DreamReadings.entries.size} tình huống · ${DreamReadings.coveredGroups.size}/27 nhóm",color=Gold,fontSize=18.sp)
        DetailDisclosure("Lời dặn trước khi tra cứu"){
            Text(DreamReadings.advice)
            Text("Nguồn: tr. in 148.",color=Muted,fontSize=12.sp)
        }
        OutlinedTextField(query,{query=it.take(120);page=0;selected=-1},label={Text("Tìm cảnh mộng, ví dụ: cây khô")},singleLine=true,modifier=Modifier.fillMaxWidth())
        val groups=listOf(0 to "Tất cả")+DreamCatalog.topics.filter{it.number in DreamReadings.coveredGroups}.map{it.number to when(it.number){
            1->"Trời"
            2->"Đất & cây"
            3->"Thân thể"
            4->"Y phục"
            5->"Dao, cờ, trống"
            6->"Vua, quan, thần"
            7->"Nhà & cung điện"
            8->"Cổng, giếng, bếp"
            9->"Vàng bạc, tiền lụa"
            10->"Gương & trang sức"
            11->"Đồ gia dụng"
            12->"Thuyền, xe, du hành"
            13->"Đường, cầu, chợ"
            14->"Vợ chồng & gia đình"
            15->"Ăn uống & hoa trái"
            16->"Phần mộ, quan quách"
            17->"Văn thơ, bút, ấn tín"
            18->"Buồn vui & âm nhạc"
            19->"Tiên Phật, quỷ thần"
            20->"Xung đột & thương tích"
            21->"Bắt bớ, hình phạt"
            else->it.title
        }}
        var groupMenu by remember{mutableStateOf(false)}
        Box(Modifier.fillMaxWidth()){
            OutlinedButton(onClick={groupMenu=true},modifier=Modifier.fillMaxWidth()){
                Text("Nhóm: "+(groups.firstOrNull{it.first==group}?.second?:"Tất cả")+" ▾")
            }
            DropdownMenu(expanded=groupMenu,onDismissRequest={groupMenu=false}){
                groups.forEach{(id,title)->
                    val count=if(id==0)DreamReadings.entries.size else DreamReadings.byGroup(id).size
                    DropdownMenuItem(text={Text("$title · $count mục")},onClick={group=id;page=0;selected=-1;groupMenu=false})
                }
            }
        }
        Text("Chọn đúng tình huống và điều kiện đã thấy. Từ khóa chỉ giúp tìm mục, không tự ghép lời đoán.",color=Muted,fontSize=12.sp)
    }
    if(matches.isEmpty())Panel{
        Text("Chưa tìm thấy tình huống",color=Gold)
        Text("Thử từ khóa ngắn hơn hoặc đổi nhóm. Nếu chưa nhập lời luận, ứng dụng không tự tạo kết quả.")
    }
    else{
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){
            TextButton(enabled=activePage>0,onClick={page=activePage-1;selected=-1}){Text("Trước")}
            Text("${matches.size} mục · ${activePage+1}/${pages.size}",color=Muted,fontSize=12.sp)
            TextButton(enabled=activePage+1<pages.size,onClick={page=activePage+1;selected=-1}){Text("Sau")}
        }
        pages[activePage].forEach{entry->
            Panel{
                Text(entry.scene,color=Gold,fontSize=17.sp)
                Text("Nhóm "+entry.group+" · "+(groupsLabel(entry.group))+" · tr. "+entry.printedPage,color=Muted,fontSize=12.sp)
                TextButton(onClick={selected=if(selected==entry.id)-1 else entry.id}){Text(if(selected==entry.id)"Thu gọn" else "Xem lời luận")}
                if(selected==entry.id){
                    Text("Lời đoán theo sách",color=Gold)
                    Text(entry.reading)
                    Text("Nguồn: Sách Đoán Mộng · nhóm ${entry.group} · trang in ${entry.printedPage}.",color=Muted,fontSize=12.sp)
                    Text("Không phải dự báo được kiểm chứng; mộng không xác định tình trạng sức khỏe hoặc sự kiện tương lai.",color=Muted,fontSize=12.sp)
                }
            }
        }
    }
    DetailDisclosure("Các nhóm chưa có lời luận"){
        DreamCatalog.topics.filter{it.number !in DreamReadings.coveredGroups}.forEach{topic->
            Text("${topic.number}. ${topic.title}",color=Muted)
        }
        Text("Các nhóm này sẽ được bổ sung sau khi đối chiếu sách. Không cần tải PDF.",color=Muted,fontSize=12.sp)
    }
}
@Composable private fun NoteList(store:ReflectionStore,key:String){
    var refresh by remember{mutableIntStateOf(0)}
    val loaded=remember(refresh,key){runCatching{store.read(key)}}
    val notes=loaded.getOrDefault(emptyList())
    var message by remember{mutableStateOf("")}
    var editing by rememberSaveable{mutableStateOf<String?>(null)}
    var title by rememberSaveable{mutableStateOf("")}
    var body by rememberSaveable{mutableStateOf("")}
    var deleteId by rememberSaveable{mutableStateOf<String?>(null)}
    var filter by rememberSaveable{mutableStateOf("")}
    val dream=key=="dream"
    var expandedOracle by rememberSaveable{mutableStateOf<String?>(null)}
    if(loaded.isFailure){Text("Không đọc được dữ liệu cục bộ. Không ghi đè dữ liệu.",color=MaterialTheme.colorScheme.error);return}
    if(dream){
        Button(onClick={editing="";title="";body="";message=""},modifier=Modifier.fillMaxWidth()){Text("Ghi lại giấc mơ")}
        if(editing!=null)Panel{
            Text(if(editing=="")"Giấc mơ mới" else "Sửa nhật ký",color=Gold,fontSize=19.sp)
            OutlinedTextField(title,{title=it.take(100)},label={Text("Tiêu đề")},singleLine=true,modifier=Modifier.fillMaxWidth())
            OutlinedTextField(body,{body=it.take(4000)},label={Text("Nội dung giấc mơ")},modifier=Modifier.fillMaxWidth(),minLines=4,maxLines=10)
            Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
                Button(enabled=body.isNotBlank(),onClick={
                    try{
                        val old=notes.firstOrNull{it.id==editing}
                        require(old!=null||notes.size<500){"Đã đủ 500 mục. Xóa mục cũ trước khi lưu."}
                        val n=LocalNote(old?.id?:UUID.randomUUID().toString(),old?.date?:todayVN().toString(),title.trim().ifEmpty{"Giấc mơ"},body.trim())
                        store.write(key,listOf(n)+notes.filter{it.id!=n.id})
                        editing=null;title="";body="";refresh++;message="Đã lưu."
                    }catch(e:Exception){message=e.message?:"Không lưu được"}
                }){Text("Lưu")}
                TextButton(onClick={editing=null}){Text("Hủy")}
            }
        }
    }
    if(message.isNotBlank())Text(message,color=Muted)
    OutlinedTextField(filter,{filter=it},label={Text("Tìm trong "+if(dream)"nhật ký" else "lịch sử")},modifier=Modifier.fillMaxWidth(),singleLine=true)
    val visible=notes.filter{PhysiognomyCatalog.matches(filter,it.title,it.body,it.date)}
    if(visible.isEmpty())Text("Chưa có mục phù hợp.",color=Muted)
    visible.forEach{n->Panel{
        Text(n.date,color=Muted,fontSize=12.sp)
        Text(if(dream)n.title else "Quẻ ${n.oracle} · ${n.title}",color=Gold,fontSize=18.sp)
        if(n.body.isNotBlank())Text(n.body)
        Row(horizontalArrangement=Arrangement.spacedBy(6.dp)){
            if(dream)TextButton(onClick={editing=n.id;title=n.title;body=n.body}){Text("Sửa")}
            else OracleCatalog.byNumber(n.oracle)?.let{TextButton(onClick={expandedOracle=if(expandedOracle==n.id)null else n.id}){Text(if(expandedOracle==n.id)"Thu gọn" else "Đọc quẻ")}}
            TextButton(onClick={deleteId=n.id}){Text("Xóa",color=MaterialTheme.colorScheme.error)}
        }
        if(!dream&&expandedOracle==n.id)OracleCatalog.byNumber(n.oracle)?.let{e->OracleResult(e)}
    }}
    if(deleteId!=null)AlertDialog(onDismissRequest={deleteId=null},title={Text("Xóa mục đã lưu?")},text={Text("Không thể khôi phục từ ứng dụng.")},confirmButton={TextButton(onClick={
        try{store.write(key,notes.filter{it.id!=deleteId});refresh++;message="Đã xóa."}
        catch(e:Exception){message=e.message?:"Không xóa được"}
        deleteId=null
    }){Text("Xóa")}},dismissButton={TextButton(onClick={deleteId=null}){Text("Hủy")}})
    Text("Dữ liệu chỉ lưu trong bộ nhớ riêng của ứng dụng. Không tự đồng bộ, không mã hóa riêng; gỡ ứng dụng có thể làm mất nhật ký.",color=Muted,fontSize=12.sp)
}
