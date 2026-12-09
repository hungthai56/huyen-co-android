# Giao diện thương mại — v0.9.0

## Trải nghiệm
- Trang chủ gọn: thông tin lịch hôm nay, tìm nhanh, sáu lối tắt, hồ sơ và sự kiện sắp tới. Các chức năng còn lại nằm trong Khám phá, không xếp thành nhiều thẻ dài trên trang chủ.
- 29 đích tra cứu, phân thành 7 nhóm; tìm tiếng Việt có/không dấu theo tên, từ khóa, mô tả, chỉ mục hình tướng và giấc mơ. Không tìm toàn văn PDF.
- Điều hướng 5 tab: Trang chủ, Lịch, Khám phá, Cổ thư, Cá nhân. Cài đặt mở từ biểu tượng trên trang chủ hoặc Khám phá. Từ ô chức năng mở đúng nhóm việc, tab Tử vi/Bát tự, tab phong thủy/nhân tướng. Quay lại trang gốc từ trình đọc. Không thêm công cụ giả.
- Hai bảng màu Huyền ngọc (mặc định) và Giấy ngà, tùy chọn Theo thiết bị, lưu SharedPreferences riêng. Typography, thẻ, màu cát/hung, viền và icon điều hướng thống nhất; dialog chọn ngày/giờ dùng theme Android tương ứng. Widget giữ màu Huyền ngọc để tránh đổi khi launcher cập nhật.
- Icon vector vẽ bằng Canvas, hoạt ảnh đổi màu tab và mở/thu phần ghi chú; không có gói ảnh/icon mới. Ghi chú phương pháp xem ngày và lá số vẫn nguyên nội dung nhưng được thu gọn. Các ghi chú thiết yếu khác được giữ.
- Không thay công thức, dữ liệu cổ thư, package ID, cơ chế cập nhật hay định dạng sao lưu cá nhân. Giao diện cũ trong các module được kế thừa và áp dụng palette chung, chưa thiết kế lại từng màn hình nhỏ.

## Kiểm tra
- Rà soát tĩnh 29 route duy nhất, mọi base route có nhánh xử lý trong MainActivity. Thêm FeatureCatalogTest cho tìm kiếm và danh mục; chưa chạy JUnit.
- Trước phát hành: kiểm thử cả hai theme và theme hệ thống trên màn hình 320–430dp, font hệ thống 100–150%, tab 5 mục, bàn phím, điều hướng quay lại, mở nguồn gốc từ mọi module, kiểm tra ngày tốt và lá số, khôi phục hồ sơ, widget, dialog, cập nhật APK. Đặc biệt kiểm tra các màu biểu đồ cố định, canvas và chữ nhỏ trong lá số. Kiểm tra Android 8–15, thanh hệ thống, xoay màn hình, chế độ offline.
- Chưa đo hiệu năng, chưa có ảnh chụp từ APK thực tế, chưa xác minh biên dịch/thiết bị. Build thủ công vẫn tạm hoãn theo yêu cầu chủ dự án. Giai đoạn 1.0.0 sẽ chạy kiểm thử, xử lý lỗi và ký phát hành.
