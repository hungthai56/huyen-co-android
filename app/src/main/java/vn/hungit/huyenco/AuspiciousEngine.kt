package vn.hungit.huyenco

import java.time.LocalDate
import java.time.LocalTime
import java.time.YearMonth

/** Bộ lọc phong tục phiên bản 1, nguồn bổ sung: docs/CHON_NGAY.md. */
object AuspiciousEngine {
    val gods=listOf("Thanh Long","Minh Đường","Thiên Hình","Chu Tước","Kim Quỹ","Bảo Quang","Bạch Hổ","Ngọc Đường","Thiên Lao","Huyền Vũ","Tư Mệnh","Câu Trận")
    val goodGods=setOf(0,1,4,5,7,10)
    val officers=listOf("Kiến","Trừ","Mãn","Bình","Định","Chấp","Phá","Nguy","Thành","Thu","Khai","Bế")
    enum class Event(val title:String,val suitable:Set<Int>,val avoid:Set<Int>){
        WEDDING("Cưới hỏi",setOf(4,8,10),setOf(1,6,7,11)),
        GROUND("Động thổ",setOf(5,8),setOf(0,4,6,7,9,11)),
        HOUSE("Nhập trạch",setOf(4,8,10),setOf(5,6,7,11)),
        BUSINESS("Khai trương",setOf(2,8,10),setOf(1,3,4,6,7,11)),
        TRAVEL("Xuất hành",setOf(0,10),setOf(3,5,6,7,9,11)),
        VEHICLE("Nhận xe",setOf(8,10),setOf(6,7,11)),
        CONTRACT("Ký hợp đồng",setOf(3,4,5,9),setOf(6,7)),
        GENERAL("Việc khác",emptySet(),setOf(6,7))
    }
    enum class MonthBasis(val label:String){ LUNAR("Tháng âm lịch"), SOLAR_TERM("Tháng tiết khí") }
    enum class Verdict(val label:String){ MATCH("Đạt bộ lọc"), REVIEW("Cần cân nhắc"), AVOID("Có điều kỵ") }
    data class Hour(val branch:Int,val god:Int,val canChi:String){
        val good get()=god in goodGods
        val range get()=if(branch==0)"00:00–01:00 / 23:00–24:00" else "%02d:00–%02d:00".format(branch*2-1,branch*2+1)
    }
    data class Day(val date:LocalDate,val lunar:VietCalendar.Lunar,val dayIndex:Int,val god:Int,val officer:Int,val hours:List<Hour>,val taboos:List<String>){
        val isGood get()=god in goodGods
        val canChi get()=ClassicEngine.years[dayIndex]
        val branch get()=dayIndex%12
    }
    data class Result(val day:Day,val verdict:Verdict,val positives:List<String>,val negatives:List<String>,val neutral:List<String>)
    fun mod12(n:Int)=Math.floorMod(n,12)
    fun dayGod(month:Int,branch:Int):Int{
        require(month in 1..12 && branch in 0..11)
        return mod12(branch-2*(month-1))
    }
    fun hourGod(dayBranch:Int,hourBranch:Int):Int{
        require(dayBranch in 0..11 && hourBranch in 0..11)
        return mod12(hourBranch-2*(dayBranch-2))
    }
    fun officer(dayBranch:Int,monthBranch:Int):Int=mod12(dayBranch-monthBranch)
    fun clash(dayBranch:Int,ageBranch:Int)=mod12(dayBranch-ageBranch)==6
    fun taboos(month:Int,day:Int):List<String>{
        require(month in 1..12 && day in 1..30)
        return buildList{
            if(day in setOf(3,7,13,18,22,27))add("Tam nương")
            if(day in setOf(5,14,23))add("Nguyệt kỵ")
            val fixed=intArrayOf(13,11,9,7,5,3,8,27,25,23,21,19)
            if(day==fixed[month-1] || (month==7 && day==29))add("Dương Công kỵ nhật")
        }
    }
    fun day(date:LocalDate,basis:MonthBasis=MonthBasis.LUNAR):Day{
        val l=VietCalendar.fromSolar(date)
        val index=VietCalendar.dayIndex(date)
        val b=index%12
        // Quy ước tính trực: ngày giao tiết được tính vào tháng mới.
        val solarBranch=ClassicEngine.branches.indexOf(VietCalendar.solarMonthCanChi(date.atTime(23,59,59)).substringAfter(" "))
        require(solarBranch>=0)
        val monthForGod=if(basis==MonthBasis.LUNAR)l.month else mod12(solarBranch-2)+1
        val hours=(0..11).map{h->Hour(h,hourGod(b,h),VietCalendar.hourCanChi(date,LocalTime.of(h*2,0)))}
        return Day(date,l,index,dayGod(monthForGod,b),officer(b,solarBranch),hours,taboos(l.month,l.day))
    }
    fun evaluate(day:Day,event:Event,ages:List<Int>,excludeTaboos:Boolean=true,requireGoodGod:Boolean=true):Result{
        require(ages.all{it in 0..59})
        val positives=mutableListOf<String>()
        val negatives=mutableListOf<String>()
        val neutral=mutableListOf<String>()
        if(day.isGood)positives.add("Hoàng đạo · "+gods[day.god])
        else if(requireGoodGod)negatives.add("Hắc đạo · "+gods[day.god])
        else neutral.add("Hắc đạo · "+gods[day.god])
        when(day.officer){
            in event.suitable->positives.add("Trực "+officers[day.officer]+" hợp bộ lọc việc này")
            in event.avoid->negatives.add("Trực "+officers[day.officer]+" thuộc nhóm kiêng")
            else->neutral.add("Trực "+officers[day.officer]+" không có quy tắc ưu tiên riêng")
        }
        day.taboos.forEach{if(excludeTaboos)negatives.add(it)else neutral.add(it+" (không loại theo cài đặt)")}
        ages.distinct().forEach{age->
            if(clash(day.branch,age%12))negatives.add("Lục xung tuổi "+ClassicEngine.years[age])
            else positives.add("Không lục xung tuổi "+ClassicEngine.years[age])
        }
        if(ages.isEmpty())neutral.add("Chưa đối chiếu tuổi chủ sự")
        if(day.lunar.leap)neutral.add("Tháng nhuận dùng bảng cùng tên tháng âm")
        val verdict=when{negatives.isNotEmpty()->Verdict.AVOID
            event==Event.GENERAL || day.officer in event.suitable->Verdict.MATCH
            else->Verdict.REVIEW}
        return Result(day,verdict,positives,negatives,neutral)
    }
    fun month(month:YearMonth,event:Event,ages:List<Int>,basis:MonthBasis=MonthBasis.LUNAR,excludeTaboos:Boolean=true,requireGoodGod:Boolean=true):List<Result>{
        require(month.year in VietCalendar.MIN_YEAR..VietCalendar.MAX_YEAR)
        return (1..month.lengthOfMonth()).map{evaluate(day(month.atDay(it),basis),event,ages,excludeTaboos,requireGoodGod)}
    }
}
