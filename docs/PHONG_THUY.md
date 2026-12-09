# Phong thủy & Hợp tuổi — v0.6.0

## Phân biệt nguồn
Sách Coi Bói, bản scan 98 trang của chủ dự án, trang in 179–181 (PDF 91–93), có bảng ngũ hợp thiên can, lục hợp, tam hợp, lục xung, lục hại, ba cách hình, ngũ hành sinh khắc. App liên kết nguyên bản trang 179. Giữ tên hợp Ngọ–Mùi là Thái dương/Thái âm theo ấn bản. Bản scan mục sáu chi hại chỉ đọc rõ bốn cặp Tý–Mùi, Sửu–Ngọ, Thân–Hợi, Dậu–Tuất; hai cặp Dần–Tỵ, Mão–Thìn lấy theo bảng bổ sung truyền thống, không gán cho cổ thư. Cặp hình trong hai nhóm ba chi là dấu hiệu quan hệ, không khẳng định đã đủ bộ hình. Hợp hóa là tên bảng tra, không kết luận hóa khí thực tế.

## Nguồn và quy ước bổ sung
- Nạp âm: https://xembattu.io.vn/vi/tra-cuu/nap-am — 30 cặp/60 can chi, bắt đầu Giáp Tý. Tên dùng một số dị danh quen thuộc (Tích Lịch/Phích Lịch, Kim Bạch/Kim Bạc, Đại Trạch/Đại Dịch, Tang Đố/Tang Thác); không đổi hành.
- Cung phi và tám hướng: https://sogihomnay.com/cung-phi-bat-trach-cach-tinh.htm — năm sinh âm lịch đã xác định, phạm vi 1900–2099; công thức gộp: rút gọn tổng chữ số cả năm về 1–9, nam rút gọn 11 trừ tổng, nữ rút gọn tổng cộng 4; số 5 nam Khôn, nữ Cấn. Không lẫn nạp âm với cung phi. Bảng tám hướng theo tám quái; du niên hai người bằng hướng quái tương ứng. Không chấm điểm tổng.
- Tuổi làm nhà: https://giohoangdao.vn/index.php/kien-thuc/xem-tuoi-lam-nha-kim-lau-hoang-oc-tam-tai.html và https://nhamoc.net/kim-lau-hoang-oc-tam-tai/ — tuổi mụ = năm âm lịch làm nhà trừ năm âm lịch sinh cộng 1 (10–150). Kim Lâu chia 9 dư 1/3/6/8; Hoang Ốc đặt tuổi chục vào cung rồi đếm đơn vị; Tam Tai theo nhóm tam hợp. Không áp dụng tự động vào lễ cưới. Danh sách 12 năm từ năm đã chọn, giới hạn 2099.
- Lỗ Ban: https://amlichvietnam.vn/thuoc-lo-ban và https://hienlong.com.vn/thuoc-lo-ban/ — 52,2 cm thông thủy, 42,9 cm phủ bì, 38,8 cm âm phần. Tương ứng 8/8/10 cung lớn; tên Nhân lộc/Phúc lộc, Nạn/Kiếp, Mạng/Bản có dị bản. Dùng BigDecimal, mép trái bao gồm, mép phải loại trừ; chính xác tại vạch. Chưa có cung con. Không thay thế yêu cầu kỹ thuật xây dựng.
- La bàn: https://developer.android.com/develop/sensors-and-location/sensors/sensors_position và https://developer.android.com/reference/android/hardware/SensorManager — rotation vector hoặc geomagnetic rotation vector, đổi trục theo xoay màn hình, đăng ký khi resume, hủy khi pause/rời tab; Bắc từ, không hiệu chỉnh Bắc thực. Không cần GPS. Nhập phương vị thủ công khi không có cảm biến tương thích. Chưa xác nhận số đo thực tế trên điện thoại.

Tất cả các phép ngoài nguồn gốc được đánh dấu là bổ sung. Chưa lập Bát tự, Tử Vi Đẩu Số, Huyền Không Phi Tinh, 24 sơn hoặc luận mệnh đầy đủ. Nội dung văn hóa tham khảo; không bảo đảm kết quả hôn nhân, làm ăn, xây dựng.
Đã viết bộ test, chưa chạy Android CI và chưa build APK theo yêu cầu.
