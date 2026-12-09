package vn.hungit.huyenco

/** Bảng chép từ Sách Coi Số, trang in 7–9; đơn vị là chỉ, không dùng số thực. */
object ClassicEngine {
    val stems = listOf("Giáp","Ất","Bính","Đinh","Mậu","Kỷ","Canh","Tân","Nhâm","Quý")
    val branches = listOf("Tý","Sửu","Dần","Mão","Thìn","Tỵ","Ngọ","Mùi","Thân","Dậu","Tuất","Hợi")
    val years = List(60) { stems[it % 10] + " " + branches[it % 12] }
    private val yearRows = arrayOf(
        intArrayOf(12,16,15,7,5), intArrayOf(9,8,8,7,5),
        intArrayOf(6,8,9,9,12), intArrayOf(7,19,12,12,8),
        intArrayOf(12,12,10,8,8), intArrayOf(5,6,7,7,6),
        intArrayOf(9,8,15,13,19), intArrayOf(8,7,6,5,6),
        intArrayOf(7,5,5,14,8), intArrayOf(8,15,14,5,16),
        intArrayOf(15,6,14,9,10), intArrayOf(9,16,9,17,7)
    )
    private val months = intArrayOf(6,7,18,9,5,16,9,15,18,8,9,5)
    private val days = intArrayOf(5,10,8,15,16,15,8,16,8,16,9,17,8,17,10,8,9,18,5,15,10,9,8,9,15,18,7,8,16,6)
    private val hours = intArrayOf(16,6,7,10,9,16,10,8,8,9,6,6)
    data class Weight(val year:Int,val month:Int,val day:Int,val hour:Int) {
        val total get() = year+month+day+hour
    }
    fun weight(yearIndex:Int,month:Int,day:Int,hour:Int,leap:Boolean=false):Weight {
        require(yearIndex in 0..59 && month in 1..12 && day in 1..30 && hour in 0..11)
        // Tháng nhuận: nửa đầu theo tháng trước, nửa sau theo tháng sau (trang 8).
        val monthIndex = if(leap && day>15) month%12 else month-1
        return Weight(yearRows[yearIndex%12][yearIndex/12],months[monthIndex],days[day-1],hours[hour])
    }
    fun display(n:Int)= if(n<10) "${n} chỉ" else "${n/10} lượng ${n%10} chỉ"
    data class Excerpt(val page:Int,val text:String)
    // Trích đoạn ngắn đối chiếu bản scan; không phải toàn văn mục.
    val excerpts=mapOf(
        22 to Excerpt(9,"Người nầy thân hàn cốt lạnh, khổ đời linh-đinh"),
        36 to Excerpt(12,"Số nầy một đời chẳng cần phải lao-lực chi cho lắm"),
        39 to Excerpt(12,"Số nầy trót đời vận mạng chẳng đặng thông đạt")
    )
    val colors = listOf("Hồng","Hoàng","Lam","Bạch","Hắc")
    val elements = listOf("Hỏa","Thổ","Mộc","Kim","Thủy")
    fun cast()=kotlin.random.Random.nextInt(5)
}
