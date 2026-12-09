package vn.hungit.huyenco

/** Tables transcribed from the supplied editions; no external ranking rules. */
object TamNguonRules {
    val monthLabels=listOf("Đại lợi","Kỵ mai dong (tiểu lợi)","Kỵ cha mẹ chồng","Kỵ cha mẹ vợ","Kỵ chú rể","Kỵ cô dâu")
    // Tam Ngươn Đại Lược, printed p48 / PDF p49. Each pair is six months apart.
    private val monthRows=listOf(
        listOf(6,4,3,2,1,5), // Tý, Ngọ
        listOf(5,4,3,2,1,6), // Sửu, Mùi
        listOf(2,3,4,5,6,1), // Dần, Thân
        listOf(1,6,5,4,3,2), // Mẹo, Dậu
        listOf(4,5,6,1,2,3), // Thìn, Tuất
        listOf(3,2,1,6,5,4)  // Tỵ, Hợi
    )
    fun weddingMonth(brideBranch:Int,month:Int):String{
        require(brideBranch in 0..11&&month in 1..12)
        val m=(month-1)%6+1
        return monthLabels[monthRows[brideBranch%6].indexOf(m)]
    }
    // Printed p63 / PDF p64. Only unambiguous combinations are encoded.
    // Ambiguous shorthand is not silently extended to other stems/branches.
    fun weddingDay(month:Int,dayIndex:Int,leap:Boolean=false):String?{
        require(month in 1..12&&dayIndex in 0..59)
        if(leap)return null
        val s=dayIndex%10;val b=dayIndex%12
        return when(month){
            1->if(b in listOf(6,7))"Mười phần được sáu" else null
            2->if(b==2&&s in listOf(8,2))"Tốt" else if(b==6)"Cũng được" else null
            3->"Không ngày tốt theo bảng này"
            4->if(b==3&&s in listOf(3,9,7)||b==2)"Tốt" else null
            5->if(b==5&&s==9)"Tốt" else if(b==4)"Mười phần được sáu" else null
            6->if(b==2)"Mười phần được sáu" else null
            7->if(b==8&&s in listOf(2,0))"Được" else if(b==8&&s in listOf(4,6,8))"Xấu" else null
            8->if(b==0&&s in listOf(2,4,8)||b==1)"Được" else null
            9->if(b==10&&s==0)"Tốt" else if(b==10&&s==6)"Kỵ" else if(b==10&&s in listOf(2,8,4))"Dùng được" else null
            10->if(b==4)"Tốt" else if(b==10&&s==8)"Kỵ" else if(b==10&&s in listOf(0,2,4,6))"Được" else null
            11->if(b==11&&s in listOf(1,7))"Được" else if(b==11&&s==9)"Kỵ" else if(b==4)"Mười phần được sáu" else null
            12->if(b==4||b==5&&s in listOf(1,5)||b==8&&s in listOf(0,2))"Được" else if(b==5&&s==9||b==8&&s==4)"Kỵ" else null
            else->null
        }
    }
    fun groundDay(month:Int,dayIndex:Int,leap:Boolean=false):String?{
        require(month in 1..12&&dayIndex in 0..59)
        if(leap)return null
        val s=dayIndex%10;val b=dayIndex%12
        return when(month){
            1->if(b in listOf(3,9))"Được nếu không còn mẹ (điều kiện trong sách)" else if(b in listOf(6,7))"Đặng nửa mất nửa" else null
            2->null // damaged/ambiguous sentence in supplied edition
            3->if(b==9)"Tốt" else null
            4->if(b==6)"Tốt" else if(b==11)"Được" else null
            5->if(b==5)"Tốt nếu không còn mẹ (điều kiện trong sách)" else if(b in listOf(10,11))"Dùng đỡ được" else null
            6->if(b==8&&s in listOf(0,2,6))"Tốt hơn" else if(b==8)"Mười phần được sáu" else null
            7->if(b==4&&s in listOf(2,6,4,0))"Được" else if(b in listOf(2,3))"Được phân nửa" else null
            8->if(b==8&&s==0)"Kỵ" else if(b in listOf(1,2,8))"Được" else null
            9->if(b==7&&s in listOf(5,9)||b==8&&s in listOf(2,0)||b==11)"Được" else null
            10->if(b==9&&s in listOf(1,7)||b==10&&s in listOf(2,8,4))"Dùng đỡ được" else if(b==9)"Được" else null
            11->if(b==10)"Được" else if(b==1)"Dùng đỡ được" else null
            12->if(b==0)"Tốt" else if(b==8&&s in listOf(2,0,6))"Được nếu không còn mẹ (điều kiện trong sách)" else null
            else->null
        }
    }
    val palaces=listOf("Càn","Khảm","Cấn","Chấn","Tốn","Ly","Khôn","Đoài")
    data class PrintedPalace(val male:Int,val female:Int,val printedPage:Int)
    // Direct rows only. 1992 is printed Khôn/Đoài, not corrected to a modern formula.
    private val verifiedYears=mapOf(
        1984 to PrintedPalace(7,2,6),
        1996 to PrintedPalace(4,6,6),
        2008 to PrintedPalace(1,2,6),
        2020 to PrintedPalace(7,2,6),
        2032 to PrintedPalace(4,6,6),
        1992 to PrintedPalace(6,7,12),
        2028 to PrintedPalace(2,7,12),
        2040 to PrintedPalace(6,1,12),
        2017 to PrintedPalace(1,2,12),
        2029 to PrintedPalace(7,2,12),
        2005 to PrintedPalace(4,6,12)
    )
    fun printedPalace(year:Int)=verifiedYears[year]
    // Tam Ngươn Đồ Hình printed pp24–31, PDF pp25–32.
    val directionNames=listOf("Bắc","Đông Bắc","Đông","Đông Nam","Nam","Tây Nam","Tây","Tây Bắc")
    private val fortuneNames=listOf("Sanh khí","Duyên niên","Thiên y","Phục vị","Tuyệt mạng","Ngũ quỉ","Lục sát","Họa hại")
    private val directionRows=listOf(
        listOf(6,5,1,7,4,2,0,3),
        listOf(3,4,2,0,5,1,7,6),
        listOf(5,6,7,1,3,0,2,4),
        listOf(4,3,0,2,6,7,1,5),
        listOf(0,2,4,3,1,5,6,7),
        listOf(2,0,3,4,7,6,5,1),
        listOf(1,7,6,5,0,3,4,2),
        listOf(7,1,5,6,2,4,3,0)
    )
    data class DirectionReading(val direction:String,val fortune:String,val rank:String,val printedPage:Int)
    fun direction(palace:Int,direction:Int):DirectionReading{
        require(palace in 0..7&&direction in 0..7)
        val i=directionRows[palace].indexOf(direction)
        return DirectionReading(directionNames[direction],fortuneNames[i],when(i){0,1->"Đại kiết";2,3->"Tiểu kiết";4,5->"Đại hung";else->"Tiểu hung"},24+palace)
    }
}
