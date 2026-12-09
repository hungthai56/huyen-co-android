package vn.hungit.huyenco

/** Đại Độn Toán Số, tr. in 131–132 (PDF 132–133). */
object DaiDonHouseAge {
    data class KimLau(val palace:String,val meaning:String,val source:String)
    // Decade anchor positions from the drawing. Only explicit ages are returned:
    // the prose's sequence and examples are not sufficiently consistent to infer all ages.
    private val decades=mapOf(10 to "Khôn",20 to "Đoài",30 to "Càn",40 to "Khảm",50 to "Cung trung",60 to "Cấn",70 to "Chấn",80 to "Tốn",90 to "Ly")
    fun kimLau(age:Int):KimLau?{
        val palace=when(age){
            in listOf(19,28,37,46,56)->"Đoài"
            in listOf(25,35,45,55,65,75)->"Cung trung"
            else->decades[age]?:return null
        }
        val meaning=when(palace){
            "Khôn"->"Nhứt Kim Lâu Thân"
            "Càn"->"Nhì Kim Lâu Thê"
            "Cấn"->"Tam Kim Lâu Tử"
            "Tốn"->"Tứ Kim Lâu Lục Súc"
            "Cung trung"->"Sách ghi cất được tại cung trung; vẫn phải đối chiếu bàn tay Khoan Ốc và các điều kỵ khác."
            else->"Sách xếp vào bốn cung Khảm, Chấn, Ly, Đoài tốt, khỏi kỵ Kim Lâu."
        }
        return KimLau(palace,meaning,"Đại Độn Toán Số · tr. in 131–132 (PDF 132–133)")
    }
    data class HoanOc(val steps:Int,val index:Int,val name:String,val reading:String,val exception:String?)
    val names=listOf("Nhứt kiết","Nhì nghi","Tam địa sát","Tứ tấn tài","Ngũ thọ tử","Lục khoan ốc")
    /** Count the decade anchor, then each unit forward on the six positions.
     * This is a reconstruction from the counting directions and explicit examples on p132.
     */
    fun hoanOc(age:Int):HoanOc?{
        if(age !in 10..99)return null
        val steps=age/10+age%10
        val i=(steps-1)%6
        val reading=when(i){
            0,1,3->"Thuộc ba cung tốt theo sách."
            2->"Xấu thứ ba; sách dặn tránh."
            4->"Xấu thứ nhì; sách dặn tránh."
            else->"Xấu thứ nhứt; sách dặn tránh."
        }
        val note=when(age){
            50->"Ngoại lệ ghi trang 131: tuổi 50 vào cung trung bàn tay Kim Lâu, dù Khoan Ốc là Ngũ thọ tử, sách vẫn ghi cất được. Không áp dụng ngoại lệ này cho tuổi khác."
            56->"Mâu thuẫn bản in: trang 131 ghi tuổi 56 thuộc Tứ tấn tài; đếm theo hướng dẫn trang 132 được Ngũ thọ tử. Hiển thị cả hai, chưa phân xử."
            45,65,75->"Trang 132 ghi dù Kim Lâu vào cung trung vẫn phải tránh Khoan Ốc tại tuổi này."
            else->null
        }
        return HoanOc(steps,i,names[i],reading,note)
    }
    val kimLauScope="Chỉ tra các tuổi có vị trí ghi rõ trong hình hoặc ví dụ. Trang 131 có câu đếm chưa nhất quán; không ngoại suy Kim Lâu cho mọi tuổi bằng phép chia 9 ngoài sách."
}
