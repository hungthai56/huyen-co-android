package vn.hungit.huyenco

/** Lê Văn Nhân, Đại Diệc Toàn Bộ. Lược giải theo đúng bài và trang in. */
object DaiDiecDestiny {
    val elements=listOf("Mộc","Hỏa","Thổ","Kim","Thủy")
    val seasons=listOf("Xuân","Hạ","Thu","Đông")
    private val monthElements=listOf("Mộc","Mộc","Thổ","Hỏa","Hỏa","Thổ","Kim","Kim","Thổ","Thủy","Thủy","Thổ")
    // Bài 10, trang 25–26: each row lists Vượng, Tướng, Tử, Tù, Hưu.
    private val seasonRows=listOf(
        listOf("Mộc","Hỏa","Thổ","Kim","Thủy"),
        listOf("Hỏa","Thổ","Kim","Thủy","Mộc"),
        listOf("Kim","Thủy","Mộc","Hỏa","Thổ"),
        listOf("Thủy","Mộc","Hỏa","Thổ","Kim")
    )
    data class SeasonReading(val season:String,val monthElement:String,val status:String,val explanation:String)
    fun season(month:Int,element:String):SeasonReading {
        require(month in 1..12&&element in elements)
        val s=(month-1)/3
        val i=seasonRows[s].indexOf(element)
        return SeasonReading(seasons[s],monthElements[month-1],
            listOf("Vượng","Tướng","Tử","Tù","Hưu")[i],
            listOf("Tốt","Tốt","Xấu nhất","Xấu nhì","Xấu thứ ba")[i])
    }

    data class Star(val name:String,val summary:String,val ritualDay:Int,val lamps:Int,val direction:String,val paper:String,val pages:String)
    // Bài 8: preserve this edition's statements, including its Thái Âm and Thái Dương variants.
    val stars=listOf(
        Star("La Hầu","Sách luận sao nặng, kỵ tháng Giêng và tháng Bảy; nam nặng hơn nữ. Nhắc chuyện hao tài, khẩu thiệt, đau ốm và tranh cãi; khuyên ăn ở ngay thẳng.",8,9,"Bắc","Vàng","21–22"),
        Star("Thổ Tú","Sách luận ít nặng hơn nhưng cần giữ gìn; kỵ tháng Tư và tháng Tám, lưu ý đau ốm, lời tiếng, hao mất đồ và lòng tham tài.",19,5,"Bắc","Vàng","22"),
        Star("Thủy Diệu","Sách luận vận nam nữ chẳng an, tháng Tư và Tám bất lợi; đề phòng khẩu thiệt, mất của và vay mượn, khuyên nhẫn nhục.",21,7,"Bắc","Vàng","22"),
        Star("Thái Bạch","Sách luận sao nặng, kỵ gươm dao, tháng Năm kỵ lắm; nhắc hao tiền, tang khó, bệnh và việc cưới gả, tạo lập gia đường. Khuyên tích đức.",15,8,"Tây","Trắng","22–23"),
        Star("Vân Hớn","Sách luận sao tương đối nhẹ, nhưng có khẩu thiệt, hao tài, tranh tụng; kỵ tháng Tư và tháng Tám, khuyên nhịn nóng giận.",29,15,"Nam","Đỏ","23"),
        Star("Thái Dương","Sách luận tháng Sáu và tháng Mười có tiền vào; sao tốt nhưng nếu vận hoặc hạn nặng vẫn phải dè chừng. Bản này ghi Thái Dương thuộc Mộc, mùa Thu bị khắc.",27,12,"Đông","Xanh","23"),
        Star("Kế Đô","Sách luận tháng Ba và tháng Chín nhiều lo buồn; nữ nặng hơn nam, có hao tán và đau ốm. Khuyên phòng ngừa, thi ân bố đức.",18,20,"Tây","Vàng","23–24"),
        Star("Thái Âm","Bản sách luận nam ít nặng, nữ có khẩu thiệt; nhắc chuyện đau mắt, trặc tay, trẹo giò trong câu ghi tránh khỏi, cùng hao tài tổn sức, bất hòa và vu oan. Không tự đổi thành sao đại cát.",26,7,"Tây","Vàng","24"),
        Star("Mộc Đức","Sách luận tháng Mười và tháng Chạp có tin mừng, được người giúp, làm ăn có đường. Sao tốt nhưng nếu gặp hạn nặng không nên khinh thường.",25,20,"Đông","Xanh","24")
    )
    data class Limit(val name:String,val summary:String)
    // Bài 9, trang 25. Đây là nội dung tra tên hạn, không phải phép an hạn.
    val limits=listOf(
        Limit("Huỳnh Tuyền","Hạn nặng; sách nhắc tai nạn và ốm đau."),
        Limit("Tam Kheo","Sách luận hạn nhẹ, không sao."),
        Limit("Ngũ Mộ","Sách nhắc đau ốm, lao đao chẳng lành."),
        Limit("Thiên Tinh","Sách luận hạn trung bình, mang lời chịu tiếng, bất ngờ chẳng may."),
        Limit("Tán Tận","Sách nhắc tai bay, văn thơ khẩu thiệt, tán tài và ốm đau."),
        Limit("Thiên La","Sách luận lao đao; dù khỏi tật bệnh vẫn phải đề phòng họa trao."),
        Limit("Địa Võng","Sách luận hạn không xong, ví như cá mắc lưới giữa dòng."),
        Limit("Diêm Vương","Sách nhắc thưa kiện, văn thơ; khuyên phòng ngừa.")
    )
    data class AgeReading(val index:Int,val palace:String,val element:String,val truc:String,val summary:String,val pages:String)
    // Bài 11: only the fifteen sections read in full, no placeholder predictions.
    val ages=listOf(
        AgeReading(0,"Chấn","Kim","Bế","Sách luận sanh mùa Thu, tháng Ba, Sáu, Chạp thì thuận hơn; các tháng khác dễ lận đận. Biết nhiều nghề, duyên đầu lỡ dở, khó nhờ anh em bạn hữu, có thể xa quê. Tiền vận làm của khó giữ, hậu vận ấm no. Sách khuyên tích đức.","26"),
        AgeReading(1,"Tốn","Kim","Kiến","Sách luận tháng Bảy, Tám, Sáu, Chạp, Ba được mùa. Lỗi sanh có của vẫn cực thân; khó nhờ anh em, được người ngoài giúp. Duyên đầu lỡ dở, hay giúp người nhưng dễ bị phụ ơn. Đặng sanh về sau có đất điền, lỗi sanh vất vả.","27"),
        AgeReading(2,"Khảm","Hỏa","Định","Sách luận mùa Xuân, Hạ ấm no thanh nhàn; Thu, Đông lỗi sanh cực nhọc lo âu. Lời cổ nhắc mưu trí, khó hòa hợp anh em, sống chung dễ xích mích; xa quê có thể lập cơ nghiệp. Có những lời luận riêng nam nữ theo quan niệm thời sách.","27"),
        AgeReading(3,"Càn","Hỏa","Chấp","Sách dùng tượng lửa lư nhang mau nguội, luận nóng giận rồi dịu. Nhắc duyên đầu lỡ dở, giúp người dễ gặp phụ ơn. Đặng sanh trước sang giàu, lỗi sanh có của tiêu hao; tiền vận lao khổ, hậu vận nhờ cháu con, trải nhiều hiểm nguy.","28"),
        AgeReading(4,"Đoài","Mộc","Thâu","Sách luận Đông, Xuân thuận mùa, Thu bị Kim khắc, Hạ chẳng an; có của vẫn cực thân. Khó nhờ họ hàng, người ngoài giúp; nhắc đường hôn phối trắc trở, biết nhiều nghề, phiêu lưu xa quê. Đặng sanh về sau có ruộng vườn, đất điền.","28–29"),
        AgeReading(5,"Cấn","Mộc","Khai","Sách luận Đông, Xuân thuận mùa, Hạ, Thu lỗi sanh vất vả; nhắc qua nguy nhờ quý nhân. Lời cổ nói sáng láng, thông minh, giúp người, khó hòa với anh em. Tiền vận chưa biết nên hư, hậu vận khá hơn và có của dư; khuyên ngay thẳng.","29"),
        AgeReading(6,"Ly","Thổ","Mãn","Sách luận mùa Hạ và các tháng Chạp, Chín, Ba thuận hơn; Xuân, Thu, Đông có lời luận lao đao, đặc biệt tháng Giêng, Hai. Nhắc duyên đầu trắc trở, thuở nhỏ long đong, giúp tiền dễ bị phụ ơn. Đặng sanh có điền sản, lỗi sanh nhiều khổ não; sách cũng nhắc đường công danh.","29–30"),
        AgeReading(7,"Khảm","Thổ","Bình","Mùa Hạ và các tháng Chạp, Chín, Ba được sách luận thuận; tháng Giêng, Hai bị Mộc khắc Thổ. Nhắc anh em ở gần dễ gây gổ, tình duyên trắc trở, xa quê lập nghiệp. Tiền vận của khó bền, hậu vận mới khá vững; đặng sanh và lỗi sanh có cảnh ngộ khác nhau.","30"),
        AgeReading(8,"Khôn","Kim","Nguy","Sách luận mùa Thu, tháng Chạp, Sáu, Ba thuận; lỗi sanh vất vả. Duyên tình ban đầu trắc trở, anh em xung khắc; sách nhắc ly hương học tập, khoảng ba mươi phát tài, sau có đất điền. Lời riêng thiên về lập nghiệp xa quê và ở thôn quê.","31"),
        AgeReading(9,"Chấn","Kim","Thành","Mùa Thu được luận thuận, tháng Tư, Năm Hỏa khắc Kim. Sách nhắc tiền vận làm có rồi tan, hậu vận có của mới an; trung niên có chuyển biến nếu có chí. Nhắc anh em xung khắc và có khi chịu hàm oan; khuyên ở nhân đức.","31–32"),
        AgeReading(10,"Càn","Hỏa","Kiến","Sách ví Hỏa như lửa đầu núi; Xuân Hạ thuận, Thu Đông lỗi sanh. Thuở nhỏ có lời luận đau ốm, hôn duyên ban đầu lỡ dở, anh em không hòa. Có chí làm nên, công danh vững bền; sách khuyên chứa đức và ngay thẳng.","32"),
        AgeReading(11,"Đoài","Hỏa","Trừ","Xuân Hạ thuận mùa, Thu Đông lỗi sanh; sách nhắc anh em bất hòa, xa quê học nghề mới nên. Thuở đầu của khó giữ, tình duyên và bạn hữu không bền; về khoảng bốn mươi tuổi trở lên có lời luận làm ăn vững hơn.","32–33"),
        AgeReading(12,"Cấn","Thủy","Thành","Sách ví mạng Thủy là nước sông; Thu Đông thuận mùa, Xuân Hạ lỗi sanh. Nhắc rộng rãi giúp tiền nhưng dễ gặp phụ ơn, anh em xung khắc, duyên đầu trắc trở. Xa quê học tập mới nên, có đường công danh; lỗi sanh tuy có của vẫn lo lắng.","33"),
        AgeReading(13,"Ly","Thủy","Thâu","Thu Đông được luận thuận, Xuân Hạ lỗi sanh lao lực. Sách nhắc thuở nhỏ gặp hiểm nguy, anh em hoặc gia đạo trắc trở; tiền vận vài lần có của rồi tan, hậu vận mới giữ được của và lập nhà cửa an nhàn.","33–34"),
        AgeReading(14,"Khảm","Thổ","Khai","Sách luận Thổ vượng tứ quý, mùa Hạ thuận, Xuân lỗi số. Nhắc hôn duyên lỡ dở, anh em xung khắc, xa quê lập nghiệp; giúp tiền dễ bị phụ ơn, tiền vận khó tụ của, hậu vận mới lập cơ nghiệp. Khuyên ở nhân đức, tránh tàn ác.","34")
    )
    fun age(index:Int)=ages.firstOrNull{it.index==index}
}
