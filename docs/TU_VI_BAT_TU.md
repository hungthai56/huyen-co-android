# Tử vi & Bát tự — v0.7.0

Hai hệ lập lá số độc lập, không lấy bảng cân xương, 12 cung nhân tướng hay ngũ sắc làm quy tắc an sao. Nguồn chuyên biệt bổ sung, không gán cho bốn cuốn sách của dự án. Không sửa nội dung cổ thư hiện có.

## Tử Vi Đẩu Số
- Ngày tháng năm âm lịch Việt Nam, giờ đồng hồ UTC+7, năm theo Tết; không đổi ngày ở 23h. Tháng nhuận mặc định dùng cùng tháng; tùy chọn nửa sau (ngày 16 trở đi) dùng tháng kế tiếp để an Mệnh/Thân và phụ tinh theo tháng, giữ nguyên năm/ngày sinh.
- Khởi Dần tháng Giêng, đếm thuận tới tháng sinh; từ đó đếm nghịch giờ để an Mệnh, thuận giờ để an Thân. 12 cung đi nghịch từ Mệnh. Can cung từ Ngũ Hổ Độn; nạp âm can chi cung Mệnh xác định cục: Thủy 2, Mộc 3, Kim 4, Thổ 5, Hỏa 6.
- An Tử Vi: q = ceil(ngày/cục), r = q*cục - ngày; từ Dần tiến q-1, cộng r chẵn hoặc trừ r lẻ. Chòm Tử Vi và Thiên Phủ theo các khoảng cố định, Phủ đối xứng qua Dần–Thân. Đối chiếu phép tính 150 ô với https://tuvichinhxac.com/bang-an-sao-tu-vi-theo-cuc-va-ngay-sinh và https://sonchu.vn/nghien-cuu/cuc-ii .
- 9 phụ tinh: Lộc Tồn, Kình Dương, Đà La, Văn Xương, Văn Khúc, Tả Phù, Hữu Bật, Địa Kiếp và Thiên Không (tên theo nguồn Tử Vi Đẩu Số toàn thư, sao an nghịch từ Hợi theo giờ; trường phái Việt có thể gọi Địa Không). Không đồng nhất với sao Thiên Không an theo năm trong một số hệ.
- Tứ Hóa: dùng dị bản Canh = Dương/Vũ/Đồng/Âm, Nhâm = Lương/Tử/Phủ/Vũ. Đây là lựa chọn cố định, không trộn với bản Canh Dương/Vũ/Âm/Đồng hoặc Nhâm Lương/Tử/Tả/Vũ. Nguồn Mệnh/Thân, cung, sao và dị bản: https://hocphongthuy.vn/lap-la-so-tu-vi-10753.html . Đại hạn theo tuổi mụ, khởi tại Mệnh bằng số cục, mỗi cung 10 năm, dương nam/âm nữ thuận, âm nam/dương nữ nghịch.
- Lá số 12 cung tương tác, chi tiết cung, tam hợp và đối cung. Chưa tính toàn bộ phụ tinh, Tuần/Triệt, miếu vượng, tiểu hạn, luận cách cục hay dự đoán cá nhân.

## Tứ trụ Bát tự
- Ngày giờ dương lịch 1976–2099 theo UTC+7; năm đổi khi Lập Xuân, tháng theo 12 tiết lệnh; Ngũ Hổ Độn, Ngũ Thử Độn. Ngày mặc định đổi lúc 23h nếu bật tùy chọn giờ Tý đầu; chỉ ảnh hưởng trụ ngày/giờ, không đổi thời điểm tiết khí.
- Nhật chủ = can ngày; tàng can 12 chi và Thập thần theo ngũ hành/âm dương. Nạp âm lấy bảng đã dùng từ v0.6.0. Đếm 8 chữ bề mặt, không phải phép đánh giá vượng suy, không tự chọn dụng thần.
- Đại vận tiến/nghịch từ trụ tháng, theo âm dương can năm và giới tính. Tìm giao tiết gần nhất đúng chiều bằng kinh độ mặt trời xấp xỉ của VietCalendar. Ba ngày = một năm, 6 giờ = một tháng tuổi, làm tròn tới tháng; hiển thị 10 chặng, mỗi chặng 10 năm. Lưu niên tra can chi năm theo Lập Xuân, nạp âm và thập thần can năm, chưa luận vận.
- Nguồn: https://www.tuvithientuong.vn/bat-tu và https://amlichvn.net/lap-la-so-bat-tu/ . Phạm vi lịch pháp và mô hình thiên văn của dự án vẫn là xấp xỉ; các ca sát sóc/giao tiết cần kiểm tra với lịch thiên văn chính xác. Không tính giờ Mặt Trời thực hoặc lịch lịch sử ngoài phạm vi.

Đã thêm test 150 ô và các mốc, đã đối chiếu tĩnh công thức an Tử Vi 150/150 bằng JavaScript. Chưa chạy JUnit Android, chưa build APK. Không tuyên bố đã có hệ thống luận Tử Vi/Bát tự đầy đủ hoặc dự đoán được vận mệnh.
