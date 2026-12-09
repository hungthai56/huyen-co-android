package vn.hungit.huyenco

/** Đại Diệc Toàn Bộ, bài 7, tr. in 14–21 (PDF 15–22).
 * Rows in printed stem order, not cyclic index order. Lược giải từng mục,
 * not original verse. Month-leap convention is not specified here.
 */
object DaiDiecWeight {
    private val years=arrayOf(
        intArrayOf(12,16,15,7,5),
        intArrayOf(9,8,7,7,7),
        intArrayOf(12,6,8,9,9),
        intArrayOf(9,7,19,12,12),
        intArrayOf(8,8,12,12,10),
        intArrayOf(7,6,5,6,7),
        intArrayOf(15,13,19,9,8),
        intArrayOf(6,5,6,8,7),
        intArrayOf(5,5,14,8,7),
        intArrayOf(15,14,5,16,8),
        intArrayOf(15,6,14,9,10),
        intArrayOf(9,16,9,17,6)
    )
    private val months=intArrayOf(6,7,18,9,5,16,9,15,18,8,9,5)
    private val days=intArrayOf(5,10,8,15,16,15,8,16,8,16,9,17,8,17,10,8,9,18,5,15,10,9,8,9,15,18,7,8,16,6)
    private val hours=intArrayOf(16,6,7,10,6,16,10,8,8,9,9,6)
    fun weight(yearIndex:Int,month:Int,day:Int,hour:Int,leap:Boolean=false):ClassicEngine.Weight? {
        require(yearIndex in 0..59&&month in 1..12&&day in 1..30&&hour in 0..11)
        if(leap)return null
        return ClassicEngine.Weight(years[yearIndex%12][(yearIndex%10)/2],months[month-1],days[day-1],hours[hour])
    }
    private val summaries=listOf(
        "Cuộc đời được sách luận là bệnh tật, nghèo khổ, long đong; áo quần tiền bạc nhờ người dưng giúp, khó nhờ anh em thân thích.",
        "Vận mạng gian nan, nhiều mưu tính mà ít nhàn; ở gần anh em không thuận, xa quê mới yên.",
        "Phước lộc nhiều, gia đình tạo dựng được nhà cửa; khó nhờ họ hàng, lưu lạc xa quê nhưng tuổi già được yên.",
        "Được hưởng của ông cha và cơ nghiệp gia đình; anh em thường tranh đấu, nhờ cần kiệm mà nên cửa nhà.",
        "Làm ra nhiều của nhưng cũng tiêu tán; mưu trí nhiều mà khó yên. Xa quê tìm cách lập nghiệp, tuổi muộn có lúc nhàn.",
        "Biết văn chương, nối nghiệp tổ phụ, làm chủ công việc; hưởng quyền quý dù cha mẹ là dân dã.",
        "Thuở nhỏ cực khổ, sách nói đến cảnh xa cha mẹ; đổi họ tên thì tốt theo lời đoán, về sau sống lâu và vinh hiển.",
        "Tuổi nhỏ vận mỏng, lớn lên công nghiệp mới thành; khoảng bốn mươi tuổi có tài lộc. Sách nhắc việc dời cư và đổi họ.",
        "Đời lao đao, đi đây đi đó; lo lắng, cần kiệm suốt đời, đến già vẫn có nỗi lo vì tài của cạn.",
        "Thuở nhỏ khó nuôi, cha mẹ phải lo thuốc thang; xa quê lập gia đình, trung và hậu vận thu được tài lộc.",
        "Tuổi nhỏ khó giữ tiền, có của cũng tan; trung và hậu vận đủ cơm áo, công danh và tài lợi nổi tiếng.",
        "Sách luận con cái gây hao tán cho cha mẹ, của cải trung niên tiêu hết; về già mới hưởng tài lộc.",
        "Phước theo đường tu niệm; sách nói đến tăng đạo, xa quê ở chùa, tụng niệm ban đêm.",
        "Làm có của nhưng giữ không yên; hưởng cơ nghiệp tổ phụ, tự nắm giữ việc kinh doanh, về sau y lộc an nhàn.",
        "Không hưởng của ông cha, một mình gây dựng nhà cửa; được phước che chở, sách luận làm quan phải đổi đi xa.",
        "Vận mạng khổ, anh em xung khắc tranh đấu; có tài lộc do ông cha để lại nhưng rốt cuộc khó thành.",
        "Cơm áo có đủ nhưng cuộc sống gian truân, luôn lo lắng; vất vả và tiết kiệm, có của cũng không dám tiêu.",
        "Vận số không yên, lận đận lao đao; cần kiệm siêng năng dựng gia đình, đến tuổi muộn mới nhàn.",
        "Ăn mặc hơn mức thường, tự chủ trong tính toán; sách nhắc ý muốn hơn người dễ gây họa, kiên nhẫn thì tuổi muộn an khang.",
        "Vận mạng long đong, không cậy được anh em thân tộc; nhờ quý nhân xa xứ, tuổi lớn gặp cảnh bệnh tật khổ sở theo sách.",
        "Trưởng thành thảo ngay, siêng năng lo việc; trung niên có gia thất, tài lộc, tuổi muộn được tốt đẹp.",
        "Sách luận thông minh, khéo léo, biết nhiều nghề; tuổi muộn thanh nhàn, an ninh.",
        "Vận mạng nhiều lo âu; dù làm ra tài lợi và giàu có vẫn không sung sướng, còn nhiều khổ tâm.",
        "Tiền vận khó có lợi danh, phải làm nhiều mới có tiền; con cái khó nuôi, xa quê và ông bà.",
        "Đi xa bốn phương, anh em xung khắc; sách nhắc đổi tên họ, về già mới hưởng tài lợi.",
        "Vận gặp may, vợ con được hưởng; hay làm phước, tài lộc nhiều và hưởng lâu dài theo sách.",
        "Tuổi đầu gian nan, làm ra của khó giữ, không nhờ thân thích; tuổi muộn thanh nhàn.",
        "Sách luận sáng suốt, tự tay lập gia đình, có phú quý tài lộc; trung nghĩa, thật tình.",
        "Vì danh lợi mà lo khổ; khoảng ba mươi tuổi gặp phước lộc, tuổi muộn đủ ấm no không cần người giúp.",
        "Đời vinh hiển, gia đạo hưng thịnh, ít lo cực nhọc; đông anh em con cháu, có quyền tước công danh.",
        "Thong thả, ít thiếu hụt; sách quy phước cho đức ông bà, sự nghiệp hưng vượng lâu dài.",
        "Thoát cảnh khó thuở sinh ra, tự lập gia đình không cậy ai; cơm áo đủ, tuổi muộn hưởng lâu dài.",
        "Có phước hiển vinh, học hành thông minh, công danh phú quý và quyền tước; tuổi lớn hưởng lộc triều đình theo cách nói cổ.",
        "Gắng công học tập, siêng năng từ nhỏ, thi đỗ và có quyền tước; sự nghiệp thành, phú quý vinh hoa.",
        "Lễ nghĩa, khôn ngoan, phước lộc giàu có; vẫn cực nhọc lo toan, của đầy kho cũng chẳng nhàn.",
        "Phước lộc phong vinh, vạn sự yên; công danh tài lộc về sau, trọn đời sung sướng theo sách.",
        "Y thực tự đến, danh lợi song toàn; hưởng lộc triều đình, đai ngọc áo thêu theo cách nói cổ.",
        "Thông thái, có tài lập nghiệp, học hành thi đỗ, quyền tước; sách ví cảnh cưỡi ngựa về làng vinh danh.",
        "Học hành đỗ đạt, nổi danh làm vẻ vang cha mẹ; cơm áo no ấm, sự nghiệp và tài sản nhờ học hành.",
        "Lớn lên có tiếng, học hành đỗ đạt; phú quý tài lộc, tuổi muộn hưởng an ổn.",
        "Phước lớn, học hành làm hiển danh dòng họ, hưởng áo mũ khanh tướng, phú quý vinh hoa.",
        "Quan tước, phú quý kiết xương; học hành thông thái, đỗ đạt và hưởng lộc triều đình.",
        "Phú quý an khang, thông hiểu văn võ, oai danh; tuổi muộn vẫn có tài lộc.",
        "Có phước đức cha mẹ, bền chí học hành thì thành; giúp nước, có quyền tước, thanh danh.",
        "Bền chí học hành mới thành, giúp nước có oai danh; sách luận hưởng nhiều quyền tước, lợi danh.",
        "Xa quê lập nghiệp nơi xứ người; y lộc tiền tài có, hậu vận hưởng phước khi về già.",
        "Phú quý sẵn có mà không phải khổ cầu; mưu tính chẳng lâu, mười năm sự nghiệp hóa hỏa, ngày đêm lo khổ.",
        "Tiền vận tài lộc long đong, khó nhờ anh em; sách luận phú quý về sau, tuổi muộn hưởng phước gia đình.",
        "Cực nhọc gian nan, phải lao tâm khổ trí mới yên; có sự nghiệp gia tài nhưng hưởng đời chẳng nhàn.",
        "Về sau nổi tiếng, hưởng công hầu quan tước an ổn; sách quy phước lộc cho nhân đức tổ phụ."
    )
    data class Reading(val total:Int,val summary:String,val printedPage:Int){
        val pdfPage get()=printedPage+1
    }
    fun reading(total:Int):Reading? {
        val summary=summaries.getOrNull(total-22)?:return null
        val page=when(total){in 22..29->16;in 30..38->17;in 39..47->18;in 48..56->19;in 57..64->20;else->21}
        return Reading(total,summary,page)
    }
    val count get()=summaries.size
}
