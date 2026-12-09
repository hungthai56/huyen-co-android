package vn.hungit.huyenco

internal data class Feature(val route:String,val title:String,val subtitle:String,val icon:String,val group:String,val keywords:String="")
internal object FeatureCatalog {
    val features=listOf(
        Feature("calendar","Lịch âm dương","Đổi ngày, tiết khí, giờ tốt","calendar","Lịch & ngày tốt","lịch vạn niên ngày tháng dương âm"),
        Feature("auspicious:WEDDING","Cưới hỏi","Chọn ngày theo hai tuổi","heart","Lịch & ngày tốt","đám cưới kết hôn hôn lễ"),
        Feature("auspicious:GROUND","Động thổ","Chọn ngày khởi công","house","Lịch & ngày tốt","xây nhà xây dựng"),
        Feature("auspicious:HOUSE","Nhập trạch","Ngày về nhà mới","house","Lịch & ngày tốt","chuyển nhà"),
        Feature("auspicious:BUSINESS","Khai trương","Chọn ngày mở cửa","shop","Lịch & ngày tốt","mở hàng kinh doanh"),
        Feature("auspicious:TRAVEL","Xuất hành","Chọn ngày đi xa","compass","Lịch & ngày tốt","du lịch"),
        Feature("auspicious:VEHICLE","Nhận xe","Ngày nhận phương tiện","compass","Lịch & ngày tốt","mua xe"),
        Feature("auspicious:CONTRACT","Ký hợp đồng","Ngày ký kết","book","Lịch & ngày tốt","giao dịch"),
        Feature("auspicious:GENERAL","Xem ngày tốt","Hoàng đạo, 12 trực, ngày kỵ","calendar","Lịch & ngày tốt","vạn sự cát hung giờ hoàng đạo"),
        Feature("weight","Cân xương","Luận số theo lượng chỉ","scale","Bản mệnh","cân xương đoán số"),
        Feature("classicaldestiny","Luận mạng cổ thư","Tuổi, mùa sanh, sao hạn","orbit","Bản mệnh","đại diệc vận mạng cửu diệu trực"),
        Feature("destiny:0","Tử vi","Chưa đủ nguồn an sao","orbit","Bản mệnh","đẩu số an sao đại hạn"),
        Feature("destiny:1","Bát tự","Chưa đủ nguồn luận giải","grid","Bản mệnh","nhật chủ tàng can lưu niên"),
        Feature("elements","Can chi & Ngũ hành","Thiên can, địa chi","orbit","Bản mệnh","âm dương 12 con giáp"),
        Feature("fengshui:NAP","Nạp âm","60 hoa giáp","orbit","Bản mệnh","ngũ hành bản mệnh"),
        Feature("physiognomy:FACE","Nhân tướng","Bản đồ 13 bộ vị, 12 cung","person","Nhân tướng","khuôn mặt ngũ nhạc tam đình"),
        Feature("physiognomy:PALM","Vân bàn tay","72 mục tra cứu","hand","Nhân tướng","chỉ tay xem tay"),
        Feature("physiognomy:MOLE","Nốt ruồi","Tra theo vị trí","person","Nhân tướng","chí điểm"),
        Feature("physiognomy:INDEX","Từ điển hình tướng","Tra theo bộ phận","search","Nhân tướng","mắt mũi môi tai lông mày"),
        Feature("cast","Ngũ sắc","Gieo và tra 125 quẻ","spark","Chiêm vận & giải mộng","coi bói chiêm vận quẻ"),
        Feature("dream","Giải mộng","27 nhóm và nhật ký","moon","Chiêm vận & giải mộng","giấc mơ đoán mộng"),
        Feature("fengshui:HOUSE","Hướng nhà","Cung phi Bát trạch","house","Phong thủy","đông tứ tây tứ mệnh"),
        Feature("fengshui:COMPASS","La bàn","Phương vị Bắc từ","compass","Phong thủy","đo hướng"),
        Feature("fengshui:RULER","Thước Lỗ Ban","Thông thủy, phủ bì, âm phần","ruler","Phong thủy","kích thước 52 42 38"),
        Feature("fengshui:AGE","Tuổi làm nhà","Bảng tuổi cất nhà, Trực sanh khắc","house","Phong thủy","tuổi xây nhà kim lâu hoang ốc hoan ốc tam tai đòn dông đòn tay"),
        Feature("fengshui:PAIR","Hợp tuổi","Can chi, nạp âm, du niên","heart","Phong thủy","vợ chồng làm ăn"),
        Feature("library","Thư viện cổ thư","Bốn bản sách gốc","book","Thư viện","sách coi số coi tướng đoán mộng coi bói"),
        Feature("index","Lời tổng đoán","50 mục cân xương","book","Thư viện","lượng chỉ cổ thư"),
        Feature("personal","Cá nhân","Hồ sơ, sự kiện, yêu thích","person","Tiện ích","gia đình widget sao lưu backup"),
        Feature("settings","Cài đặt","Giao diện và cập nhật","settings","Tiện ích","sáng tối dark light phiên bản")
    )
    val quick=listOf("auspicious:WEDDING","classicaldestiny","weight","fengshui:COMPASS","physiognomy:FACE","cast")
    fun search(q:String)=features.filter{PhysiognomyCatalog.matches(q,it.title,it.subtitle,it.group,it.keywords)}
    fun find(route:String)=features.firstOrNull{it.route==route}
}
