package vn.hungit.huyenco

internal data class Feature(val route:String,val title:String,val subtitle:String,val icon:String,val group:String,val keywords:String="")
internal object FeatureCatalog {
    val features=listOf(
        Feature("calendar","Lịch âm dương","Đổi ngày, tiết khí, Can Chi","calendar","Lịch & ngày tốt","lịch vạn niên ngày tháng dương âm"),
        Feature("auspicious:WEDDING","Cưới hỏi","Tháng cưới theo tuổi cô dâu, bảng ngày","heart","Lịch & ngày tốt","đám cưới kết hôn hôn lễ"),
        Feature("auspicious:GROUND","Động thổ","Chọn ngày khởi công","house","Lịch & ngày tốt","xây nhà xây dựng"),
        Feature("auspicious:TRAVEL","Xuất hành","Chọn ngày đi xa","compass","Lịch & ngày tốt","du lịch"),
        Feature("weight","Cân xương","Luận số theo lượng chỉ","scale","Bản mệnh","cân xương đoán số"),
        Feature("classicaldestiny","Luận mạng cổ thư","Tuổi, mùa sanh, sao hạn","orbit","Bản mệnh","đại diệc vận mạng cửu diệu trực"),
        Feature("elements","Can chi & Ngũ hành","Thiên can, địa chi","orbit","Bản mệnh","âm dương 12 con giáp"),
        Feature("cast","Ngũ sắc","Gieo và tra 125 quẻ","spark","Chiêm vận & giải mộng","coi bói chiêm vận quẻ"),
        Feature("dream","Nhật ký giấc mơ","Ghi chép; lời luận đang phát triển","moon","Chiêm vận & giải mộng","giấc mơ đoán mộng"),
        Feature("fengshui:HOUSE","Hướng nhà","Cung phi Bát trạch","house","Phong thủy","đông tứ tây tứ mệnh"),
        Feature("fengshui:COMPASS","La bàn","Phương vị Bắc từ","compass","Phong thủy","đo hướng"),
        Feature("fengshui:AGE","Tuổi làm nhà","Bảng tuổi cất nhà, Trực sanh khắc","house","Phong thủy","tuổi xây nhà kim lâu hoang ốc hoan ốc tam tai đòn dông đòn tay"),
        Feature("fengshui:PAIR","Phối cung cưới gả","Tra cung theo cổ thư","heart","Phong thủy","vợ chồng cưới gả"),
        Feature("library","Nội dung & tiến độ","Tra cứu nội bộ, mục chưa có","book","Thư viện","sách coi số coi tướng đoán mộng coi bói"),
        Feature("index","Lời tổng đoán","100 mục cân xương từ hai sách","book","Thư viện","lượng chỉ cổ thư"),
        Feature("personal","Cá nhân","Hồ sơ, sự kiện, sao lưu","person","Tiện ích","gia đình sự kiện sao lưu backup"),
        Feature("settings","Cài đặt","Giao diện và cập nhật","settings","Tiện ích","sáng tối dark light phiên bản")
    )
    val quick=listOf("auspicious:WEDDING","classicaldestiny","weight","fengshui:COMPASS","fengshui:AGE","cast")
    fun search(q:String)=features.filter{PhysiognomyCatalog.matches(q,it.title,it.subtitle,it.group,it.keywords)}
    fun find(route:String)=features.firstOrNull{it.route==route}
}
