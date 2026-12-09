package vn.hungit.huyenco

/** Source-specific advice, not invented remedies or guaranteed outcomes. */
object ClassicalAdvice {
    data class Advice(val text:String,val source:String)
    private val starAdvice=mapOf(
        "La Hầu" to Advice("Ăn ở ngay thẳng.", "Đại Diệc Toàn Bộ · bài 8 · tr. in 22"),
        "Thổ Tú" to Advice("Giữ gìn khi bán buôn; tránh tham tài dục lợi, đừng tin lời ngon ngọt; thi ân tích đức.", "Đại Diệc Toàn Bộ · bài 8 · tr. in 22"),
        "Thủy Diệu" to Advice("Nhẫn nhục; thận trọng với người quen lạ, giữ của và cân nhắc việc vay mượn.", "Đại Diệc Toàn Bộ · bài 8 · tr. in 22"),
        "Thái Bạch" to Advice("Sách nhắc kỵ gươm dao, khuyên tích đức và giữ thiện tâm.", "Đại Diệc Toàn Bộ · bài 8 · tr. in 22–23"),
        "Vân Hớn" to Advice("Tránh đổ bác bạc bài; gặp người gây sự thì giữ bình tĩnh, nhẫn nhịn thay vì tranh tụng vì nóng giận.", "Đại Diệc Toàn Bộ · bài 8 · tr. in 23"),
        "Thái Dương" to Advice("Ăn ở ngay thẳng thật tình; không ỷ vào sao tốt mà bỏ qua hạn nặng.", "Đại Diệc Toàn Bộ · bài 8 · tr. in 23"),
        "Kế Đô" to Advice("Phòng ngừa rủi may, thi ân bố đức, sống thẳng ngay, không tham tài dục lợi.", "Đại Diệc Toàn Bộ · bài 8 · tr. in 24"),
        "Thái Âm" to Advice("Đề phòng bất hòa, người phụ lòng hoặc vu oan; đừng than trách khi hao tài tổn sức.", "Đại Diệc Toàn Bộ · bài 8 · tr. in 24"),
        "Mộc Đức" to Advice("Không khinh thường hạn nặng dù gặp sao tốt; ăn ngay ở thẳng.", "Đại Diệc Toàn Bộ · bài 8 · tr. in 24")
    )
    private val limitAdvice=mapOf(
        "Thiên La" to Advice("Sách nhắc dù khỏi tật bệnh vẫn phải đề phòng họa trao.", "Đại Diệc Toàn Bộ · bài 9 · tr. in 25"),
        "Diêm Vương" to Advice("Sách nhắc phòng việc thưa kiện và văn thơ (giấy tờ, lời tiếng theo cách nói cổ).", "Đại Diệc Toàn Bộ · bài 9 · tr. in 25")
    )
    private val ageAdvice=mapOf(
        5 to Advice("Giữ lòng ngay thẳng; sách khuyên không cố chấp, giận rồi bỏ qua.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 29"),
        9 to Advice("Ở nhân đức; có chí vượt cảnh long đong.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 32"),
        10 to Advice("Chứa đức, sống ngay thẳng và có chí làm nên.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 32"),
        14 to Advice("Ở có nhân đức, tránh tàn ác.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 34")
    )
    fun star(name:String)=starAdvice[name]
    fun limit(name:String)=limitAdvice[name]
    fun age(index:Int)=ageAdvice[index]
}
