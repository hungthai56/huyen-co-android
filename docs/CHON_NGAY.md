# Vạn sự cát hung — bộ lọc v0.3.0

Đây là module nguồn bổ sung, KHÔNG được gán cho bốn cuốn Tướng Mạng Mộng Bốc. Các sách được giữ nguyên văn ở thư viện. Bộ chọn ngày phản ánh phong tục và không dự đoán kết quả thực tế. Không tạo điểm may mắn tùy ý.

## Quy ước
- Ngày hoàng đạo/hắc đạo: tháng âm lịch mặc định, tháng nhuận dùng tháng cùng tên. Tùy chọn tháng tiết khí. 12 thần theo vòng, Thanh Long bắt đầu ở Tý tháng Giêng và tiến hai chi mỗi tháng. Nguồn: https://lichvansu.com/kien-thuc/ngay-hoang-dao-hac-dao
- Giờ: Thanh Long bắt đầu giờ Tý ở ngày Dần/Thân, tiến 2 chi theo vòng. Giờ Tý được hiển thị thành hai phần của ngày dân sự; không tự đổi can chi ngày tại 23:00. Nguồn: https://giohoangdao.vn/index.php/kien-thuc/gio-hoang-dao-la-gi.html
- 12 trực: chi tháng tiết khí, ngày giao tiết lấy tháng mới (tính tại 23:59:59 giờ VN); Kiến bắt đầu ở chi trùng tháng. Thiên văn hiện là xấp xỉ. Nguồn: https://giohoangdao.vn/kien-thuc/cach-xem-ngay-tot-xau.html
- Tam nương, Nguyệt kỵ, Dương Công kỵ: https://tuvicac.net/kien-thuc/ngay-ky/ . Chọn dị bản Dương Công ngày 11/2 âm (có nguồn ghi 12/2); dùng tháng nhuận như tháng chính, là quy ước của app.
- Lục xung: chi ngày và chi tuổi cách sáu vị trí; không lục xung không đồng nghĩa hợp tuổi toàn diện. Nguồn: https://phongthuyungdung.vn/xem-ngay-tot/
- Việc cụ thể: bảng trực theo nguồn trên và quy ước lọc ứng dụng, không phải toàn bộ nghi kỵ Hiệp Kỷ. Cưới, khai trương, xuất hành, ký hợp đồng lấy các trực có liên hệ trực tiếp từ bảng. Động thổ ưu tiên Chấp/Thành theo https://canchilab.com/vi/xem-ngay-tot/ ; nhập trạch, nhận xe là bộ lọc bổ sung của app, cần thêm nguồn chuyên biệt. Xung đột giữa các nguồn không được coi là lỗi cổ thư: bảng hiện được chọn công khai trong AuspiciousEngine.Event.
- Đạt bộ lọc = không có điều loại và trực thuộc nhóm ưu tiên (hoặc việc khác); cần cân nhắc = trực trung tính; có điều kỵ = ít nhất một điều loại. Mặc định yêu cầu hoàng đạo, loại các ngày kỵ và lục xung tuổi đã chọn. Có thể bỏ hai lọc đầu; vẫn hiện lý do. Không tự loại vì điểm số.
- Chưa tính đầy đủ Ngọc Hạp, Nhị thập bát tú, Sát Chủ, Thụ Tử, ngày kỵ riêng cho từng nghi lễ, Kim Lâu, Tam Tai, Hoang Ốc, Bát tự, giờ Mặt Trời thực. Không tuyên bố là phép chọn ngày toàn diện.
- Test đã viết, chưa chạy Android CI theo yêu cầu hoãn build.

