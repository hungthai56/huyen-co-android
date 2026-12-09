package vn.hungit.huyenco

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import kotlin.math.*

/**
 * Vietnamese civil lunisolar calendar, UTC+7 (1976–2099).
 * Approximate astronomical new moon and solar longitude (Meeus), month rules
 * described by Hồ Ngọc Đức. This is a separate implementation; not a rule
 * transcribed from the historical Sách Coi Số.
 */
object VietCalendar {
    const val MIN_YEAR=1976
    const val MAX_YEAR=2099
    private const val ZONE=7.0
    private const val EPOCH=2415021.076998695
    private const val SYNODIC=29.530588853
    private fun jd(date:LocalDate)=date.toEpochDay().toInt()+2440588
    private fun date(jdn:Int)=LocalDate.ofEpochDay((jdn-2440588).toLong())
    private fun sinD(x:Double)=sin(Math.toRadians(x))
    private fun norm(x:Double)=((x%360)+360)%360
    private fun mod(x:Int,n:Int)=Math.floorMod(x,n)
    private fun newMoon(k:Int):Double {
        val t=k/1236.85; val t2=t*t; val t3=t2*t
        val base=2415020.75933+29.53058868*k+0.0001178*t2-0.000000155*t3+
            0.00033*sinD(166.56+132.87*t-0.009173*t2)
        val m=359.2242+29.10535608*k-0.0000333*t2-0.00000347*t3
        val p=306.0253+385.81691806*k+0.0107306*t2+0.00001236*t3
        val f=21.2964+390.67050646*k-0.0016528*t2-0.00000239*t3
        val c=(0.1734-0.000393*t)*sinD(m)+0.0021*sinD(2*m)-0.4068*sinD(p)+
            0.0161*sinD(2*p)-0.0004*sinD(3*p)+0.0104*sinD(2*f)-
            0.0051*sinD(m+p)-0.0074*sinD(m-p)+0.0004*sinD(2*f+m)-
            0.0004*sinD(2*f-m)-0.0006*sinD(2*f+p)+0.0010*sinD(2*f-p)+0.0005*sinD(2*p+m)
        val dt=if(t < -11) 0.001+0.000839*t+0.0002261*t2-0.00000845*t3-0.000000081*t*t3
            else -0.000278+0.000265*t+0.000262*t2
        return base+c-dt
    }
    private fun moonDay(k:Int)=floor(newMoon(k)+0.5+ZONE/24).toInt()
    private fun solarLongitude(utcJulian:Double):Double {
        val t=(utcJulian-2451545.0)/36525; val t2=t*t
        val m=357.52910+35999.05030*t-0.0001559*t2-0.00000048*t2*t
        val l=280.46645+36000.76983*t+0.0003032*t2
        val d=(1.914600-0.004817*t-0.000014*t2)*sinD(m)+
            (0.019993-0.000101*t)*sinD(2*m)+0.000290*sinD(3*m)
        return norm(l+d)
    }
    private fun sector(jdn:Int)=floor(solarLongitude(jdn-0.5-ZONE/24)/30).toInt()
    private fun winterMonth(y:Int):Int {
        val december=jd(LocalDate.of(y,12,31))
        var k=floor((december-EPOCH)/SYNODIC).toInt()
        while(moonDay(k+1)<=december)k++
        while(moonDay(k)>december)k--
        val candidate=moonDay(k)
        return if(sector(candidate)>=9)moonDay(k-1) else candidate
    }
    private data class Month(val start:Int,val end:Int,val number:Int,val year:Int,val leap:Boolean)
    private fun monthsAfterWinter(y:Int):List<Month>{
        val start=winterMonth(y); val end=winterMonth(y+1)
        var k=round((start-EPOCH)/SYNODIC).toInt()
        check(moonDay(k)==start)
        val bounds=mutableListOf(start)
        while(bounds.last()<end && bounds.size<15){k++;bounds.add(moonDay(k))}
        check(bounds.last()==end && bounds.size in 13..14)
        val hasLeap=bounds.size==14
        var inserted=false; var number=11; var year=y
        return (0 until bounds.lastIndex).map { i ->
            val leap=hasLeap && i>0 && !inserted && sector(bounds[i])==sector(bounds[i+1])
            if(leap)inserted=true
            else if(i>0){number=number%12+1;if(number==1)year++}
            Month(bounds[i],bounds[i+1],number,year,leap)
        }.also { check(!hasLeap || inserted) }
    }
    data class Lunar(val day:Int,val month:Int,val year:Int,val leap:Boolean,val length:Int) {
        fun label()="$day/$month/$year"+if(leap)" (nhuận)" else ""
    }
    fun fromSolar(d:LocalDate):Lunar {
        require(d.year in MIN_YEAR..MAX_YEAR)
        val n=jd(d)
        val y=if(n<winterMonth(d.year))d.year-1 else d.year
        val m=monthsAfterWinter(y).first { n in it.start until it.end }
        return Lunar(n-m.start+1,m.number,m.year,m.leap,m.end-m.start)
    }
    fun toSolar(day:Int,month:Int,year:Int,leap:Boolean=false):LocalDate? {
        if(year !in (MIN_YEAR-1)..MAX_YEAR || month !in 1..12 || day !in 1..30)return null
        val m=(monthsAfterWinter(year-1)+monthsAfterWinter(year)).firstOrNull {
            it.number==month && it.year==year && it.leap==leap
        }?:return null
        if(day>m.end-m.start)return null
        return date(m.start+day-1).takeIf{it.year in MIN_YEAR..MAX_YEAR}
    }
    fun yearIndex(year:Int)=mod(year-1984,60)
    fun dayIndex(d:LocalDate)=mod(jd(d)+49,60)
    fun hourBranch(t:LocalTime)=((t.hour+1)/2)%12
    fun hourCanChi(d:LocalDate,t:LocalTime):String {
        val b=hourBranch(t)
        return ClassicEngine.stems[mod((dayIndex(d)%10)*2+b,10)]+" "+ClassicEngine.branches[b]
    }
    fun lunarMonthCanChi(l:Lunar):String {
        val b=(l.month+1)%12
        val s=mod((yearIndex(l.year)%10)*2+l.month+1,10)
        return ClassicEngine.stems[s]+" "+ClassicEngine.branches[b]
    }
    private val terms=listOf("Xuân phân","Thanh minh","Cốc vũ","Lập hạ","Tiểu mãn","Mang chủng","Hạ chí","Tiểu thử","Đại thử","Lập thu","Xử thử","Bạch lộ","Thu phân","Hàn lộ","Sương giáng","Lập đông","Tiểu tuyết","Đại tuyết","Đông chí","Tiểu hàn","Đại hàn","Lập xuân","Vũ thủy","Kinh trập")
    fun longitude(t:LocalDateTime)=solarLongitude(jd(t.toLocalDate())-0.5+(t.toLocalTime().toSecondOfDay()/86400.0)-ZONE/24)
    fun term(t:LocalDateTime)=terms[floor(longitude(t)/15).toInt()]
    // Sách Coi Số trang 3–5: lập xuân and tiết-lệnh boundaries.
    // Solar longitude is an approximation; near boundary requires verification.
    fun solarYear(t:LocalDateTime):Int {
        val l=longitude(t)
        return if(t.monthValue<=2 && l>=270 && l<315)t.year-1 else t.year
    }
    fun solarMonthCanChi(t:LocalDateTime):String {
        val n=floor(norm(longitude(t)-315)/30).toInt()
        val b=(n+2)%12; val s=mod((yearIndex(solarYear(t))%10)*2+2+n,10)
        return ClassicEngine.stems[s]+" "+ClassicEngine.branches[b]
    }
    val stemElements=listOf("Mộc","Mộc","Hỏa","Hỏa","Thổ","Thổ","Kim","Kim","Thủy","Thủy")
    val branchElements=listOf("Thủy","Thổ","Mộc","Mộc","Thổ","Hỏa","Hỏa","Thổ","Kim","Kim","Thổ","Thủy")
    val animals=listOf("Chuột","Trâu","Hổ","Mèo","Rồng","Rắn","Ngựa","Dê","Khỉ","Gà","Chó","Heo")
    fun polarity(i:Int)=if(i%2==0)"Dương" else "Âm"
}
