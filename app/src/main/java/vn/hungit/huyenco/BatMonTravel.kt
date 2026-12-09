package vn.hungit.huyenco

/** Tam Ngươn Tiểu Lược, bài 41, tr. in 63–64 (PDF 64–65). */
object BatMonTravel {
    data class Reading(val gate:String,val palace:String,val rank:String,val explanation:String,val printedPage:Int)
    private val rows=listOf(
        Reading("Hưu","Khảm","Tốt","Sách luận ra đi buôn bán, cầu tài kiết xương.",63) to listOf(0,1,2,24,25,26,48,49,50),
        Reading("Sanh","Cấn","Tốt","Sách luận đi xa thuận lợi, buôn bán có tài.",63) to listOf(18,19,20,42,43,44),
        Reading("Thương","Chấn","Xấu","Sách luận ra đi gặp rủi, chẳng may, tật bệnh.",63) to listOf(6,7,8,54,55,56,30,31,32),
        Reading("Đỗ","Tốn","Xấu lắm","Sách khuyên đề phòng; đi xa, buôn bán chẳng xong việc.",63) to listOf(9,10,11,57,58,59,33,34,35),
        Reading("Kiển","Ly","Xấu lắm","Sách khuyên giữ gìn khi buôn bán, đề phòng hao tài.",63) to listOf(21,22,23,45,46,47),
        Reading("Tử","Khôn","Xấu lắm","Sách luận trăm việc đều xấu, ra đi gặp hung, tật bệnh tai bay.",63) to listOf(3,4,5,51,52,53,27,28,29),
        Reading("Kinh","Đoài","Xấu lắm","Sách luận bán buôn hao tán, hãi hùng tai nguy.",64) to listOf(15,16,17,39,40,41),
        Reading("Khai","Càn","Tốt lắm","Sách luận ra đi bình an, may mắn, buôn bán có lợi.",64) to listOf(12,13,14,36,37,38)
    )
    private val table=rows.flatMap{(r,ids)->ids.map{it to r}}.toMap()
    fun find(dayIndex:Int)=table[dayIndex]
    val count get()=table.size
}
