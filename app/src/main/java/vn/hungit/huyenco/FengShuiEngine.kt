package vn.hungit.huyenco

import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.math.floor

/** Independent traditional reference rules; conventions in docs/PHONG_THUY.md. */
object FengShuiEngine {
    enum class Sex(val label:String){ MALE("Nam"), FEMALE("Nữ") }
    data class NapAm(val name:String,val element:String)
    private val napNames=listOf(
        "Hải Trung Kim","Lô Trung Hỏa","Đại Lâm Mộc","Lộ Bàng Thổ","Kiếm Phong Kim","Sơn Đầu Hỏa",
        "Giản Hạ Thủy","Thành Đầu Thổ","Bạch Lạp Kim","Dương Liễu Mộc","Tuyền Trung Thủy","Ốc Thượng Thổ",
        "Tích Lịch Hỏa","Tùng Bách Mộc","Trường Lưu Thủy","Sa Trung Kim","Sơn Hạ Hỏa","Bình Địa Mộc",
        "Bích Thượng Thổ","Kim Bạch Kim","Phúc Đăng Hỏa","Thiên Hà Thủy","Đại Trạch Thổ","Thoa Xuyến Kim",
        "Tang Đố Mộc","Đại Khê Thủy","Sa Trung Thổ","Thiên Thượng Hỏa","Thạch Lựu Mộc","Đại Hải Thủy"
    )
    fun napAm(index:Int):NapAm{
        require(index in 0..59)
        val name=napNames[index/2]
        return NapAm(name,name.substringAfterLast(" "))
    }
    fun elementRelation(a:String,b:String):String{
        val order=listOf("Mộc","Hỏa","Thổ","Kim","Thủy")
        val i=order.indexOf(a); val j=order.indexOf(b)
        require(i>=0&&j>=0)
        return when{
            i==j->"Bình hòa"
            (i+1)%5==j->"$a sinh $b"
            (j+1)%5==i->"$b sinh $a"
            (i+2)%5==j->"$a khắc $b"
            else->"$b khắc $a"
        }
    }
    enum class Direction(val label:String,val bearing:Int,val cung:Int){
        N("Bắc",0,1),NE("Đông Bắc",45,8),E("Đông",90,3),SE("Đông Nam",135,4),
        S("Nam",180,9),SW("Tây Nam",225,2),W("Tây",270,7),NW("Tây Bắc",315,6)
    }
    enum class Fortune(val label:String,val good:Boolean){
        SINH("Sinh Khí",true),THIEN("Thiên Y",true),DIEN("Diên Niên",true),PHUC("Phục Vị",true),
        TUYET("Tuyệt Mệnh",false),NGU("Ngũ Quỷ",false),LUC("Lục Sát",false),HOA("Họa Hại",false)
    }
    data class Palace(val number:Int,val name:String,val element:String,val east:Boolean)
    private val palaces=listOf(Palace(1,"Khảm","Thủy",true),Palace(2,"Khôn","Thổ",false),
        Palace(3,"Chấn","Mộc",true),Palace(4,"Tốn","Mộc",true),Palace(6,"Càn","Kim",false),
        Palace(7,"Đoài","Kim",false),Palace(8,"Cấn","Thổ",false),Palace(9,"Ly","Hỏa",true))
    private fun root(n:Int)=1+Math.floorMod(n-1,9)
    fun palace(year:Int,sex:Sex):Palace{
        require(year in 1900..2099)
        val sum=year.toString().sumOf{it.digitToInt()}
        val raw=root(if(sex==Sex.MALE)11-root(sum) else root(sum)+4)
        val number=if(raw==5)if(sex==Sex.MALE)2 else 8 else raw
        return palaces.first{it.number==number}
    }
    // Directions in order Sinh, Thiên, Diên, Phục, Tuyệt, Ngũ, Lục, Họa.
    private val directionTable=mapOf(
        1 to listOf(3,2,4,0,5,1,7,6),
        2 to listOf(1,6,7,5,0,3,4,2),
        3 to listOf(4,0,3,2,6,7,1,5),
        4 to listOf(0,4,2,3,1,5,6,7),
        6 to listOf(6,1,5,7,4,2,0,3),
        7 to listOf(7,5,1,6,2,4,3,0),
        8 to listOf(5,7,6,1,3,0,2,4),
        9 to listOf(2,3,0,4,7,6,5,1)
    )
    fun directions(p:Palace):Map<Direction,Fortune> = directionTable.getValue(p.number).mapIndexed{i,d->Direction.entries[d] to Fortune.entries[i]}.toMap()
    fun pairFortune(a:Palace,b:Palace)=directions(a).getValue(Direction.entries.first{it.cung==b.number})
    fun normalizeBearing(d:Double)=((d%360)+360)%360
    fun direction(d:Double):Direction{
        require(d.isFinite())
        return Direction.entries[floor((normalizeBearing(d)+22.5)/45).toInt()%8]
    }
    data class Relationship(val label:String,val detail:String)
    private val sixHops=listOf(0 to 1,2 to 11,3 to 10,4 to 9,5 to 8,6 to 7)
    private val sixHarms=listOf(0 to 7,1 to 6,2 to 5,3 to 4,8 to 11,9 to 10)
    private val tamHop=listOf(setOf(8,0,4),setOf(11,3,7),setOf(2,6,10),setOf(5,9,1))
    private fun hasPair(a:Int,b:Int,pairs:List<Pair<Int,Int>>)=pairs.any{(x,y)->(a==x&&b==y)||(a==y&&b==x)}
    fun compare(a:Int,b:Int):List<Relationship>{
        require(a in 0..59&&b in 0..59)
        val sa=a%10;val sb=b%10;val ca=a%12;val cb=b%12
        return buildList{
            add(Relationship("Hành thiên can",elementRelation(VietCalendar.stemElements[sa],VietCalendar.stemElements[sb])))
            if(kotlin.math.abs(sa-sb)==5){
                val name=listOf("Thổ","Kim","Thủy","Mộc","Hỏa")[minOf(sa,sb)]
                add(Relationship("Ngũ hợp thiên can","Hợp hóa "+name+" theo bảng; không xác định điều kiện hóa khí"))
            }
            if(hasPair(ca,cb,sixHops)){
                val i=sixHops.indexOfFirst{(x,y)->(ca==x&&cb==y)||(ca==y&&cb==x)}
                val label=listOf("Thổ","Mộc","Hỏa","Kim","Thủy","Thái dương / Thái âm")[i]
                add(Relationship("Địa chi","Lục hợp · "+label+" (bảng cổ thư)"))
            }
            if(ca!=cb&&tamHop.any{ca in it&&cb in it}){
                val i=tamHop.indexOfFirst{ca in it&&cb in it}
                add(Relationship("Địa chi","Cùng nhóm Tam hợp "+listOf("Thủy","Mộc","Hỏa","Kim")[i]+" (hai chi, chưa đủ bộ ba)"))
            }
            if(Math.floorMod(ca-cb,12)==6)add(Relationship("Địa chi","Lục xung"))
            if(hasPair(ca,cb,sixHarms))add(Relationship("Địa chi","Lục hại (bảng bổ sung đủ sáu cặp)"))
            if(ca==cb)add(Relationship("Địa chi","Đồng chi"))
            val punish=(ca==cb&&ca in setOf(4,6,9,11))||hasPair(ca,cb,listOf(0 to 3,2 to 5,5 to 8,8 to 2,1 to 10,10 to 7,7 to 1))
            if(punish)add(Relationship("Địa chi","Có quan hệ hình theo bảng cổ"))
            add(Relationship("Nạp âm",elementRelation(napAm(a).element,napAm(b).element)))
        }
    }
    val hoangOcNames=listOf("Nhất Cát","Nhì Nghi","Tam Địa Sát","Tứ Tấn Tài","Ngũ Thọ Tử","Lục Hoang Ốc")
    data class HouseAge(val age:Int,val kimLau:String?,val hoangOc:Int,val tamTai:Boolean){
        val hoangOcGood get()=hoangOc in setOf(0,1,3)
        val matches get()=kimLau==null&&hoangOcGood&&!tamTai
    }
    fun houseAge(birthYear:Int,eventYear:Int):HouseAge{
        val age=eventYear-birthYear+1
        require(age in 10..150)
        val kim=mapOf(1 to "Kim Lâu Thân",3 to "Kim Lâu Thê",6 to "Kim Lâu Tử",8 to "Kim Lâu Lục Súc")[age%9]
        val hoang=Math.floorMod(age/10-1+age%10,6)
        val b=VietCalendar.yearIndex(birthYear)%12;val y=VietCalendar.yearIndex(eventYear)%12
        val years=when(b%4){0->setOf(2,3,4);1->setOf(11,0,1);2->setOf(8,9,10);else->setOf(5,6,7)}
        return HouseAge(age,kim,hoang,y in years)
    }
    enum class Ruler(val label:String,val use:String,val cycleMm:Int,val names:List<String>,val good:Set<Int>){
        CLEAR("52,2 cm","Thông thủy",522,listOf("Quý nhân","Hiểm họa","Thiên tai","Thiên tài","Nhân lộc","Cô độc","Thiên tặc","Tể tướng"),setOf(0,3,4,7)),
        SOLID("42,9 cm","Dương trạch",429,listOf("Tài","Bệnh","Ly","Nghĩa","Quan","Nạn","Hại","Mạng"),setOf(0,3,4,7)),
        ALTAR("38,8 cm","Âm phần",388,listOf("Đinh","Hại","Vượng","Khổ","Nghĩa","Quan","Tử","Hưng","Thất","Tài"),setOf(0,2,4,5,7,9))
    }
    data class RulerResult(val index:Int,val name:String,val good:Boolean,val startMm:BigDecimal,val endMm:BigDecimal)
    fun ruler(mm:BigDecimal,r:Ruler):RulerResult{
        require(mm.signum()>0&&mm<=BigDecimal("1000000"))
        val cycle=BigDecimal(r.cycleMm)
        val n=BigDecimal(r.names.size)
        val turns=mm.divide(cycle,0,RoundingMode.FLOOR)
        val base=turns*cycle
        val i=((mm-base)*n).divide(cycle,0,RoundingMode.FLOOR).toInt()
        return RulerResult(i,r.names[i],i in r.good,base+(cycle*BigDecimal(i)).divide(n),base+(cycle*BigDecimal(i+1)).divide(n))
    }
}
