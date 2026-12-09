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
        14 to Advice("Ở có nhân đức, tránh tàn ác.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 34"),
        16 to Advice("Sống ngay thẳng, có nhân có đức để lại phước cho con cháu.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 36"),
        17 to Advice("Biết phải biết điều, giữ lòng ngay dạ thẳng.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 36"),
        18 to Advice("Gắng học và siêng năng; sách đối chiếu việc học với cảnh biếng nhác.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 37"),
        20 to Advice("Ăn ở thẳng ngay; sách cũng nhắc nếu giữ được tiền làm ra thì có phần khá giả.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 38"),
        22 to Advice("Sách nêu cách ứng xử thương người mà không nuôi lòng thù giận khi gặp phụ ơn.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 39"),
        24 to Advice("Sách khuyên tu niệm, ăn chay và tránh ác đức; đây là lời dặn theo tín ngưỡng cổ.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 40"),
        26 to Advice("Sách mô tả điều bất lợi của nóng giận, ỷ mạnh hiếp yếu; lời nhắc rút trực tiếp từ đoạn luận, không phải nghi thức.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 42"),
        27 to Advice("Giữ tròn nhân nghĩa, phước đức; tránh tham tài và ở ác.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 42")
    )
    fun star(name:String)=starAdvice[name]
    fun limit(name:String)=limitAdvice[name]
    fun age(index:Int)=ageAdvice[index]
}
