package vn.hungit.huyenco

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
@Composable internal fun WeightReadingContent(total:Int,secondBook:Boolean){
    val source=if(secondBook)"Đại Diệc Toàn Bộ · Bài 7" else "Sách Coi Số"
    val summary=if(secondBook)DaiDiecWeight.reading(total)?.summary else WeightReadings.find(total)
    val page=if(secondBook)DaiDiecWeight.reading(total)?.printedPage else WeightSource.find(total)?.printedPage
    Text(source,color=Gold,fontSize=20.sp)
    Text(ClassicEngine.display(total),fontSize=30.sp,color=Gold)
    if(summary==null){
        Text("Tổng này không có lời tổng đoán tương ứng trong sách. Không tự tạo lời luận.",color=Muted)
        return
    }
    Text("Lời tổng đoán",color=Gold,fontSize=18.sp)
    Text(summary,style=MaterialTheme.typography.bodyLarge)
    WeightMeaning.find(total,secondBook)?.let{signs->
        HorizontalDivider()
        Text("Điều thuận · Phước lộc theo sách",color=Gold,fontSize=18.sp)
        Text(signs.favorable?:"Đoạn lời đoán không nêu riêng điểm thuận.",color=if(signs.favorable==null)Muted else Paper)
        Text("Điều bất lợi · Vận hạn cần lưu ý",color=Gold,fontSize=18.sp)
        Text(signs.caution?:"Đoạn lời đoán không nêu riêng điều bất lợi.",color=if(signs.caution==null)Muted else Paper)
        Text("Hai mục trên là cách tách ý của lời sách, không phải điểm may mắn hay lịch hạn hằng năm.",color=Muted,fontSize=12.sp)
    }
    val d=WeightDetails.find(total,secondBook)
    if(d!=null){
        HorizontalDivider()
        listOf("Diễn biến & mốc thời vận" to d.trajectory,"Công danh, sinh kế & tài lộc" to d.livelihood,"Gia đạo & thân tộc" to d.family).forEach{(title,value)->
            Text(title,color=Gold,fontSize=17.sp)
            Text(value?:"Đoạn lời đoán không nêu riêng khía cạnh này.",color=if(value==null)Muted else Paper)
        }
        HorizontalDivider()
        Text("Lời dặn · Dưỡng cát, tránh hung",color=Gold,fontSize=17.sp)
        Text(d.counsel?:"Mục này không ghi lời khuyên hay phép hóa giải riêng. Không suy ra nghi lễ, vật phẩm hoặc cách giải hạn từ lượng chỉ.")
    }
    val signs=WeightMeaning.find(total,secondBook)
    val passage=listOf(summary,d?.trajectory,d?.livelihood,d?.family,d?.counsel,signs?.favorable,signs?.caution).filterNotNull().joinToString(" ")
    val terms=WeightMeaning.termsIn(passage)
    DetailDisclosure("Giải nghĩa từ cổ trong lời luận"){
        if(terms.isEmpty())Text("Không tìm thấy thuật ngữ đã chú giải trong mục này.",color=Muted)
        terms.forEach{term->
            Text(term.word,color=Gold)
            Text(term.meaning)
        }
        if(!secondBook&&total==38)Text("Áo xanh và áo hường: chính sách giải đây là hình ảnh đổi cảnh hàn vi sang phú quý (trang in 12).")
        if(secondBook&&total==68)Text("Hóa hỏa: hình ảnh sự nghiệp tiêu tán trong bài thơ, không phải lời khẳng định sẽ xảy ra cháy nhà.")
    }
    Text(source+" · "+(if(secondBook)"Số "+total+" chỉ" else "Mục "+(total-21))+" · trang in "+page,color=Muted,fontSize=12.sp)
    Text("Diễn ý lời sách, không phải nguyên văn hay dự báo được kiểm chứng. Những nhận định về thân tộc, sức khỏe và phúc họa là quan niệm cổ truyền, không dùng thay cho quyết định thực tế.",color=Muted,fontSize=12.sp)
}

@Composable internal fun WeightIndexScreen(){
    Header("Lời tổng đoán","100 mục từ hai sách, đọc trực tiếp")
    WeightGuide()
    var filter by rememberSaveable{mutableStateOf("")}
    var selected by rememberSaveable{mutableIntStateOf(-1)}
    var second by rememberSaveable{mutableStateOf(false)}
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
        FilterChip(!second,{second=false;selected=-1},{Text("Coi Số")})
        FilterChip(second,{second=true;selected=-1},{Text("Đại Diệc")})
    }
    OutlinedTextField(filter,{filter=it;selected=-1},label={Text("Tìm lượng, chỉ")},singleLine=true,modifier=Modifier.fillMaxWidth())
    WeightSource.entries.filter{filter.isBlank()||it.label.contains(filter,ignoreCase=true)||it.total.toString()==filter.trim()}.forEach{entry->
        Panel{
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
                Text(entry.label,color=Gold)
                TextButton(onClick={selected=if(selected==entry.total)-1 else entry.total}){Text(if(selected==entry.total)"Thu gọn" else "Xem lời luận")}
            }
            if(selected==entry.total)WeightReadingContent(entry.total,second)
        }
    }
}

@Composable internal fun WeightGuide(){
    DetailDisclosure("Cân xương là gì?"){
        Text(WeightMeaning.explanation)
        Text("Một lượng bằng mười chỉ trong phép tính. Không có căn cứ trong hai bài để gán tuổi thọ, mức độ may mắn phần trăm, sao hạn theo từng năm hoặc một phép giải hạn chỉ từ tổng số chỉ.")
        Text("Sách Coi Số · mục 11 · tr. in 6–9. Đại Diệc Toàn Bộ · bài 7 · tr. in 14–16.",color=Muted,fontSize=12.sp)
    }
    DetailDisclosure("Từ điển thuật ngữ cổ"){
        var query by rememberSaveable{mutableStateOf("")}
        OutlinedTextField(query,{query=it},label={Text("Tìm từ cần giải nghĩa")},singleLine=true,modifier=Modifier.fillMaxWidth())
        WeightMeaning.glossary.filter{query.isBlank()||it.word.contains(query,ignoreCase=true)||it.meaning.contains(query,ignoreCase=true)}.forEach{term->
            Text(term.word,color=Gold)
            Text(term.meaning)
        }
        Text("Chú giải ngôn ngữ hiện đại để hiểu lời cổ thư, không phải lời đoán bổ sung.",color=Muted,fontSize=12.sp)
    }
}
