package vn.hungit.huyenco

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

private val AuspiciousGreen get()=UiPalette.good
private val AuspiciousRed get()=UiPalette.bad
private val dateFormat=DateTimeFormatter.ofPattern("dd/MM/yyyy",Locale("vi","VN"))
private fun verdictColor(v:AuspiciousEngine.Verdict)=when(v){
    AuspiciousEngine.Verdict.MATCH->AuspiciousGreen
    AuspiciousEngine.Verdict.REVIEW->Gold
    AuspiciousEngine.Verdict.AVOID->AuspiciousRed
}

@Composable internal fun DayFacts(day:AuspiciousEngine.Day,expanded:Boolean=false){
    Text(day.date.format(dateFormat)+"  ·  "+day.canChi,fontSize=20.sp,color=Gold,fontWeight=FontWeight.SemiBold)
    Text("Âm lịch: "+day.lunar.label(),color=Muted)
    Text((if(day.isGood)"Hoàng đạo" else "Hắc đạo")+" · "+AuspiciousEngine.gods[day.god],color=if(day.isGood)AuspiciousGreen else AuspiciousRed)
    Text("Trực "+AuspiciousEngine.officers[day.officer])
    if(day.taboos.isNotEmpty())Text(day.taboos.joinToString(" · "),color=AuspiciousRed)
    Text("Giờ hoàng đạo",color=Gold,fontWeight=FontWeight.Medium)
    day.hours.filter{expanded || it.good}.forEach{h->
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(8.dp),verticalAlignment=Alignment.CenterVertically){
            Column(Modifier.weight(1f)){
                Text(h.canChi,fontSize=14.sp,color=if(h.good)AuspiciousGreen else Muted)
                if(expanded)Text(AuspiciousEngine.gods[h.god],fontSize=12.sp,color=Muted)
            }
            Text(h.range,fontSize=12.sp,color=Muted)
        }
    }
    if(expanded)Text("Giờ Tý hiển thị hai khoảng thuộc ngày dân sự đang xem; một số trường phái đổi ngày từ 23:00.",fontSize=12.sp,color=Muted)
}
@Composable internal fun AuspiciousScreen(initialDay:Long?=null,initialEvent:String?=null){
    Header("Vạn sự cát hung","Cổ thư và bộ lọc ngày giờ bổ sung")
    var mode by rememberSaveable{mutableStateOf(initialDay==null)}
    var eventName by rememberSaveable{mutableStateOf(AuspiciousEngine.Event.entries.firstOrNull{it.name==initialEvent}?.name?:AuspiciousEngine.Event.WEDDING.name)}
    val event=AuspiciousEngine.Event.valueOf(eventName)
    var selectedDay by rememberSaveable(initialDay){mutableStateOf(initialDay?:todayVN().toEpochDay())}
    val date=LocalDate.ofEpochDay(selectedDay)
    val month=YearMonth.from(date)
    var age1 by rememberSaveable{mutableIntStateOf(-1)}
    var age2 by rememberSaveable{mutableIntStateOf(-1)}
    var basisName by rememberSaveable{mutableStateOf(AuspiciousEngine.MonthBasis.LUNAR.name)}
    val basis=AuspiciousEngine.MonthBasis.valueOf(basisName)
    var excludeTaboos by rememberSaveable{mutableStateOf(true)}
    var requireGood by rememberSaveable{mutableStateOf(true)}
    var onlyMatch by rememberSaveable{mutableStateOf(true)}
    var weekends by rememberSaveable{mutableStateOf(false)}
    var expandedDate by rememberSaveable{mutableStateOf<Long?>(null)}
    val ages=listOf(age1,age2).filter{it>=0}
    Panel{
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
            FilterChip(selected=mode,onClick={mode=true},label={Text("Tìm trong tháng")})
            FilterChip(selected=!mode,onClick={mode=false},label={Text("Xem một ngày")})
        }
        var eventMenu by remember{mutableStateOf(false)}
        Text("Việc cần làm",color=Muted,fontSize=13.sp)
        Box{
            OutlinedButton(onClick={eventMenu=true},modifier=Modifier.fillMaxWidth()){Text(event.title+"  ▾")}
            DropdownMenu(expanded=eventMenu,onDismissRequest={eventMenu=false}){
                AuspiciousEngine.Event.entries.forEach{e->DropdownMenuItem(text={Text(e.title)},onClick={eventName=e.name;eventMenu=false})}
            }
        }
        if(mode){
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){
                TextButton(onClick={val d=date.minusMonths(1);if(d.year>=VietCalendar.MIN_YEAR)selectedDay=d.toEpochDay()}){Text("‹")}
                Text("Tháng ${month.monthValue}/${month.year}",color=Gold,fontSize=18.sp)
                TextButton(onClick={val d=date.plusMonths(1);if(d.year<=VietCalendar.MAX_YEAR)selectedDay=d.toEpochDay()}){Text("›")}
            }
        }
        SolarPicker(date){selectedDay=it.toEpochDay()}
        AgeDropdown(if(event==AuspiciousEngine.Event.WEDDING)"Tuổi cô dâu" else "Tuổi chủ sự",age1){age1=it}
        AgeDropdown(if(event==AuspiciousEngine.Event.WEDDING)"Tuổi chú rể" else "Tuổi người thứ hai (tùy chọn)",age2){age2=it}
        if(ages.size==2&&event==AuspiciousEngine.Event.WEDDING){
            HorizontalDivider()
            Text("Đối chiếu hai tuổi · Sách Coi Bói, tr.179",color=Gold,fontWeight=FontWeight.Medium)
            val relations=ClassicalRelations.compare(ages[0],ages[1])
            if(relations.isEmpty())Text("Không thấy cặp hợp, xung, hại hoặc nhóm hình đã nhập trong bảng này.",color=Muted)
            relations.forEach{Text(it,fontSize=13.sp)}
        }
        Text("Kết quả chọn ngày bên dưới là bộ lọc bổ sung, không phải phép chọn ngày cưới hoàn chỉnh trong Sách Coi Bói.",color=Muted,fontSize=12.sp)
        var filters by rememberSaveable{mutableStateOf(false)}
        TextButton(onClick={filters=!filters}){Text(if(filters)"Ẩn bộ lọc" else "Tùy chỉnh bộ lọc ›")}
        if(filters){
            Row(verticalAlignment=Alignment.CenterVertically){Checkbox(requireGood,{requireGood=it});Text("Chỉ chọn ngày hoàng đạo")}
            Row(verticalAlignment=Alignment.CenterVertically){Checkbox(excludeTaboos,{excludeTaboos=it});Text("Loại ngày kỵ dân gian")}
            if(mode)Row(verticalAlignment=Alignment.CenterVertically){Checkbox(weekends,{weekends=it});Text("Chỉ xem thứ Bảy và Chủ nhật")}
            Text("Quy ước thần trực ngày",color=Muted,fontSize=13.sp)
            AuspiciousEngine.MonthBasis.entries.forEach{b->Row(verticalAlignment=Alignment.CenterVertically){RadioButton(basis==b,{basisName=b.name});Text(b.label)}}
        }
    }
    if(mode){
        val results=remember(month,event,ages,basis,excludeTaboos,requireGood){
            AuspiciousEngine.month(month,event,ages,basis,excludeTaboos,requireGood)
        }
        val visible=results.filter{(!onlyMatch || it.verdict==AuspiciousEngine.Verdict.MATCH) && (!weekends || it.day.date.dayOfWeek.value>=6)}
        Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically){
            Text("${visible.size} ngày",fontSize=20.sp,color=Gold,modifier=Modifier.weight(1f))
            TextButton(onClick={onlyMatch=!onlyMatch}){Text(if(onlyMatch)"Xem tất cả" else "Chỉ ngày đạt")}
        }
        if(visible.isEmpty())Panel{Text("Không có ngày khớp bộ lọc.");Text("Có thể đổi tháng, tuổi hoặc xem tất cả để đối chiếu.",color=Muted)}
        visible.forEach{r->
            Panel{
                Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically){
                    Column(Modifier.weight(1f)){
                        Text(r.day.date.format(dateFormat),fontSize=22.sp,color=Gold)
                        Text("Âm ${r.day.lunar.day}/${r.day.lunar.month} · ${r.day.canChi}",fontSize=12.sp,color=Muted)
                    }
                    Text(r.verdict.label,color=verdictColor(r.verdict),fontSize=12.sp)
                }
                Text(AuspiciousEngine.gods[r.day.god]+" · Trực "+AuspiciousEngine.officers[r.day.officer])
                if(r.negatives.isNotEmpty())Text(r.negatives.joinToString(" · "),color=AuspiciousRed,fontSize=13.sp)
                val expanded=expandedDate==r.day.date.toEpochDay()
                TextButton(onClick={expandedDate=if(expanded)null else r.day.date.toEpochDay()}){Text(if(expanded)"Thu gọn" else "Chi tiết ngày giờ ›")}
                if(expanded){ResultDetails(r,ages);SaveDayButton(r.day.date,event.title)}
            }
        }
    }else{
        val result=remember(date,event,ages,basis,excludeTaboos,requireGood){
            AuspiciousEngine.evaluate(AuspiciousEngine.day(date,basis),event,ages,excludeTaboos,requireGood)
        }
        Panel{
            Text(result.verdict.label,color=verdictColor(result.verdict),fontSize=22.sp,fontWeight=FontWeight.SemiBold)
            ResultDetails(result,ages)
            SaveDayButton(result.day.date,event.title)
        }
    }
    DetailDisclosure("Phương pháp & phạm vi"){
        Text("Bộ lọc sử dụng thần trực ngày, 12 trực theo tiết khí, các ngày kỵ và địa chi lục xung. Không phải phép xác định vận hạn hay bảo đảm kết quả của công việc.",color=Muted,fontSize=13.sp)
        Text("Chưa xét đủ sao Ngọc Hạp, Nhị thập bát tú, Kim Lâu, Hoang Ốc, Tam Tai hoặc Bát tự. Nhận xe và một số trực theo việc là quy ước bộ lọc của ứng dụng.",color=Muted,fontSize=12.sp)
        Text("Nguồn bổ sung: Lịch Vạn Sự, GioHoangDao.vn, Tử Vi Các; tài liệu phương pháp trong repository.",color=Muted,fontSize=12.sp)
    }
}
@Composable private fun ResultDetails(r:AuspiciousEngine.Result,ages:List<Int>){
    DayFacts(r.day,true)
    if(ages.isNotEmpty()){
        HorizontalDivider()
        Text("Đối chiếu can chi ngày với tuổi · Sách Coi Bói, tr.179",color=Gold)
        ages.distinct().forEach{age->
            Text(ClassicEngine.years[age],fontWeight=FontWeight.Medium)
            val relations=ClassicalRelations.compare(r.day.dayIndex,age)
            if(relations.isEmpty())Text("Không có cặp được ghi nhận trong các bảng đã nhập.",fontSize=12.sp,color=Muted)
            relations.forEach{Text(it,fontSize=13.sp)}
        }
        Text("Đây là đối chiếu bảng can chi, không phải kết luận riêng của sách về hôn lễ.",fontSize=12.sp,color=Muted)
    }
    HorizontalDivider()
    Text("Bộ lọc ngày giờ bổ sung",color=Gold)
    if(r.positives.isNotEmpty()){
        Text("Điều thuận",color=AuspiciousGreen,fontWeight=FontWeight.Medium)
        r.positives.forEach{Text("• "+it,fontSize=13.sp)}
    }
    if(r.negatives.isNotEmpty()){
        Text("Điều kỵ",color=AuspiciousRed,fontWeight=FontWeight.Medium)
        r.negatives.forEach{Text("• "+it,fontSize=13.sp)}
    }
    if(r.neutral.isNotEmpty()){
        Text("Điều cần đối chiếu",color=Gold,fontWeight=FontWeight.Medium)
        r.neutral.forEach{Text("• "+it,fontSize=13.sp,color=Muted)}
    }
}
@Composable private fun AgeDropdown(label:String,age:Int,change:(Int)->Unit){
    var open by remember{mutableStateOf(false)}
    var query by remember{mutableStateOf("")}
    Text(label,color=Muted,fontSize=13.sp)
    Box{
        OutlinedButton(onClick={query="";open=true},modifier=Modifier.fillMaxWidth()){Text(if(age<0)"Không nhập tuổi  ▾" else ClassicEngine.years[age]+"  ▾")}
        DropdownMenu(open,{open=false},modifier=Modifier.heightIn(max=340.dp)){
            OutlinedTextField(query,{query=it},singleLine=true,label={Text("Tìm can chi")},modifier=Modifier.padding(horizontal=12.dp).width(220.dp))
            DropdownMenuItem(text={Text("Không nhập tuổi")},onClick={change(-1);open=false})
            ClassicEngine.years.forEachIndexed{i,n->
                if(n.contains(query.trim(),ignoreCase=true))DropdownMenuItem(text={Text(n)},onClick={change(i);open=false})
            }
        }
    }
}
