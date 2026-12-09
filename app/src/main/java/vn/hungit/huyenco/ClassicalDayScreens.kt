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
    Header("Chọn ngày theo cổ thư","Tam Ngươn Đại Lược & Tiểu Lược")
    var event by rememberSaveable{mutableStateOf(initialEvent?:"GENERAL")}
    var selected by rememberSaveable(initialDay){mutableStateOf(initialDay?:todayVN().toEpochDay())}
    var bride by rememberSaveable{mutableIntStateOf(-1)}
    var monthMode by rememberSaveable{mutableStateOf(initialDay==null)}
    var onlyDocumented by rememberSaveable{mutableStateOf(true)}
    var showAge by remember{mutableStateOf(false)}
    var showEvent by remember{mutableStateOf(false)}
    val date=LocalDate.ofEpochDay(selected)
    val wedding=event=="WEDDING"
    val travel=event=="TRAVEL"
    val supported=wedding||event=="GROUND"||travel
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
        val gate=if(travel)BatMonTravel.find(idx)else null
        val reading=if(travel)gate?.rank else if(wedding)TamNguonRules.weddingDay(lunar.month,idx,lunar.leap)else TamNguonRules.groundDay(lunar.month,idx,lunar.leap)
        if(!monthMode||!onlyDocumented||reading!=null){
            count++
            Panel{
                Text(d.format(fmt)+" · "+ClassicEngine.years[idx],color=Gold,fontSize=20.sp)
                Text("Âm lịch: "+lunar.label(),color=Muted)
                if(wedding&&bride>=0&&!lunar.leap)Text("Tháng theo tuổi cô dâu: "+TamNguonRules.weddingMonth(bride,lunar.month))
                Text(reading?:if(lunar.leap)"Chưa có quy ước tháng nhuận trong bảng đã nhập" else "Không có dòng đã xác minh cho ngày này",color=if(reading==null)Muted else if(reading.startsWith("Xấu")||reading in listOf("Kỵ","Không ngày tốt theo bảng này"))UiPalette.bad else Gold,fontSize=18.sp)
                if(gate!=null){
                    Text("Cửa "+gate.gate+" · cung "+gate.palace,color=Gold,fontSize=18.sp)
                    Text(gate.explanation)
                    Text("Tam Ngươn Tiểu Lược · bài 41 · tr. in "+gate.printedPage+", lời thơ tr. 64 (PDF 64–65)",color=Muted,fontSize=12.sp)
                }else Text("Tam Ngươn Đại Lược · tr. in 63, PDF 64",color=Muted,fontSize=12.sp)
                if(reading!=null&&!monthMode)SaveDayButton(d,if(travel)"Xuất hành" else if(wedding)"Cưới hỏi" else "Dựng nhà")
            }
        }
    }
    if(count==0)Text("Không có ngày được ghi nhận trong bảng đã nhập.",color=Muted)
    DetailDisclosure("Phạm vi đối chiếu"){
        if(travel)Text("Bát-môn Tiểu-độn dùng 60 Can Chi ngày, tám cửa cố định và áp dụng bất kỳ tháng nào. Không dùng quy tắc Đại-độn đổi cửa theo ngày giờ. Sách có hai dòng ghi sáu ngày nhưng liệt kê chín tên; tra theo các tên in rõ.",color=Muted)
        else Text("Hai bảng được trình bày độc lập, chưa hợp thành phép chọn ngày hoàn chỉnh. Không suy ra tốt/xấu từ dòng chưa ghi. Không áp dụng bảng tháng thường cho tháng nhuận. Một số câu viết tắt hoặc thiếu chữ chưa được mã hóa; chưa xét đủ ngày bất tương và các điều kỵ ở những trang khác.",color=Muted)
        Text("Đây là tra cứu theo quan niệm cổ truyền, không phải dự báo được kiểm chứng.",color=Muted)
    }
}
@Composable internal fun ClassicalDirectionPanel(bearing:Double?=null){
    var palace by rememberSaveable{mutableIntStateOf(-1)}
    var birthYear by rememberSaveable{mutableStateOf("")}
    var male by rememberSaveable{mutableStateOf(true)}
    var auto by rememberSaveable{mutableStateOf(false)}
    var show by remember{mutableStateOf(false)}
    Panel{
        Text("Tám hướng theo cung phi",color=Gold,fontSize=20.sp)
        Text("Tra cung phi theo năm sinh âm lịch hoặc chọn cung đã biết.",color=Muted,fontSize=12.sp)
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
            FilterChip(!auto,{auto=false},{Text("Chọn cung")})
            FilterChip(auto,{auto=true},{Text("Tra năm sinh")})
        }
        if(auto){
            ProfilePicker{p->birthYear=VietCalendar.fromSolar(LocalDate.ofEpochDay(p.day)).year.toString();male=p.male}
            OutlinedTextField(birthYear,{birthYear=it.filter{ch->ch.isDigit()}.take(4)},label={Text("Năm sinh âm lịch")},singleLine=true,modifier=Modifier.fillMaxWidth())
            Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
                FilterChip(male,{male=true},{Text("Nam")})
                FilterChip(!male,{male=false},{Text("Nữ")})
            }
            val entry=birthYear.toIntOrNull()?.let{TamNguonRules.printedPalace(it)}
            if(entry!=null)Text("Cung phi: "+TamNguonRules.palaces[if(male)entry.male else entry.female]+" · Tam Ngươn Đồ Hình, tr. "+entry.pageLabel,color=Gold)
            else Text("Bảng sách chỉ ghi năm 1864–2043. Có thể chọn cung phi đã biết.",color=Muted)
        }
        if(!auto){
        Box{
            OutlinedButton(onClick={show=true},modifier=Modifier.fillMaxWidth()){Text(if(palace<0)"Chọn cung phi" else TamNguonRules.palaces[palace])}
            DropdownMenu(show,{show=false}){TamNguonRules.palaces.forEachIndexed{i,p->DropdownMenuItem(text={Text(p)},onClick={palace=i;show=false})}}
        }
        }
        val entry=if(auto)birthYear.toIntOrNull()?.let{TamNguonRules.printedPalace(it)}else null
        val chosen=if(auto)entry?.let{if(male)it.male else it.female}?:-1 else palace
        if(entry!=null){
            Text("Cung sanh: "+TamNguonRules.palaces[entry.birthPalace]+" · Mạng "+entry.element+" · Trực "+entry.truc)
            Text(entry.period+" · Tam Ngươn Đồ Hình, tr. in "+entry.pageLabel+" (PDF "+entry.pdfLabel+")",color=Muted,fontSize=12.sp)
        }
        if(chosen>=0){
            val current=bearing?.let{FengShuiEngine.direction(it).ordinal}
            if(current!=null){
                val r=TamNguonRules.direction(chosen,current)
                Text("Hướng đang đo: "+r.direction+" · "+r.fortune+" · "+r.rank,color=if(r.rank.contains("hung"))UiPalette.bad else UiPalette.good,fontSize=18.sp)
                HorizontalDivider()
            }
            (0..7).forEach{d->
                val r=TamNguonRules.direction(chosen,d)
                Text(r.direction+" · "+r.fortune+" · "+r.rank,color=if(r.rank.contains("hung"))UiPalette.bad else UiPalette.good)
            }
            Text("Tam Ngươn Đồ Hình · chữ Q, tr. in "+(24+chosen)+", PDF "+(25+chosen),color=Muted,fontSize=12.sp)
        }
        Text("Phân hạng đại kiết, tiểu kiết, đại hung, tiểu hung theo bảng cổ thư; không bảo đảm kết quả thực tế.",color=Muted,fontSize=12.sp)
    }
}
