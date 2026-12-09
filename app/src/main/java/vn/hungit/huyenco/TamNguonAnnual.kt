package vn.hungit.huyenco

/** Tam Ngươn Tiểu Lược, bài 25, trang in 47 (PDF 48).
 * All ages are the printed ages, not extrapolated cycles.
 */
object TamNguonAnnual {
    private data class Row(val ages:List<Int>,val male:String,val female:String)
    private val starRows=listOf(
        Row(listOf(10,19,28,37,46,55,64,73,82),"La Hầu","Kế Đô"),
        Row(listOf(11,20,29,38,47,56,65,74,83),"Thổ Tú","Vân Hớn"),
        Row(listOf(12,21,30,39,48,57,66,75,84),"Thủy Diệu","Mộc Đức"),
        Row(listOf(13,22,31,40,49,58,67,76,85),"Thái Bạch","Thái Âm"),
        Row(listOf(14,23,32,41,50,59,68,77,86),"Thái Dương","Thổ Tú"),
        Row(listOf(15,24,33,42,51,60,69,78,87),"Vân Hớn","La Hầu"),
        Row(listOf(16,25,34,43,52,61,70,79,88),"Kế Đô","Thái Dương"),
        Row(listOf(17,26,35,44,53,62,71,80,89),"Thái Âm","Thái Bạch"),
        Row(listOf(18,27,36,45,54,63,72,81,90),"Mộc Đức","Thủy Diệu")
    )
    private val limitRows=listOf(
        Row(listOf(10,18,27,36,45,54,63,72,81),"Huỳnh Tuyền","Tán Tận"),
        Row(listOf(11,19,20,28,37,46,55,64,73,82),"Tam Kheo","Thiên Tinh"),
        Row(listOf(12,21,29,30,38,47,56,65,74,83),"Ngũ Mộ","Ngũ Mộ"),
        Row(listOf(13,22,31,39,40,48,57,66,75,84),"Thiên Tinh","Tam Kheo"),
        Row(listOf(14,23,32,41,49,50,58,67,76,85),"Tán Tận","Huỳnh Tuyền"),
        Row(listOf(15,24,33,42,51,59,60,68,77,86),"Thiên La","Diêm Vương"),
        Row(listOf(16,25,34,43,52,61,69,70,78,87),"Địa Võng","Địa Võng"),
        Row(listOf(17,26,35,44,53,62,71,79,80,88),"Diêm Vương","Thiên La")
    )
    private fun lookup(rows:List<Row>,age:Int,male:Boolean)=rows.firstOrNull{age in it.ages}?.let{if(male)it.male else it.female}
    fun star(age:Int,male:Boolean)=lookup(starRows,age,male)
    fun limit(age:Int,male:Boolean)=lookup(limitRows,age,male)
    // Bài 26 tr.48: keep this edition's differing ritual data separate.
    data class RitualVariant(val description:String)
    fun variant(star:String)=when(star){
        "Thổ Tú"->RitualVariant("Hướng Tây (Đại Diệc ghi Bắc).")
        "Thái Dương"->RitualVariant("Giấy bài vị vàng (Đại Diệc ghi xanh).")
        "Kế Đô"->RitualVariant("22 ngọn đèn (Đại Diệc ghi 20).")
        else->null
    }
    // Bài 21 tr.43: printed list, not the modern mod-9/mod-6 methods.
    val exemptBirthIndices=setOf(26,16,38,8,37,7,25,55)
    val listedAges=setOf(19,22,26,28,31,35,37,40,44,45,46,50,52,58,61,67,70,76,80)
    // Bài 27 tr.48–49. All four groups exactly as printed.
    fun tamTaiYears(branch:Int):List<Int>{
        require(branch in 0..11)
        return when(branch%4){
            0->listOf(2,3,4)
            1->listOf(11,0,1)
            2->listOf(8,9,10)
            else->listOf(5,6,7)
        }
    }
}

/** Tam Ngươn Đồ Hình tr.22–23 (PDF 23–24); Đại Diệc bài 12 tr.61–62. */
object ConstructionTruc {
    val names=listOf("Kiến","Trừ","Mãn","Bình","Định","Chấp","Phá","Nguy","Thành","Thâu","Khai","Bế")
    private val elements=listOf("Thổ","Mộc","Thổ","Thủy","Mộc","Hỏa","Hỏa","Thủy","Kim","Thủy","Kim","Kim")
    private val grows=mapOf("Kim" to "Thủy","Thủy" to "Mộc","Mộc" to "Hỏa","Hỏa" to "Thổ","Thổ" to "Kim")
    private val overcomes=mapOf("Kim" to "Mộc","Mộc" to "Thổ","Thổ" to "Thủy","Thủy" to "Hỏa","Hỏa" to "Kim")
    fun element(truc:String)=elements.getOrNull(names.indexOf(truc))
    enum class Relation(val label:String){
        RIDGE_OVERCOMES("Đòn dông khắc đòn tay"), PURLIN_OVERCOMES("Đòn tay khắc đòn dông · phạm thượng"),
        RIDGE_GROWS("Đòn dông sanh đòn tay"), PURLIN_GROWS("Đòn tay sanh đòn dông"), SAME("Cùng hành")
    }
    fun compare(ridge:String,purlin:String):Relation? {
        val a=element(ridge)?:return null
        val b=element(purlin)?:return null
        return when {
            overcomes[a]==b->Relation.RIDGE_OVERCOMES
            overcomes[b]==a->Relation.PURLIN_OVERCOMES
            grows[a]==b->Relation.RIDGE_GROWS
            grows[b]==a->Relation.PURLIN_GROWS
            else->Relation.SAME
        }
    }
    fun explanation(relation:Relation)=when(relation){
        Relation.RIDGE_OVERCOMES->"Bài 12 luận không tốt; nhắc gia đình bất an và của khó tụ. Ví dụ Giáp Thìn trực Phá (Hỏa), đòn tay trực Thành (Kim)."
        Relation.PURLIN_OVERCOMES->"Bài 12 gọi là phạm thượng, luận xấu lắm; nhắc hao tán và trên dưới bất hòa."
        Relation.RIDGE_GROWS,Relation.PURLIN_GROWS->"Hai hành có quan hệ tương sanh theo bảng Đồ Hình. Chưa đủ căn cứ để kết luận số đòn tay hoặc toàn bộ việc dựng nhà tốt."
        Relation.SAME->"Cùng hành; bài 12 chưa nêu kết luận riêng cho trường hợp này."
    }
}
