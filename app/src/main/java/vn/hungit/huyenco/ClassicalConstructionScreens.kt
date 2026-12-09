package vn.hungit.huyenco

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate

@Composable private fun ConstructionChoice(label:String,items:List<String>,selected:Int,onPick:(Int)->Unit){
    var open by remember{mutableStateOf(false)}
    Box{
        OutlinedButton(onClick={open=true},modifier=Modifier.fillMaxWidth()){
            Text(label+": "+(items.getOrNull(selected)?:"Chọn"))
        }
        DropdownMenu(open,{open=false},modifier=Modifier.heightIn(max=360.dp)){
            items.forEachIndexed{i,v->DropdownMenuItem(text={Text(v)},onClick={onPick(i);open=false})}
        }
    }
}
@Composable internal fun ClassicalHouseAgeScreen(){
    Header("Tuổi cất nhà","Tam Ngươn Tiểu Lược · bài 21, 25, 27")
    var birth by rememberSaveable{mutableStateOf("")}
    var target by rememberSaveable{mutableStateOf(VietCalendar.fromSolar(todayVN()).year.toString())}
    var male by rememberSaveable{mutableStateOf(true)}
    val b=birth.toIntOrNull();val y=target.toIntOrNull()
    val age=if(b!=null&&y!=null&&b in 1800..2099&&y in b..2099)y-b+1 else null
    Panel{
        ProfilePicker{p->birth=VietCalendar.fromSolar(LocalDate.ofEpochDay(p.day)).year.toString();male=p.male}
        OutlinedTextField(birth,{birth=it.filter{c->c.isDigit()}.take(4)},label={Text("Năm sinh âm lịch")},singleLine=true,modifier=Modifier.fillMaxWidth())
        OutlinedTextField(target,{target=it.filter{c->c.isDigit()}.take(4)},label={Text("Năm cất nhà âm lịch")},singleLine=true,modifier=Modifier.fillMaxWidth())
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
            FilterChip(male,{male=true},{Text("Nam")})
            FilterChip(!male,{male=false},{Text("Nữ")})
        }
        Text("Quy ước nhập liệu tuổi mụ = năm xem − năm sinh + 1; không phải công thức ghi ở bài 21.",color=Muted,fontSize=12.sp)
    }
    if(age!=null&&b!=null&&y!=null){
        val idx=VietCalendar.yearIndex(b)
        val exempt=idx in TamNguonAnnual.exemptBirthIndices
        val listed=age in TamNguonAnnual.listedAges
        val star=TamNguonAnnual.star(age,male)
        val tai=TamNguonAnnual.tamTaiYears(idx%12)
        val inTai=VietCalendar.yearIndex(y)%12 in tai
        Panel{
            Text(ClassicEngine.years[idx]+" · "+age+" tuổi",color=Gold,fontSize=22.sp)
            Text("Kim Lâu – Hoan Ốc (bảng bài 21)",color=Gold,fontSize=18.sp)
            Text(when{
                exempt->"Nằm trong tám tuổi được sách ghi cất nhà năm nào cũng được, khỏi kỵ Kim Lâu, Hoan Ốc."
                listed->"Số tuổi nằm trong danh sách tuổi cất được cho 52 tuổi Can Chi còn lại; sách dặn tránh Thái Bạch và Tam Tai."
                else->"Không nằm trong danh sách tuổi cất được đã in. Không đủ căn cứ để kết luận riêng phạm Kim Lâu hay Hoan Ốc."
            },color=if(exempt||listed)UiPalette.good else Muted)
            Text("Tam Ngươn Tiểu Lược · bài 21 · tr. in 43 (PDF 44).",color=Muted,fontSize=12.sp)
            HorizontalDivider()
            Text("Sao năm xem: "+(star?:"Ngoài bảng tuổi"),color=if(star=="Thái Bạch")UiPalette.bad else Gold)
            Text(if(star=="Thái Bạch"&&!exempt)"Bài 21 dặn tránh sao Thái Bạch." else "Đối chiếu tên sao theo bảng bài 25.")
            Text("Tam Ngươn Tiểu Lược · tr. in 47.",color=Muted,fontSize=12.sp)
            HorizontalDivider()
            Text("Tam Tai: "+if(inTai)"Năm nằm trong ba năm Tam Tai" else "Năm không thuộc ba chi được liệt kê",color=if(inTai)UiPalette.bad else Gold)
            Text("Ba chi năm kỵ: "+tai.joinToString(", "){ClassicEngine.branches[it]})
            Text("Tam Ngươn Tiểu Lược · bài 27 · tr. in 48–49.",color=Muted,fontSize=12.sp)
            if(exempt)Text("Bài 21 nêu ngoại lệ cho tám tuổi; bảng sao và Tam Tai vẫn được trình bày riêng, không gộp thành phán quyết.",color=Muted,fontSize=12.sp)
            Text("Chưa xét đủ tháng, ngày, giờ, hướng và phép Kim Lâu/Hoan Ốc riêng; không kết luận tổng thể nên hay không nên xây nhà.",color=Muted,fontSize=12.sp)
        }
    }
    ConstructionTrucPanel()
}
@Composable private fun ConstructionTrucPanel(){
    var ageIndex by rememberSaveable{mutableIntStateOf(-1)}
    var purlin by rememberSaveable{mutableIntStateOf(-1)}
    Panel{
        Text("Trực gác đòn dông – thả đòn tay",color=Gold,fontSize=20.sp)
        ProfilePicker{p->ageIndex=VietCalendar.yearIndex(VietCalendar.fromSolar(LocalDate.ofEpochDay(p.day)).year)}
        ConstructionChoice("Tuổi chủ đòn dông",ClassicEngine.years,ageIndex){ageIndex=it}
        ConstructionChoice("Trực đòn tay đã biết",ConstructionTruc.names,purlin){purlin=it}
        TextButton(onClick={ageIndex=40;purlin=ConstructionTruc.names.indexOf("Thành")}){Text("Xem ví dụ Giáp Thìn, 8 đòn tay trong bài 12")}
        val a=DaiDiecDestiny.age(ageIndex)
        val p=ConstructionTruc.names.getOrNull(purlin)
        if(a!=null){
            Text("Đòn dông: trực "+a.truc+" · hành "+ConstructionTruc.element(a.truc))
            Text("Đại Diệc Toàn Bộ · bài 11 · tr. in "+a.pages,color=Muted,fontSize=12.sp)
        }
        if(p!=null)Text("Đòn tay: trực "+p+" · hành "+ConstructionTruc.element(p))
        if(a!=null&&p!=null){
            val rel=ConstructionTruc.compare(a.truc,p)
            if(rel!=null){
                HorizontalDivider()
                Text(rel.label,color=if(rel==ConstructionTruc.Relation.RIDGE_OVERCOMES||rel==ConstructionTruc.Relation.PURLIN_OVERCOMES)UiPalette.bad else Gold,fontSize=20.sp)
                Text(ConstructionTruc.explanation(rel))
                Text("Đại Diệc Toàn Bộ · bài 12 · tr. in 61–62; Tam Ngươn Đồ Hình · tr. in 22–23.",color=Muted,fontSize=12.sp)
            }
        }
        Text("Bài 12 nêu ví dụ 8 đòn tay nhưng chưa xác minh được phép đếm tổng quát. Chỉ so sánh hai Trực đã biết; không tự tính Trực từ số lượng đòn tay.",color=Muted,fontSize=12.sp)
    }
    DetailDisclosure("Bảng 12 Trực theo ngũ hành"){
        ConstructionTruc.names.forEach{t->Text(t+" · "+ConstructionTruc.element(t))}
        Text("Tam Ngươn Đồ Hình · trang in 23 (PDF 24).",color=Muted,fontSize=12.sp)
        Text("Đây là phong tục cổ truyền, không thay cho thiết kế kết cấu và tiêu chuẩn an toàn xây dựng.",color=Muted,fontSize=12.sp)
    }
}
