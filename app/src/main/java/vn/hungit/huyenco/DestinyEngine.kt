package vn.hungit.huyenco

import java.time.LocalDateTime
import java.time.Duration
import kotlin.math.floor
import kotlin.math.roundToLong

object DestinyEngine {
    private fun mod(a:Int,b:Int)=Math.floorMod(a,b)
    private fun index(stem:Int,branch:Int)=(0..59).first{it%10==stem&&it%12==branch}
    data class Pillar(val index:Int){
        val stem get()=index%10
        val branch get()=index%12
        val name get()=ClassicEngine.years[index]
        val element get()=VietCalendar.stemElements[stem]
        val napAm get()=FengShuiEngine.napAm(index).name
    }
    private val hidden=listOf(listOf(9),listOf(5,9,7),listOf(0,2,4),listOf(1),listOf(4,1,9),listOf(2,6,4),listOf(3,5),listOf(5,3,1),listOf(6,8,4),listOf(7),listOf(4,7,3),listOf(8,0))
    fun hiddenStems(branch:Int)=hidden[branch]
    fun tenGod(day:Int,other:Int):String{
        require(day in 0..9&&other in 0..9)
        val same=day%2==other%2
        return when(mod(other/2-day/2,5)){
            0->if(same)"Tỷ Kiên" else "Kiếp Tài"
            1->if(same)"Thực Thần" else "Thương Quan"
            2->if(same)"Thiên Tài" else "Chính Tài"
            3->if(same)"Thất Sát" else "Chính Quan"
            else->if(same)"Thiên Ấn" else "Chính Ấn"
        }
    }
    data class FourPillars(val pillars:List<Pillar>,val forward:Boolean,val termBoundary:LocalDateTime,val startMonths:Int,val major:List<Pillar>){
        val dayStem get()=pillars[2].stem
    }
    private fun sector(t:LocalDateTime)=floor(((VietCalendar.longitude(t)-315+360)%360)/30).toInt()
    // Locate first second in the new solar month, using the same approximate solar model.
    fun boundary(t:LocalDateTime,forward:Boolean):LocalDateTime{
        val s=sector(t)
        var lo=if(forward)t else t.minusDays(35)
        var hi=if(forward)t.plusDays(35) else t
        // 35 days may span more than one boundary, so find nearest bracket by one-day steps.
        if(forward){
            hi=t.plusDays(1)
            while(sector(hi)==s){lo=hi;hi=hi.plusDays(1)}
        }else{
            lo=t.minusDays(1)
            while(sector(lo)==s){hi=lo;lo=lo.minusDays(1)}
        }
        val old=sector(lo)
        while(Duration.between(lo,hi).seconds>1){
            val mid=lo.plusSeconds(Duration.between(lo,hi).seconds/2)
            if(sector(mid)==old)lo=mid else hi=mid
        }
        return hi
    }
    fun fourPillars(t:LocalDateTime,male:Boolean,lateZiNextDay:Boolean):FourPillars{
        require(t.year in VietCalendar.MIN_YEAR..VietCalendar.MAX_YEAR)
        val y=VietCalendar.yearIndex(VietCalendar.solarYear(t))
        val m=sector(t)
        val month=index(mod((y%10)*2+2+m,10),(m+2)%12)
        val d=VietCalendar.dayIndex(if(lateZiNextDay&&t.hour==23)t.toLocalDate().plusDays(1)else t.toLocalDate())
        val b=VietCalendar.hourBranch(t.toLocalTime())
        val h=index(mod((d%10)*2+b,10),b)
        val forward=(y%2==0)==male
        val edge=boundary(t,forward)
        val seconds=kotlin.math.abs(Duration.between(t,edge).seconds)
        // 3 days = 1 year, one day = 4 months. Round to nearest month for display.
        val start=(seconds/21600.0).roundToLong().toInt()
        val major=(1..10).map{Pillar(mod(month+if(forward)it else -it,60))}
        return FourPillars(listOf(Pillar(y),Pillar(month),Pillar(d),Pillar(h)),forward,edge,start,major)
    }
    val palaceNames=listOf("Mệnh","Huynh Đệ","Phu Thê","Tử Nữ","Tài Bạch","Tật Ách","Thiên Di","Nô Bộc","Quan Lộc","Điền Trạch","Phúc Đức","Phụ Mẫu")
    data class Star(val name:String,val primary:Boolean,val transformation:String?=null)
    data class Palace(val branch:Int,val stem:Int,val name:String,val body:Boolean,val stars:List<Star>,val limitAge:Int)
    data class ZiWei(val year:Pillar,val life:Int,val body:Int,val bureau:Int,val bureauElement:String,val palaces:List<Palace>,val forward:Boolean)
    fun emperor(day:Int,bureau:Int):Int{
        require(day in 1..30&&bureau in 2..6)
        val q=(day+bureau-1)/bureau
        val r=q*bureau-day
        return mod(2+q-1+if(r%2==0)r else -r,12)
    }
    private val transformations=listOf(
        listOf("Liêm Trinh","Phá Quân","Vũ Khúc","Thái Dương"),
        listOf("Thiên Cơ","Thiên Lương","Tử Vi","Thái Âm"),
        listOf("Thiên Đồng","Thiên Cơ","Văn Xương","Liêm Trinh"),
        listOf("Thái Âm","Thiên Đồng","Thiên Cơ","Cự Môn"),
        listOf("Tham Lang","Thái Âm","Hữu Bật","Thiên Cơ"),
        listOf("Vũ Khúc","Tham Lang","Thiên Lương","Văn Khúc"),
        listOf("Thái Dương","Vũ Khúc","Thiên Đồng","Thái Âm"),
        listOf("Cự Môn","Thái Dương","Văn Khúc","Văn Xương"),
        listOf("Thiên Lương","Tử Vi","Thiên Phủ","Vũ Khúc"),
        listOf("Phá Quân","Cự Môn","Thái Âm","Tham Lang")
    )
    fun ziWei(yearIndex:Int,month:Int,day:Int,hour:Int,male:Boolean):ZiWei{
        require(yearIndex in 0..59&&month in 1..12&&day in 1..30&&hour in 0..11)
        val life=mod(month+1-hour,12);val body=mod(month+1+hour,12)
        fun stem(b:Int)=mod(yearIndex%10*2+2+mod(b-2,12),10)
        val element=FengShuiEngine.napAm(index(stem(life),life)).element
        val bureau=mapOf("Thủy" to 2,"Mộc" to 3,"Kim" to 4,"Thổ" to 5,"Hỏa" to 6).getValue(element)
        val z=emperor(day,bureau);val f=mod(4-z,12)
        val stars=List(12){mutableListOf<Star>()}
        val changes=transformations[yearIndex%10]
        fun add(b:Int,name:String,primary:Boolean=false){
            val i=changes.indexOf(name)
            stars[mod(b,12)].add(Star(name,primary,if(i<0)null else listOf("Hóa Lộc","Hóa Quyền","Hóa Khoa","Hóa Kỵ")[i]))
        }
        listOf("Tử Vi" to 0,"Thiên Cơ" to -1,"Thái Dương" to -3,"Vũ Khúc" to -4,"Thiên Đồng" to -5,"Liêm Trinh" to -8).forEach{(n,o)->add(z+o,n,true)}
        listOf("Thiên Phủ" to 0,"Thái Âm" to 1,"Tham Lang" to 2,"Cự Môn" to 3,"Thiên Tướng" to 4,"Thiên Lương" to 5,"Thất Sát" to 6,"Phá Quân" to 10).forEach{(n,o)->add(f+o,n,true)}
        val loc=intArrayOf(2,3,5,6,5,6,8,9,11,0)[yearIndex%10]
        add(loc,"Lộc Tồn");add(loc+1,"Kình Dương");add(loc-1,"Đà La")
        add(10-hour,"Văn Xương");add(4+hour,"Văn Khúc")
        add(4+month-1,"Tả Phù");add(10-month+1,"Hữu Bật")
        add(11+hour,"Địa Kiếp");add(11-hour,"Thiên Không (theo bản nguồn)")
        val forward=(yearIndex%2==0)==male
        val palaces=(0..11).map{b->
            val age=bureau+10*mod(if(forward)b-life else life-b,12)
            Palace(b,stem(b),palaceNames[mod(life-b,12)],b==body,stars[b].toList(),age)
        }
        return ZiWei(Pillar(yearIndex),life,body,bureau,element,palaces,forward)
    }
}
