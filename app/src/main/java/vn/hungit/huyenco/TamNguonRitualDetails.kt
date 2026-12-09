package vn.hungit.huyenco

/** Tam Ngươn Tiểu Lược, bài 26 và 28, tr. in 48–49 (PDF 49–50). */
object TamNguonRitualDetails {
    data class Reading(val star:String,val day:Int,val lamps:Int,val direction:String,val paper:String,val months:String)
    val rows=listOf(
        Reading("La Hầu",8,9,"Bắc","Vàng","Tháng Giêng và tháng Bảy: sách luận hung tai."),
        Reading("Thổ Tú",19,5,"Tây","Vàng","Tháng Tư và tháng Tám: sách ghi bất lợi."),
        Reading("Thủy Diệu",21,7,"Bắc","Vàng","Tháng Tư và tháng Tám: sách ghi bất lợi."),
        Reading("Thái Bạch",15,8,"Tây","Trắng","Tháng Năm: sách dặn kỵ."),
        Reading("Thái Dương",27,12,"Đông","Vàng","Tháng Sáu và tháng Mười: sách luận đắc tiền tài, ghi không cúng cũng được."),
        Reading("Vân Hớn",29,15,"Nam","Đỏ","Tháng Hai và tháng Tám: sách luận nhiều khẩu thiệt. Khác Đại Diệc (tháng Tư và Tám)."),
        Reading("Kế Đô",18,22,"Tây","Vàng","Tháng Ba và tháng Chín: sách luận khóc bi ai."),
        Reading("Thái Âm",26,7,"Tây","Vàng","Tháng Chín và tháng Mười Một: sách dặn kỵ, nhắc điều ác."),
        Reading("Mộc Đức",25,20,"Đông","Xanh","Tháng Mười và tháng Chạp: sách luận đắc an lai, là tháng tốt.")
    )
    fun find(star:String)=rows.firstOrNull{it.star==star}
    val preparation="Bài 26 ghi có thể vái tên sao, hạn mà không cần bài vị. Lễ sao: bông, trái cây, nước dừa, đèn và đồ chay đặt trên bàn. Lễ hạn: mâm đặt riêng ở ghế đẩu bên dưới, hai ngọn đèn, bộ tam sanh (thịt, tôm, trứng vịt); đồ thế nam hoặc nữ tùy ý. Sách dặn vái tên sao, hạn, họ tên mình và lạy theo số chục tuổi. Đây là mô tả phong tục trong bản in, không phải yêu cầu thực hiện."
}
