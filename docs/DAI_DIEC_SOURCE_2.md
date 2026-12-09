# Bộ 10 cổ thư — đợt Đại Diệc 2: luận mạng, mùa sanh, sao hạn

Nguồn chính: Lê Văn Nhân, Đại Diệc Toàn Bộ, bản PDF chủ dự án gửi. Đọc trực tiếp trang in 21–29 (PDF 22–30). Nội dung hiển thị là lược giải, không phải chép nguyên văn và không phải dự đoán được kiểm chứng.

## Dữ liệu đã nhập
- Bài 8, trang in 21–24: đủ chín sao La Hầu, Thổ Tú, Thủy Diệu, Thái Bạch, Vân Hớn, Thái Dương, Kế Đô, Thái Âm, Mộc Đức. Lưu lời luận theo bản in, tháng được nhắc đến, ngày cúng, số ngọn đèn, hướng và màu giấy bài vị. Giữ các dị biệt Thái Dương thuộc Mộc, Thái Âm có lời luận bất lợi và bài vị giấy vàng. Không thay bằng bảng sao phổ biến. Nghi thức được trình bày như ghi chép phong tục, không khẳng định giải hạn.
- Bài 9, trang in 25: tám hạn Huỳnh Tuyền, Tam Kheo, Ngũ Mộ, Thiên Tinh, Tán Tận, Thiên La, Địa Võng, Diêm Vương. Tra theo tên hạn đã biết. Chưa mã hóa phép xác định sao/hạn theo tuổi và năm, chưa đọc đủ các bảng liên quan ở các sách khác.
- Bài 10, trang in 25–26: đủ 12 tháng âm lịch chia bốn mùa, hành từng tháng, 20 cặp mùa/mạng. Vượng và Tướng tốt; Tử xấu nhất, Tù xấu nhì, Hưu xấu thứ ba theo sách. Tháng cuối mỗi mùa thuộc Thổ, không vì vậy tự thay quy tắc cả mùa. Không luận tháng nhuận khi chưa có quy ước. Chọn hồ sơ để lấy tháng âm và mạng từ bảng năm sinh Tam Ngươn Đồ Hình (tr.6–14); hoặc nhập mạng đã biết.
- Bài 11, trang in 26–29: sáu mục Giáp Tý, Ất Sửu, Bính Dần, Đinh Mẹo, Mậu Thìn, Kỷ Tỵ đã có cung, mạng, trực và lời lược giải theo sách. Giữ lời luận riêng từng tuổi, không gộp với bảng mùa chung. Các mục còn lại báo chưa nhập; không mượn lời của tuổi khác. Chưa nhập riêng các đoạn luận nam/nữ hoặc toàn văn thơ.

## Điều hướng và giới hạn
- Khám phá → Bản mệnh → Luận mạng cổ thư; cũng có lối tắt ở trang chủ. Ba tab: Vận mạng, Mùa sanh, Sao & hạn. Đọc lời đã nhập không cần PDF.
- Tạm khóa hiển thị lá số Tử vi/Bát tự cũ qua các route destiny vì quy tắc chưa được chứng minh từ 10 sách. Giữ mã nguồn cũ để kiểm chứng sau, không gọi luận mạng theo Can Chi là lá số Đẩu Số.
- Chưa đủ 60 lời luận tuổi (6/60), chưa luận riêng đầy đủ 12 trực, chưa tự an sao/hạn, chưa thay Kim Lâu/Hoang Ốc. Các phần khác như lịch/widget, nạp âm, Lỗ Ban còn cần kiểm toán nguồn. Đây chưa phải bản đạt yêu cầu chỉ dùng 10 sách cho toàn app.

## Kiểm tra
- Đã đọc ảnh trang gốc; kiểm tra tĩnh mã đã commit: 6 mục tuổi đúng chỉ mục 0–5, 9 sao/8 hạn không trùng, 30 route duy nhất có màn hình đích, lá số ngoài nguồn đã khóa ở điều hướng chính.
- Thêm DaiDiecDestinyTest và cập nhật FeatureCatalogTest. Chưa chạy JUnit/Android CI, chưa kiểm thử thiết bị, không tăng version, không build hoặc phát hành APK.
