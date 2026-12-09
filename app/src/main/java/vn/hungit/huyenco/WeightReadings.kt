package vn.hungit.huyenco

/**
 * Lược giải từng mục I–L từ Sách Coi Số, trang in 9–17.
 * Không phải bản chép nguyên văn. Giữ cả ý cát và hung của ấn bản.
 */
object WeightReadings {
    private val summaries=listOf(
        "Thân hàn cốt lạnh, cuộc đời nghèo khổ và long đong, phải vất vả kiếm ăn qua ngày, ít được thảnh thơi.",
        "Xương nhẹ, cầu mưu khó thành; sách cho rằng khó trông cậy vợ con, anh em, phải lưu lạc nơi đất khách.",
        "Phước lộc ít, gia đình khốn khó, khó dựng nghiệp và ít chỗ nương tựa họ hàng; cảnh tha hương kéo dài đến già.",
        "Tổ nghiệp suy vi, khó gây dựng gia đình; họ hàng không hòa hợp, một đời lao khổ và phải tự giữ lấy mình.",
        "Cầu no ấm gian nan, một mình mưu sinh không lúc nghỉ. Sách khuyên sớm xa quê kiếm sống, may ra tuổi già đủ ăn mặc.",
        "Việc làm ít người chung sức, khó nhờ phước đức tổ tông; tự lực từ nhỏ đến già nhưng kết quả không nổi bật.",
        "Công việc rối ren, khó hưởng sản nghiệp tổ tiên; sách nói đến cảnh làm con nuôi, đổi họ hoặc phải dời chỗ ở hai ba lần.",
        "Tiền vận luẩn quẩn, công danh muộn; ngoài bốn mươi tuổi mới có cơ hội tiến lên. Sách nhắc đến việc dời nhà, đổi họ.",
        "Lao lực phong trần, chạy vạy mưu sinh; dù siêng năng tiết kiệm cả đời, tuổi già cũng chỉ bớt ưu sầu đôi chút.",
        "Sinh kế vất vả, khó nhờ tổ nghiệp để dựng nhà; từ nửa đời trở đi mới được đủ ăn mặc.",
        "Tiền vận gặp rủi, mưu sự khó thành; tài lợi dần đến, từ trung vận ăn mặc no đủ, công danh lợi lộc thuận hơn.",
        "Ban đầu việc gì cũng khó thành, mưu tính uổng công; từ nửa đời về sau vận tốt đến, tài lợi tăng phát.",
        "Sách luận có phước khí tăng đạo, xa quê xuất gia, nương cửa Phật, tụng kinh niệm Phật thì y lộc viên mãn.",
        "Phước lượng chưa châu toàn, ít hưởng căn cơ tổ nghiệp; sách khuyên giữ cách sinh nhai cũ, đợi vận đến để đủ ăn mặc.",
        "Tự tay gây dựng gia nghiệp mà không cần quá lao lực; sớm có phước tinh chiếu mạng, nhiều việc thành đạt.",
        "Công việc khó thành, anh em ít giúp đỡ, một thân cô lập; chút tổ nghiệp có lúc còn, có lúc mất.",
        "Cốt cách thanh cao, sớm thi đậu; sách nêu khoảng tuổi 36 là lúc chuyển từ hàn vi sang phú quý.",
        "Vận mạng không thông đạt, làm việc nhọc nhằn mà thành quả tiêu tan; khổ tâm dựng gia kế, về sau nhìn lại như giấc chiêm bao.",
        "Phước lộc lâu dài, tự chủ trương mọi việc; trải qua phong sương thuở trước, về sau hưởng phước an khương.",
        "Tài cán khác người thường, công việc trước sau không đồng nhau; từ nửa đời về sau có phước tiêu diêu, hơn thời vận chưa đạt.",
        "Hậu vận được hưởng, không cần quá ưu phiền; tới nửa đời nếu vận mạng nên thì tài lợi và công danh cùng tấn phát.",
        "Sách luận tâm tính thông minh, làm việc lỗi lạc, gần người sang quý; phước lộc phong hậu, hanh thông mà ít lao lực.",
        "Phước lộc về sau hơn trước; hiện tại tài bạch chưa như ý nhưng tuổi già được vui vẻ, ít lo. Sách khuyên chớ nhọc lòng cầu cạnh.",
        "Công danh lợi lộc trước khổ, sau vẫn bôn ba; sách luận hiếm con, trai gái khó nuôi, ít được anh em phù trì.",
        "Đi đâu cũng hanh thông, sách đặc biệt nhắc việc đổi họ dời nhà; y thực không thiếu, từ nửa đời đến già đều đặn.",
        "Vượng ở tuổi già, vợ vinh con quý, bản thân vui vẻ; phước nhiều, của cải đến như dòng nước.",
        "Tuổi nhỏ vận chưa thông, lớn lên cũng chưa hưng vượng; khó nhờ anh em họ hàng, đến già mới gây dựng được sự nghiệp.",
        "Hậu phước lớn, tự gây dựng sự nghiệp làm vẻ vang gia đình; được người phú quý kính trọng, có người phục dịch theo cách nói cổ.",
        "Lao lực vì công danh tài lợi, trung vận nhiều lần gặp phước; về già tài tinh chiếu mạng, khá hơn trước.",
        "Một đời vinh huệ, việc gì cũng tấn phát, ít lao lực; anh em chú cháu như ý, nghiệp nhà nên, phước lộc dày.",
        "Một đời hanh thông, an ổn, ít phải nhọc lòng; họ hàng hòa vui, nghiệp nhà thành đạt.",
        "Sách luận khí lượng chân thật, gia nghiệp phát đạt; phước lộc cả đời, thành người giàu có.",
        "Tính trung hậu, thanh cao, học hành thông thái; thành công, y thực phong túc và an ổn.",
        "Tuổi nhỏ chạy chọt danh lợi, công sức nhiều mà ít kết quả; về sau phước lộc dồi dào, phú quý và vẻ vang dòng họ.",
        "Lễ nghĩa, thông thái, phước lộc nhiều; trải đủ ngọt đắng chua cay, rồi nguồn của dồi dào, an ổn phong hậu.",
        "Phước lộc đầy, muôn sự trọn vẹn, vinh diệu cha mẹ; oai vọng và sự kính trọng, tiêu diêu.",
        "Sách luận đỗ đạt, quan cao, phước lộc một đời; giàu sang và thọ, danh lợi kiêm toàn.",
        "Tài cao học rộng, có phần đỗ khoa bảng, làm quan sang; sách cũng dùng cách nói điêu xảo, không có thanh cốt.",
        "Tên đề bảng vàng, lập công lớn, làm vẻ vang tổ tông cha mẹ; điền sản và y lộc dư dật.",
        "Tư chất thông minh, học hỏi rộng, có danh khoa bảng; nếu không làm quan sang thì cũng thành nhà giàu.",
        "Phước lộc nhiều, học giỏi làm nên, vẻ vang cha mẹ ông bà; công khanh, phú quý vinh hoa đầy đủ.",
        "Đỗ khoa cao, làm quan lớn, giàu sang cực phẩm, nổi danh thiên hạ, gia đình quang hiển.",
        "Phú quý vinh huệ, oai quyền lộc vị ít ai sánh; ngôi cao, vàng ngọc và kho tàng đầy đủ.",
        "Tài cao giúp nước, công lớn yên dân, chức trọng triều đình, giàu sang và oai đức nổi tiếng.",
        "Phước lộc bậc nhất theo lời sách, chầu chực quân vương, vàng ngọc tích trữ, thê tử được ấm phong.",
        "Sinh ra có phước lớn, điền viên gia nghiệp hưng long; một đời phú quý, việc hanh thông hoàn hảo.",
        "Ban đầu giàu sang sẵn có, gia tư muôn vàng, ít nhọc công; nhưng mười năm sau cơ nghiệp tổ tiên trôi mất, không còn như trước.",
        "Được sách ví như sao y lộc ở nhân gian, phú quý và khiến người khác kính sợ; hưởng vinh huệ trọn đời.",
        "Phước không nhỏ, ít sầu lo, y lộc phong doanh; một đời vinh huệ phú quý.",
        "Sách luận số công hầu khanh tướng, phước tiêu diêu khoái lạc, vinh huệ phú quý cực phẩm."
    )
    fun find(total:Int):String?=summaries.getOrNull(total-22)
    val count get()=summaries.size
}
