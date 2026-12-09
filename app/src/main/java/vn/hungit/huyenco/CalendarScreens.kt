package vn.hungit.huyenco

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.YearMonth
import java.time.ZoneOffset

internal fun todayVN()=LocalDate.now(ZoneOffset.ofHours(7))

@Composable internal fun SolarPicker(date:LocalDate,onDate:(LocalDate)->Unit){
    val context=LocalContext.current
    OutlinedButton(onClick={
        DatePickerDialog(context,if(UiPalette.dark)android.R.style.Theme_Material_Dialog_Alert else android.R.style.Theme_Material_Light_Dialog_Alert,{_,y,m,d->onDate(LocalDate.of(y,m+1,d))},date.year,date.monthValue-1,date.dayOfMonth).apply {
            datePicker.minDate=LocalDate.of(VietCalendar.MIN_YEAR,1,1).atStartOfDay(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli()
            datePicker.maxDate=LocalDate.of(VietCalendar.MAX_YEAR,12,31).atStartOfDay(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli()
            show()
        }
    },modifier=Modifier.fillMaxWidth()){Text("${date.dayOfMonth}/${date.monthValue}/${date.year}  ·  Chọn ngày")}
}
@Composable internal fun BirthTimePicker(hour:Int,minute:Int,onTime:(Int,Int)->Unit){
    val context=LocalContext.current
    OutlinedButton(onClick={TimePickerDialog(context,if(UiPalette.dark)android.R.style.Theme_Material_Dialog_Alert else android.R.style.Theme_Material_Light_Dialog_Alert,{_,h,m->onTime(h,m)},hour,minute,true).show()},modifier=Modifier.fillMaxWidth()){
        Text("%02d:%02d".format(hour,minute)+"  ·  Giờ "+ClassicEngine.branches[VietCalendar.hourBranch(LocalTime.of(hour,minute))])
    }
}
@Composable internal fun CalendarScreen(openDay:(LocalDate)->Unit){
    Header("Lịch âm dương","Lịch Việt Nam · UTC+7")
    var day by rememberSaveable{mutableStateOf(todayVN().toEpochDay())}
    val date=LocalDate.ofEpochDay(day)
    val lunar=remember(date){VietCalendar.fromSolar(date)}
    var mode by rememberSaveable{mutableStateOf(false)}
    var ld by rememberSaveable{mutableStateOf("1")}
    var lm by rememberSaveable{mutableStateOf("1")}
    var ly by rememberSaveable{mutableStateOf(todayVN().year.toString())}
    var leap by rememberSaveable{mutableStateOf(false)}
    var error by remember{mutableStateOf("")}
    Panel{
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
            FilterChip(selected=!mode,onClick={mode=false},label={Text("Dương → Âm")})
            FilterChip(selected=mode,onClick={
                mode=true;ld=lunar.day.toString();lm=lunar.month.toString();ly=lunar.year.toString();leap=lunar.leap;error=""
            },label={Text("Âm → Dương")})
        }
        if(!mode)SolarPicker(date){day=it.toEpochDay()}
        else {
            Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
                OutlinedTextField(ld,{ld=it.filter{c->c.isDigit()}.take(2);error=""},label={Text("Ngày")},modifier=Modifier.weight(1f),singleLine=true,keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(keyboardType=androidx.compose.ui.text.input.KeyboardType.Number))
                OutlinedTextField(lm,{lm=it.filter{c->c.isDigit()}.take(2);error=""},label={Text("Tháng")},modifier=Modifier.weight(1f),singleLine=true,keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(keyboardType=androidx.compose.ui.text.input.KeyboardType.Number))
                OutlinedTextField(ly,{ly=it.filter{c->c.isDigit()}.take(4);error=""},label={Text("Năm")},modifier=Modifier.weight(1.4f),singleLine=true,keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(keyboardType=androidx.compose.ui.text.input.KeyboardType.Number))
            }
            Row(verticalAlignment=androidx.compose.ui.Alignment.CenterVertically){Checkbox(leap,{leap=it;error=""});Text("Tháng nhuận")}
            Button(onClick={
                val result=VietCalendar.toSolar(ld.toIntOrNull()?:0,lm.toIntOrNull()?:0,ly.toIntOrNull()?:0,leap)
                if(result==null)error="Ngày âm không tồn tại hoặc ngoài phạm vi hỗ trợ."
                else{day=result.toEpochDay();error=""}
            },modifier=Modifier.fillMaxWidth()){Text("Đổi sang ngày dương")}
            if(error.isNotEmpty())Text(error,color=MaterialTheme.colorScheme.error)
        }
    }
    Panel{
        Text("THÁNG ${date.monthValue} / ${date.year}",color=Gold,fontWeight=FontWeight.SemiBold)
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
            TextButton(onClick={val d=date.minusMonths(1);if(d.year>=VietCalendar.MIN_YEAR)day=d.toEpochDay()}){Text("‹ Tháng trước")}
            TextButton(onClick={day=todayVN().toEpochDay();mode=false}){Text("Hôm nay")}
            TextButton(onClick={val d=date.plusMonths(1);if(d.year<=VietCalendar.MAX_YEAR)day=d.toEpochDay()}){Text("Sau ›")}
        }
        Row(Modifier.fillMaxWidth()){listOf("T2","T3","T4","T5","T6","T7","CN").forEach{Text(it,modifier=Modifier.weight(1f),fontSize=11.sp,color=Muted,textAlign=androidx.compose.ui.text.style.TextAlign.Center)}}
        val month=YearMonth.from(date)
        val offset=month.atDay(1).dayOfWeek.value-1
        val count=month.lengthOfMonth()
        repeat((offset+count+6)/7){r->
            Row(Modifier.fillMaxWidth()){
                repeat(7){c->
                    val n=r*7+c-offset+1
                    if(n !in 1..count)Spacer(Modifier.weight(1f))
                    else{
                        val d=month.atDay(n)
                        val l=remember(d){VietCalendar.fromSolar(d)}
                        Surface(onClick={day=d.toEpochDay();mode=false},modifier=Modifier.weight(1f).height(48.dp).padding(1.dp),
                            color=if(d==date)Gold else Jade,contentColor=if(d==date)Ink else Paper,shape=androidx.compose.foundation.shape.RoundedCornerShape(8.dp)){
                            Column(verticalArrangement=Arrangement.Center,horizontalAlignment=androidx.compose.ui.Alignment.CenterHorizontally){
                                Text(n.toString(),fontSize=15.sp,fontWeight=FontWeight.Medium)
                                Text(if(l.day==1)"1/${l.month}" else l.day.toString(),fontSize=10.sp)
                            }
                        }
                    }
                }
            }
        }
    }
    Panel{
        Text("Ngày ${date.dayOfMonth}/${date.monthValue}/${date.year}",fontSize=24.sp,color=Gold)
        Text("Âm lịch: "+lunar.label(),fontSize=19.sp)
        Text("Năm "+ClassicEngine.years[VietCalendar.yearIndex(lunar.year)])
        Text("Tháng "+VietCalendar.lunarMonthCanChi(lunar))
        Text("Ngày "+ClassicEngine.years[VietCalendar.dayIndex(date)])
        Text("Tiết khí lúc 12:00: "+VietCalendar.term(date.atTime(12,0)))
        Text("Can chi theo tiết lệnh: "+VietCalendar.solarMonthCanChi(date.atTime(12,0)),color=Muted)
        Text("Tháng âm có ${lunar.length} ngày. Tiết khí tính gần đúng tại giờ Việt Nam.",fontSize=12.sp,color=Muted)
        val facts=remember(date){AuspiciousEngine.day(date)}
        HorizontalDivider()
        Text((if(facts.isGood)"Hoàng đạo" else "Hắc đạo")+" · "+AuspiciousEngine.gods[facts.god],color=Gold)
        Text("Trực "+AuspiciousEngine.officers[facts.officer])
        if(facts.taboos.isNotEmpty())Text(facts.taboos.joinToString(" · "),color=MaterialTheme.colorScheme.error)
        OutlinedButton(onClick={openDay(date)},modifier=Modifier.fillMaxWidth()){Text("Xem ngày giờ chi tiết")}
    }
    Text("Phạm vi dương lịch 1976–2099. Các ngày sát thời điểm sóc hoặc giao tiết cần đối chiếu lịch thiên văn chính xác.",fontSize=12.sp,color=Muted)
}
@Composable internal fun ElementsScreen(){
    Header("Can chi & Ngũ hành","Sách Coi Số · trang in 1–3")
    var y by rememberSaveable{mutableStateOf(todayVN().year.toString())}
    val index=y.toIntOrNull()?.takeIf{it in 1..9999}?.let{VietCalendar.yearIndex(it)}
    Panel{
        OutlinedTextField(y,{y=it.filter{c->c.isDigit()}.take(4)},label={Text("Năm can chi")},singleLine=true,modifier=Modifier.fillMaxWidth(),keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(keyboardType=androidx.compose.ui.text.input.KeyboardType.Number))
        if(index!=null){
            val s=index%10;val b=index%12
            Text(ClassicEngine.years[index],fontSize=30.sp,color=Gold)
            Text("Con giáp: "+VietCalendar.animals[b])
            Text("Thiên can: ${ClassicEngine.stems[s]} · ${VietCalendar.stemElements[s]} · ${VietCalendar.polarity(s)}")
            Text("Địa chi: ${ClassicEngine.branches[b]} · ${VietCalendar.branchElements[b]} · ${VietCalendar.polarity(b)}")
            Text("Đây là hành của can và chi, không phải bảng nạp âm. Năm nhập là năm can chi đã xác định, không suy ra từ ngày sinh.",fontSize=12.sp,color=Muted)
        }
    }
    Panel{
        Text("Ngũ hành tương sinh",color=Gold,fontSize=20.sp)
        Text("Mộc → Hỏa → Thổ → Kim → Thủy → Mộc")
        HorizontalDivider()
        Text("Ngũ hành tương khắc",color=Gold,fontSize=20.sp)
        Text("Mộc → Thổ → Thủy → Hỏa → Kim → Mộc")
        Text("Nguồn: Sách Coi Bói · trang in 180–181.",color=Muted,fontSize=12.sp)
    }
    Panel{
        Text("Mười thiên can",color=Gold,fontSize=20.sp)
        ClassicEngine.stems.forEachIndexed{i,n->Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){Text(n);Text(VietCalendar.polarity(i)+" · "+VietCalendar.stemElements[i],color=Muted)}}
    }
    Panel{
        Text("Mười hai địa chi",color=Gold,fontSize=20.sp)
        ClassicEngine.branches.forEachIndexed{i,n->Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){Text(n+" · "+VietCalendar.animals[i]);Text(VietCalendar.polarity(i)+" · "+VietCalendar.branchElements[i],color=Muted)}}
    }
}
