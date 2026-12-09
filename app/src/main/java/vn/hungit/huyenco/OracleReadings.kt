package vn.hungit.huyenco

/** Lược giải đối chiếu từng quẻ. Không suy ra lời đoán của quẻ chưa nhập. */
object OracleReadings {
    data class Reading(val image:String,val explanation:String,val prediction:String,val pages:String)
    private val readings=mapOf(
        1 to Reading("Mặt trời sáng giữa trời, tam dương mở vận thời, hoa hạnh sắc hồng.",
            "Ba sắc Hồng đều thuộc Hỏa, tượng ba dương khai thời vận. Sách dùng hình tượng mặt trời giữa trời để nói tài vận cực vượng; tháng hai là thời điểm khí dương thêm thịnh.",
            "Cầu tài được tài, danh lợi toàn thân. Từ xuân tới hạ, phương Nam vượng khí hơn. Buôn bán hoặc mưu sự được sách luận đại kiết đại lợi.","183–184"),
        2 to Reading("Vườn hoa muôn tía ngàn hồng, hoa nở nhờ mạch đất.",
            "Hai Hồng, một Hoàng: Hỏa sinh Thổ. Vận đỏ đang tới; sách luận có quý nhân phù trợ.",
            "Tài vận mười phần, cầu thì được; nhưng cần cố gắng tiến hành, chớ chần chừ để lỡ cơ hội.","184"),
        3 to Reading("Cây hoa bên suối, đất lành, ruộng vườn an cư.",
            "Hai Hồng thuộc Hỏa, một Lam thuộc Mộc. Tuy Mộc sinh Hỏa, Hỏa ở trên Mộc nên theo quy tắc vị trí trong sách không hợp nghĩa tương sinh. Lời giải thiên về lui giữ ruộng vườn và gia nghiệp phú túc.",
            "Không cần cầu của bậy bạ, nhọc nhằn; sách khuyên lấy lui làm tiến, an phận, tránh cạnh tranh và tự mãn, giữ khiêm tốn để được lợi.","185")
    )
    fun find(number:Int)=readings[number]
    val count get()=readings.size
}
