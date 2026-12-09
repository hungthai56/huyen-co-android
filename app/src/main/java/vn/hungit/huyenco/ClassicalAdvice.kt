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
        27 to Advice("Giữ tròn nhân nghĩa, phước đức; tránh tham tài và ở ác.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 42"),
        28 to Advice("Sách nêu có chí thì có ngày làm nên, và mô tả giận rồi dịu, bỏ qua. Đây là lời nhắc về cách hành xử, không phải phép giải hạn.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 43"),
        30 to Advice("Lời nhắc từ đoạn luận: nóng nảy và đánh nhau khi bị thách đố là điều bất lợi.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 44"),
        31 to Advice("Lời nhắc từ chuyện vay tiền để cho người khác rồi không đòi lại được; sách cũng mô tả cách nhường nhịn khi gặp lời hung dữ.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 45"),
        33 to Advice("Đoạn luận nêu lòng ngay thẳng, không tham và lo trả tiền cho người đã giúp.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 46"),
        34 to Advice("Sách dặn dằn bớt tâm tính, nhắc chuyện nóng nảy khi bị thách đố và đồ đạc tiền của dễ mất; cuối đoạn nói đến làm việc từ thiện.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 46"),
        35 to Advice("Sách nói đến tu niệm, ăn chay và sống có nhân đức; lời ghi theo tín ngưỡng cổ, không phải điều bắt buộc.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 47"),
        37 to Advice("Sách nêu không có lòng độc ác hại người; lưu ý chuyện vay tiền cho người khác rồi bị quỵt.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 48"),
        39 to Advice("Đoạn luận mô tả cách dùng lời êm dịu khi gặp người lấn thế; nhắc việc cho bạn mượn tiền dễ gặp phụ ơn.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 49"),
        41 to Advice("Giữ trung nghĩa, phước đức; tránh tham tài và ác đức.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 50"),
        42 to Advice("Đoạn luận mô tả cách dung tha khi người khác biết lỗi; đây là lời nhắc về cách hành xử.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 51"),
        43 to Advice("Sách khuyên giữ cho cần kiệm để thường đủ ăn.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 52"),
        44 to Advice("Giữ lòng nhân đức để an thân; tránh hung dữ và hại người.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 52"),
        47 to Advice("Đoạn luận nhắc không nuôi lòng độc ác hại người dù có lúc nóng giận.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 54"),
        48 to Advice("Sách dặn đề phòng việc tù tội; cuối đoạn nhắc tính nóng nảy là điều chẳng hay.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 55"),
        49 to Advice("Đoạn luận mô tả việc giận rồi bỏ qua khi người khác biết lỗi, không tham và giúp đỡ anh em nghèo.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 55"),
        51 to Advice("Đoạn cuối đề cao biết điều quấy phải, ít giận ghét và giúp anh em lúc thiếu sức.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 56"),
        52 to Advice("Đoạn luận mô tả không có lòng độc ác, giận rồi bỏ qua; nhắc đề phòng bệnh tật, không phải chẩn đoán.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 57"),
        53 to Advice("Sách dặn ở ngay thẳng.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 58"),
        56 to Advice("Ráng ở ngay thẳng, tu tâm, tránh gian xảo; đoạn cuối nói đến chia sẻ vật thực.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 59"),
        57 to Advice("Sách dặn phòng tai nạn, té ngã; đoạn luận mô tả nhịn lời dữ.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 60"),
        58 to Advice("Sách dặn lớn lên phải giữ gìn, kiêng dè; đoạn này nhắc đề phòng té ngã.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 60"),
        59 to Advice("Thường xuyên thi ân tích đức theo lời cuối bài luận.", "Đại Diệc Toàn Bộ · bài 11 · tr. in 61")
    )
    fun star(name:String)=starAdvice[name]
    fun limit(name:String)=limitAdvice[name]
    fun age(index:Int)=ageAdvice[index]
}
