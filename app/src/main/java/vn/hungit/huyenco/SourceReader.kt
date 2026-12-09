package vn.hungit.huyenco

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

// Source identifiers retained only for citations and old personal backup compatibility.
// No document import, renderer, viewer or file access.
enum class SourceBook(val title:String,val pages:Int){
    SO("Sách Coi Số",56),TUONG("Sách Coi Tướng",76),MONG("Sách Đoán Mộng",58),BOI("Sách Coi Bói",98)
}
object WeightSource {
    data class Entry(val total:Int,val printedPage:Int){
        val pdfPage get()=printedPage+2
        val label get()=ClassicEngine.display(total)
    }
    private val groups=listOf(22..24,25..29,30..35,36..41,42..47,48..53,54..60,61..67,68..71)
    val entries=groups.flatMapIndexed{i,range->range.map{Entry(it,i+9)}}
    fun find(total:Int)=entries.firstOrNull{it.total==total}
}
@Composable internal fun WeightIndexScreen(){
    Header("Lời tổng đoán","Sách Coi Số · 50 mục đọc trực tiếp")
    var filter by rememberSaveable{mutableStateOf("")}
    var selected by rememberSaveable{mutableIntStateOf(-1)}
    OutlinedTextField(filter,{filter=it;selected=-1},label={Text("Tìm lượng, chỉ")},singleLine=true,modifier=Modifier.fillMaxWidth())
    WeightSource.entries.filter{filter.isBlank()||it.label.contains(filter,ignoreCase=true)||it.total.toString()==filter}.forEach{entry->
        Panel{
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
                Text(entry.label,color=Gold)
                TextButton(onClick={selected=if(selected==entry.total)-1 else entry.total}){Text(if(selected==entry.total)"Thu gọn" else "Xem lời luận")}
            }
            if(selected==entry.total){
                Text(WeightReadings.find(entry.total)?:"Chức năng chưa có lời luận đã xác minh.")
                Text("Sách Coi Số · trang in "+entry.printedPage,color=Muted,fontSize=12.sp)
            }
        }
    }
}
