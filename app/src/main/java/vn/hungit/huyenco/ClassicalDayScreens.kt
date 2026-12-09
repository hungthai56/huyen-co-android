package vn.hungit.huyenco

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter

@Composable internal fun ClassicalDayScreen(initialDay:Long?,initialEvent:String?){
    Header("Chọn ngày theo cổ thư","Tam Ngươn Đại Lược · trang in 48, 63")
    var event by rememberSaveable{mutableStateOf(initialEvent?:"GENERAL")}
    var selected by rememberSaveable(initialDay){mutableStateOf(initialDay?:todayVN().toEpochDay())}
    var bride by rememberSaveable{mutableIntStateOf(-1)}
    var monthMode by rememberSaveable{mutableStateOf(initialDay==null)}
    var onlyDocumented by rememberSaveable{mutableStateOf(true)}
    var showAge by remember{mutableStateOf(false)}
    var showEvent by remember{mutableStateOf(false)}
    val date=LocalDate.ofEpochDay(selected)
    val wedding=event=="WEDDING"
    val supported=wedding||event=="GROUND"
    Panel{
        Text("Việc cần xem",color=Gold)
        Box{
            OutlinedButton(onClick={showEvent=true},modifier=Modifier.fillMaxWidth()){
                Text(AuspiciousEngine.Event.entries.firstOrNull{it.name==event}?.title?:"Xem ngày")
            }
            DropdownMenu(showEvent,{showEvent=false}){
                AuspiciousEngine.Event.entries.forEach{e->DropdownMenuItem(text={Text(e.title)},onClick={event=e.name;showEvent=false})}
            }
        }
        if(supported){
            SolarPicker(date){selected=it.toEpochDay()}
            Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
                FilterChip(monthMode,{monthMode=true},{Text("Trong tháng")})
                FilterChip(!monthMode,{monthMode=false},{Text("Một ngày")})
            }
            if(wedding){
                Text("Tuổi âm lịch cô dâu",color=Gold)
                ProfilePicker{p->bride=VietCalendar.yearIndex(VietCalendar.fromSolar(LocalDate.ofEpochDay(p.day)).year)%12}
                Box{
                    OutlinedButton(onClick={showAge=true},modifier=Modifier.fillMaxWidth()){Text(if(bride<0)"Chọn địa chi tuổi cô dâu" else ClassicEngine.branches[bride])}
                    DropdownMenu(showAge,{showAge=false}){
                        ClassicEngine.branches.forEachIndexed{i,b->DropdownMenuItem(text={Text(b)},onClick={bride=i;showAge=false})}
                    }
                }
            }
        }
    }
    if(!supported){
        Panel{Text("Chưa có kết quả được xác minh",color=Gold,fontSize=20.sp);Text("Chưa nhập đủ quy tắc từ bộ mười tài liệu cho việc này. Không sử dụng bộ lọc ngoài sách để tự đưa ra kết luận.",color=Muted)}
        return
    }
    if(wedding&&bride>=0)Panel{
        Text("Tháng cưới theo tuổi cô dâu",color=Gold,fontSize=20.sp)
        TamNguonRules.monthLabels.forEach{label->
            val months=(1..12).filter{TamNguonRules.weddingMonth(bride,it)==label}
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
                Text(label,modifier=Modifier.weight(1f),color=if(label=="Đại lợi")UiPalette.good else if(label.contains("tiểu lợi"))Gold else UiPalette.bad)
                Text(months.joinToString(" và "))
            }
        }
        Text("Tam Ngươn Đại Lược · tr. in 48, PDF 49. Tháng âm lịch.",color=Muted,fontSize=12.sp)
    }
    if(monthMode)Panel{
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
            TextButton(onClick={val d=date.minusMonths(1);if(d.year>=VietCalendar.MIN_YEAR)selected=d.toEpochDay()}){Text("‹")}
            Text("Tháng "+date.monthValue+"/"+date.year,color=Gold,fontSize=18.sp)
            TextButton(onClick={val d=date.plusMonths(1);if(d.year<=VietCalendar.MAX_YEAR)selected=d.toEpochDay()}){Text("›")}
        }
        Row{Checkbox(onlyDocumented,{onlyDocumented=it});Text("Chỉ hiện ngày có ghi trong bảng",modifier=Modifier.padding(top=12.dp))}
    }
    val ym=YearMonth.from(date)
    val dates=if(monthMode)(1..ym.lengthOfMonth()).map{ym.atDay(it)}else listOf(date)
    val fmt=DateTimeFormatter.ofPattern("dd/MM/yyyy")
    var count=0
    dates.forEach{d->
        val lunar=VietCalendar.fromSolar(d)
        val idx=VietCalendar.dayIndex(d)
        val reading=if(wedding)TamNguonRules.weddingDay(lunar.month,idx,lunar.leap)else TamNguonRules.groundDay(lunar.month,idx,lunar.leap)
        if(!monthMode||!onlyDocumented||reading!=null){
            count++
            Panel{
                Text(d.format(fmt)+" · "+ClassicEngine.years[idx],color=Gold,fontSize=20.sp)
                Text("Âm lịch: "+lunar.label(),color=Muted)
                if(wedding&&bride>=0&&!lunar.leap)Text("Tháng theo tuổi cô dâu: "+TamNguonRules.weddingMonth(bride,lunar.month))
                Text(reading?:if(lunar.leap)"Chưa có quy ước tháng nhuận trong bảng đã nhập" else "Không có dòng đã xác minh cho ngày này",color=if(reading==null)Muted else if(reading in listOf("Kỵ","Xấu","Không ngày tốt theo bảng này"))UiPalette.bad else Gold,fontSize=18.sp)
                Text("Tam Ngươn Đại Lược · tr. in 63, PDF 64",color=Muted,fontSize=12.sp)
                if(reading!=null&&!monthMode)SaveDayButton(d,if(wedding)"Cưới hỏi" else "Dựng nhà")
            }
        }
    }
    if(count==0)Text("Không có ngày được ghi nhận trong bảng đã nhập.",color=Muted)
    DetailDisclosure("Phạm vi đối chiếu"){
        Text("Hai bảng được trình bày độc lập, chưa hợp thành phép chọn ngày hoàn chỉnh. Không suy ra tốt/xấu từ dòng chưa ghi. Không áp dụng bảng tháng thường cho tháng nhuận. Một số câu viết tắt hoặc thiếu chữ chưa được mã hóa; chưa xét đủ ngày bất tương và các điều kỵ ở những trang khác.",color=Muted)
        Text("Đây là tra cứu theo quan niệm cổ truyền, không phải dự báo được kiểm chứng.",color=Muted)
    }
}
@Composable internal fun ClassicalDirectionPanel(bearing:Double?=null){
    var palace by rememberSaveable{mutableIntStateOf(-1)}
    var show by remember{mutableStateOf(false)}
    Panel{
        Text("Tám hướng theo cung phi",color=Gold,fontSize=20.sp)
        Text("Chọn cung phi đã biết. Không tự tính cung từ năm sinh khi chưa đối chiếu đầy đủ bảng gốc.",color=Muted,fontSize=12.sp)
        Box{
            OutlinedButton(onClick={show=true},modifier=Modifier.fillMaxWidth()){Text(if(palace<0)"Chọn cung phi" else TamNguonRules.palaces[palace])}
            DropdownMenu(show,{show=false}){TamNguonRules.palaces.forEachIndexed{i,p->DropdownMenuItem(text={Text(p)},onClick={palace=i;show=false})}}
        }
        if(palace>=0){
            val current=bearing?.let{FengShuiEngine.direction(it).ordinal}
            if(current!=null){
                val r=TamNguonRules.direction(palace,current)
                Text("Hướng đang đo: "+r.direction+" · "+r.fortune+" · "+r.rank,color=if(r.rank.contains("hung"))UiPalette.bad else UiPalette.good,fontSize=18.sp)
                HorizontalDivider()
            }
            (0..7).forEach{d->
                val r=TamNguonRules.direction(palace,d)
                Text(r.direction+" · "+r.fortune+" · "+r.rank,color=if(r.rank.contains("hung"))UiPalette.bad else UiPalette.good)
            }
            Text("Tam Ngươn Đồ Hình · chữ Q, tr. in "+(24+palace)+", PDF "+(25+palace),color=Muted,fontSize=12.sp)
        }
        Text("Phân hạng đại kiết, tiểu kiết, đại hung, tiểu hung theo bảng cổ thư; không bảo đảm kết quả thực tế.",color=Muted,fontSize=12.sp)
    }
}
