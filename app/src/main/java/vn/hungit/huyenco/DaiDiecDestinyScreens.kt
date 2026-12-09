package vn.hungit.huyenco

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate

@Composable private fun DaiDiecChoice(label:String,items:List<String>,selected:Int,select:(Int)->Unit){
    var expanded by remember{mutableStateOf(false)}
    Text(label,color=Muted,fontSize=13.sp)
    Box{
        OutlinedButton(onClick={expanded=true},modifier=Modifier.fillMaxWidth()){
            Text(items.getOrNull(selected)?:"Chọn "+label)
        }
        DropdownMenu(expanded,{expanded=false},modifier=Modifier.heightIn(max=340.dp)){
            items.forEachIndexed{i,title->
                DropdownMenuItem(text={Text(title)},onClick={select(i);expanded=false})
            }
        }
    }
}
@Composable internal fun DaiDiecDestinyScreen(){
    Header("Luận mạng cổ thư","Đại Diệc Toàn Bộ · Bài 8–11")
    var tab by rememberSaveable{mutableIntStateOf(0)}
    Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(6.dp)){
        listOf("Vận mạng","Mùa sanh","Sao & hạn").forEachIndexed{i,label->
            FilterChip(selected=tab==i,onClick={tab=i},label={Text(label,fontSize=12.sp)})
        }
    }
    when(tab){
        0->DaiDiecAgePanel()
        1->DaiDiecSeasonPanel()
        2->DaiDiecStarPanel()
    }
    Text("Tra cứu quan niệm cổ truyền, không phải dự báo được kiểm chứng. Nội dung sức khỏe trong sách không phải chẩn đoán y khoa.",color=Muted,fontSize=12.sp)
}
@Composable private fun DaiDiecAgePanel(){
    var yearIndex by rememberSaveable{mutableIntStateOf(-1)}
    Panel{
        ProfilePicker{p->yearIndex=VietCalendar.yearIndex(VietCalendar.fromSolar(LocalDate.ofEpochDay(p.day)).year)}
        DaiDiecChoice("Tuổi Can Chi",ClassicEngine.years,yearIndex){yearIndex=it}
    }
    val reading=DaiDiecDestiny.age(yearIndex)
    if(reading!=null)Panel{
        Text(ClassicEngine.years[reading.index],color=Gold,fontSize=27.sp)
        Text("Cung sanh "+reading.palace+" · Mạng "+reading.element+" · Trực "+reading.truc)
        Text("Trực ghi trong bài 11 dùng cho việc gác đòn dông, thả đòn tay; xem thêm bài 12, tr. in 61.",color=Muted,fontSize=12.sp)
        HorizontalDivider()
        Text("Đoán vận mạng",color=Gold,fontSize=20.sp)
        Text(reading.summary,style=MaterialTheme.typography.bodyLarge)
        AdviceSection(ClassicalAdvice.age(reading.index))
        Text("Đại Diệc Toàn Bộ · Bài 11 · tr. in "+reading.pages+" · Lược giải",color=Muted,fontSize=12.sp)
    }else if(yearIndex>=0)Panel{
        Text("Chưa nhập lời luận tuổi này",color=Gold,fontSize=18.sp)
        Text("Không tìm được mục tuổi tương ứng. Không dùng lời đoán của tuổi khác để thay thế.",color=Muted)
    }
    DetailDisclosure("Phạm vi dữ liệu"){
        Text("Đã nhập lược giải ${DaiDiecDestiny.ages.size}/60 tuổi, từ Giáp Tý đến Quý Hợi (tr. in 26–61, PDF 27–62). Lời luận theo tuổi Can Chi, không phải lá số Tử Vi Đẩu Số. Chưa chép toàn văn thơ hoặc tách đầy đủ lời luận riêng nam nữ.")
    }
}
@Composable private fun DaiDiecSeasonPanel(){
    var month by rememberSaveable{mutableIntStateOf(-1)}
    var element by rememberSaveable{mutableIntStateOf(-1)}
    var leap by rememberSaveable{mutableStateOf(false)}
    Panel{
        ProfilePicker{p->
            val lunar=VietCalendar.fromSolar(LocalDate.ofEpochDay(p.day))
            month=lunar.month-1
            leap=lunar.leap
            val printed=TamNguonBirthCatalog.find(lunar.year)
            element=DaiDiecDestiny.elements.indexOf(printed?.element?:"")
        }
        DaiDiecChoice("Tháng sanh âm lịch",List(12){"Tháng "+(it+1)},month){month=it}
        Row{Checkbox(checked=leap,onCheckedChange={leap=it});Text("Tháng nhuận",modifier=Modifier.padding(top=12.dp))}
        DaiDiecChoice("Mạng ngũ hành theo sách",DaiDiecDestiny.elements,element){element=it}
        Text("Nếu chọn hồ sơ, mạng được tra từ Tam Ngươn Đồ Hình tr. 6–14; ngoài phạm vi bảng phải chọn mạng đã biết.",color=Muted,fontSize=12.sp)
    }
    if(month>=0&&element>=0){
        if(leap)Panel{Text("Chưa có quy ước tháng nhuận trong bài 10.",color=Muted)}
        else{
            val r=DaiDiecDestiny.season(month+1,DaiDiecDestiny.elements[element])
            Panel{
                Text("Mùa "+r.season+" · Tháng thuộc "+r.monthElement,color=Gold)
                Text(r.status+" · "+r.explanation,color=if(r.explanation=="Tốt")UiPalette.good else UiPalette.bad,fontSize=26.sp)
                Text("Mạng "+DaiDiecDestiny.elements[element]+" gặp mùa "+r.season+" theo bảng Bốn mùa sanh.")
                Text("Đại Diệc Toàn Bộ · Bài 10 · tr. in 25–26 (PDF 26–27)",color=Muted,fontSize=12.sp)
                HorizontalDivider()
                DaiDiecDestiny.elements.forEach{e->
                    val other=DaiDiecDestiny.season(month+1,e)
                    Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
                        Text(e);Text(other.status+" · "+other.explanation,color=if(other.explanation=="Tốt")UiPalette.good else UiPalette.bad)
                    }
                }
            }
        }
    }
    Text("Bảng mùa và lời riêng của từng tuổi ở bài 11 là hai phép đối chiếu riêng. Không tự trộn thành kết luận tổng hợp.",color=Muted,fontSize=12.sp)
}
@Composable private fun DaiDiecStarPanel(){
    var star by rememberSaveable{mutableIntStateOf(-1)}
    var limit by rememberSaveable{mutableIntStateOf(-1)}
    var automatic by rememberSaveable{mutableStateOf(true)}
    var birthYear by rememberSaveable{mutableStateOf("")}
    var year by rememberSaveable{mutableStateOf(VietCalendar.fromSolar(todayVN()).year.toString())}
    var ageText by rememberSaveable{mutableStateOf("")}
    var byYear by rememberSaveable{mutableStateOf(true)}
    var male by rememberSaveable{mutableStateOf(true)}
    val age=if(byYear){
        val b=birthYear.toIntOrNull();val y=year.toIntOrNull()
        if(b!=null&&y!=null&&b in 1800..2099&&y in b..2099)y-b+1 else null
    }else ageText.toIntOrNull()
    val autoStar=age?.let{TamNguonAnnual.star(it,male)}
    val autoLimit=age?.let{TamNguonAnnual.limit(it,male)}
    Panel{
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
            FilterChip(automatic,{automatic=true},{Text("Theo tuổi")})
            FilterChip(!automatic,{automatic=false},{Text("Tra tên")})
        }
        if(automatic){
            Text("Bảng coi sao, coi hạn",color=Gold,fontSize=20.sp)
            Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
                FilterChip(byYear,{byYear=true},{Text("Theo năm")})
                FilterChip(!byYear,{byYear=false},{Text("Nhập tuổi")})
            }
            if(byYear){
                ProfilePicker{p->
                    birthYear=VietCalendar.fromSolar(LocalDate.ofEpochDay(p.day)).year.toString()
                    male=p.male
                }
                OutlinedTextField(birthYear,{birthYear=it.filter{c->c.isDigit()}.take(4)},label={Text("Năm sinh âm lịch")},singleLine=true,modifier=Modifier.fillMaxWidth())
                OutlinedTextField(year,{year=it.filter{c->c.isDigit()}.take(4)},label={Text("Năm âm lịch cần xem")},singleLine=true,modifier=Modifier.fillMaxWidth())
                Text("Quy ước nhập liệu: tuổi mụ = năm xem − năm sinh + 1. Bài 25 không ghi riêng cách đổi từ năm; có thể nhập tuổi trực tiếp.",color=Muted,fontSize=12.sp)
            }else OutlinedTextField(ageText,{ageText=it.filter{c->c.isDigit()}.take(3)},label={Text("Tuổi theo bảng")},singleLine=true,modifier=Modifier.fillMaxWidth())
            Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
                FilterChip(male,{male=true},{Text("Nam")})
                FilterChip(!male,{male=false},{Text("Nữ")})
            }
            if(age!=null){
                Text("Tuổi "+age,color=Gold,fontSize=20.sp)
                Text("Sao: "+(autoStar?:"Ngoài bảng 10–90 tuổi"))
                Text("Hạn: "+(autoLimit?:"Ngoài bảng 10–88 tuổi"))
                Text("Tam Ngươn Tiểu Lược · bài 25 · tr. in 47 (PDF 48)",color=Muted,fontSize=12.sp)
            }else Text("Nhập năm hoặc tuổi hợp lệ.",color=Muted)
        }else{
            DaiDiecChoice("Sao",DaiDiecDestiny.stars.map{it.name},star){star=it}
            DaiDiecChoice("Hạn",DaiDiecDestiny.limits.map{it.name},limit){limit=it}
        }
    }
    val selectedStar=if(automatic)DaiDiecDestiny.stars.firstOrNull{it.name==autoStar}else DaiDiecDestiny.stars.getOrNull(star)
    selectedStar?.let{s->
        Panel{
            Text(s.name,color=Gold,fontSize=26.sp)
            Text(s.summary)
            TamNguonRitualDetails.find(s.name)?.let{v->
                HorizontalDivider()
                Text("Tháng thuận – kỵ theo Tam Ngươn",color=Gold,fontSize=18.sp)
                Text(v.months)
                Text("Tam Ngươn Tiểu Lược · bài 28 · tr. in 49 (PDF 50).",color=Muted,fontSize=12.sp)
            }
            AdviceSection(ClassicalAdvice.star(s.name))
            HorizontalDivider()
            var showRitual by rememberSaveable(s.name){mutableStateOf(false)}
            TextButton(onClick={showRitual=!showRitual}){Text(if(showRitual)"Thu gọn nghi thức" else "Xem nghi thức dân gian trong sách")}
            if(showRitual){
                Text("Theo Đại Diệc Toàn Bộ · bài 8",color=Gold)
                Text("Ngày "+s.ritualDay+" âm lịch mỗi tháng · "+s.lamps+" ngọn đèn · hướng "+s.direction+" · bài vị giấy "+s.paper.lowercase()+".")
                TamNguonRitualDetails.find(s.name)?.let{v->
                    HorizontalDivider()
                    Text("Theo Tam Ngươn Tiểu Lược · bài 26",color=Gold)
                    Text("Ngày "+v.day+" âm lịch mỗi tháng · "+v.lamps+" ngọn đèn · hướng "+v.direction+" · bài vị giấy "+v.paper.lowercase()+". Cúng hạn hai ngọn đèn.")
                    Text(TamNguonRitualDetails.preparation)
                    Text("Tam Ngươn Tiểu Lược · tr. in 48 (PDF 49).",color=Muted,fontSize=12.sp)
                }
                TamNguonAnnual.variant(s.name)?.let{v->
                    Text("Điểm khác giữa hai bản in: "+v.description,color=Gold)
                }
                Text("Sách ghi cúng hạn dùng 2 ngọn đèn. Đây là ghi chép phong tục tự nguyện, không có bằng chứng bảo đảm giải hạn. Không cần mua lễ vật hay thực hiện nghi thức để sử dụng ứng dụng.",color=Muted,fontSize=13.sp)
            }
            Text("Đại Diệc Toàn Bộ · Bài 8 · tr. in "+s.pages,color=Muted,fontSize=12.sp)
        }
    }
    val selectedLimit=if(automatic)DaiDiecDestiny.limits.firstOrNull{it.name==autoLimit}else DaiDiecDestiny.limits.getOrNull(limit)
    selectedLimit?.let{h->
        Panel{
            Text(h.name,color=Gold,fontSize=26.sp)
            Text(h.summary)
            AdviceSection(ClassicalAdvice.limit(h.name))
            Text("Đại Diệc Toàn Bộ · Bài 9 · tr. in 25 (PDF 26)",color=Muted,fontSize=12.sp)
        }
    }
}
@Composable internal fun UnverifiedChartScreen(goClassical:()->Unit){
    Header("Tử vi & Bát tự","Chưa xác minh đủ nguồn")
    Panel{
        Text("Chưa cung cấp kết quả lá số",color=Gold,fontSize=20.sp)
        Text("Phép an sao của phiên bản cũ chưa được xác minh đầy đủ trong mười sách đã cung cấp. Tạm ngừng hiển thị kết quả để không gán nhầm nguồn.")
        Button(onClick=goClassical,modifier=Modifier.fillMaxWidth()){Text("Tra luận mạng theo Đại Diệc Toàn Bộ")}
    }
}

@Composable private fun AdviceSection(advice:ClassicalAdvice.Advice?){
    HorizontalDivider()
    Text("Lời khuyên · Dưỡng cát, tránh hung",color=Gold,fontSize=18.sp)
    if(advice!=null){
        Text(advice.text,style=MaterialTheme.typography.bodyLarge)
        Text(advice.source+" · Lược giải",color=Muted,fontSize=12.sp)
    }else Text("Chưa xác minh được lời khuyên hoặc cách hóa giải riêng trong phần sách đã nhập.",color=Muted,fontSize=13.sp)
    Text("Lời khuyên cổ truyền không bảo đảm thay đổi vận mệnh. Khi có vấn đề thực tế về sức khỏe, pháp lý hoặc tiền bạc, hãy xử lý theo tình trạng thực tế.",color=Muted,fontSize=12.sp)
}
