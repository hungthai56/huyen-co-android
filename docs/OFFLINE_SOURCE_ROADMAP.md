# Huyền Cơ — đợt tinh gọn ngoại tuyến, sau Ngũ sắc 5

## Quy định triển khai (đợt tinh gọn)
- Không build APK, không tăng version, không phát hành trong đợt tinh gọn; bản thử 1.0.2 được yêu cầu riêng. Android CI chỉ chạy khi chủ dự án chủ động yêu cầu (workflow_dispatch). Giữ nguyên khóa ký, package ID và cơ chế cập nhật bản phát hành để dùng ở đợt phát hành sau.
- Chỉ hiển thị chức năng có dữ liệu xử lý/luận giải trực tiếp trong ứng dụng. Không chuyển người dùng sang bản scan, trình đọc PDF hay trang web để xem kết quả. Chức năng chưa có chuyển sang Nội dung & tiến độ → Chưa có / 10 tài liệu.
- Không tự suy diễn từ kiến thức phổ thông để lấp các mục chưa số hóa. Khi đọc tiếp một cuốn, lưu điều kiện, phép tính, tượng, lời giải, lời đoán, lời dặn, ngoại lệ và nguồn trang in; ghi rõ dị bản. Không rút cụt ý. Không khẳng định hiệu quả giải hạn thực tế. Không công khai bản scan/toàn văn khi chưa xác minh quyền phân phối.

## Thay đổi mã nguồn
- Bỏ nhập/mở/đọc PDF, PdfRenderer và các nút xem nguyên văn. Mục lời tổng đoán cân xương đọc trực tiếp 50 mục đã nhập. Quẻ có lời luận đọc trực tiếp; quẻ thiếu lời luận chỉ ghi trạng thái chưa có. Không thay dữ liệu quẻ.
- Bỏ màn hình atlas nhân tướng chỉ dẫn tới sách; bỏ màn hình lá số chưa đủ căn cứ, thước Lỗ Ban và tra nạp âm chưa kiểm chứng khỏi menu. Gỡ màn hình bộ lọc ngày bổ sung cũ. Cưới hỏi, động thổ và xuất hành giữ phần phép tra có nguồn; không đánh dấu tốt/xấu toàn diện. Lịch âm dương không hiển thị bộ phân loại giờ/ngày chưa được đối chiếu. La bàn cảm biến chỉ hỗ trợ xác định phương vị nội bộ.
- Bỏ widget lịch và chuyển sự kiện sang lịch Android; giữ hồ sơ, sự kiện nội bộ, lịch sử gieo quẻ, nhật ký giấc mơ và sao lưu JSON do người dùng chủ động. Giữ cấu trúc dữ liệu sao lưu cũ. Dấu trang cũ chỉ giữ tương thích, không còn trình đọc. Tài liệu đã nhập ở phiên bản trước không tự xóa; Cài đặt có nút dọn bản sao cục bộ với xác nhận, không xóa tệp gốc ngoài ứng dụng.
- 17 mục hiện trong danh mục (gồm tiện ích), 3 nhóm xem ngày, 4 tab phong thủy. Màn hình Nội dung & tiến độ có 3 tab: Đã có / Chưa có / 10 tài liệu. Chỉ mục nguồn được giữ để làm việc tiếp, không xem chỉ mục là hoàn thành lời luận.
- Chưa chạy Android CI, chưa build, chưa thử trên thiết bị, chưa đo dung lượng APK. Các thay đổi chỉ nằm trong mã nguồn.

## Danh sách công việc theo 10 tài liệu
Đây là danh sách phát triển dựa trên tên tài liệu người dùng đã cung cấp và các đợt đối chiếu trước, không phải khẳng định đã đọc toàn văn 10 sách trong đợt dọn giao diện.

| Tài liệu | Phần còn thiếu hoặc cần rà soát |
|---|---|
| Sách Coi Số | Phép đo tay; đầy đủ lời cân lượng và ngoại lệ nhập liệu/giao tiết. |
| Sách Coi Tướng | Bộ vị, ngũ nhạc, tam đình, 12 cung, từng hình tướng, nốt ruồi, 72 mục vân bàn tay/vân lưng tay. |
| Sách Đoán Mộng | Đã nhập 599 tình huống nhóm 1–16 và lời dặn tr. 148–149; còn nhóm 17–27, các phần khảo nghĩa/khảo điềm chưa nhập. Nhật ký đã có. |
| Sách Coi Bói | Đã nhập 125/125; kiểm lại lời luận và các phép hợp/xung/hại/hình, phương pháp gieo, lời dặn cuối sách. |
| Đại Diệc Toàn Bộ | Mở rộng lời luận cân lượng, tuổi, nam/nữ, mùa sanh, sao/hạn, điều kiện, nghi thức, Trực và đếm đòn tay. |
| Tam Ngươn Đại Lược | Bảng chọn ngày còn thiếu, bất tương, hung niên, tháng nhuận và điều kỵ riêng. |
| Tam Ngươn Tiểu Lược | Các bài chưa nhập, lời luận sao/hạn, điều kiện xuất hành và dựng nhà, nghi thức và dị bản. |
| Tiên Thiên Diệc Số | Đối chiếu từng phần và phép lập quẻ; chưa có bộ luận Dịch hoàn chỉnh. |
| Đại Độn Toán Số | Phép Kim Lâu còn thiếu, ngoại lệ Khoan Ốc, các phép toán số; đối chiếu các bộ quẻ/xăm nếu có. |
| Tam Ngươn Đồ Hình | Kiểm lại đồ hình, bảng cung, phương vị, điều kiện, nạp âm và phép phối hợp. |

## Ưu tiên
1. Đã nhập quẻ 106–125; tiếp tục rà soát dữ liệu quẻ cũ theo bản in.
2. Giải mộng và nhân tướng: chỉ mở chức năng khi có dữ liệu lời luận tương ứng, không dùng lại nút PDF.
3. Hoàn thiện chọn ngày và phép xây dựng theo từng bảng, rồi các phần Dịch/Đại Độn và mục khác xác minh được. Không áp đặt kiến thức ngoài 10 tài liệu cho Tử vi, Bát tự hoặc Lỗ Ban nếu nguồn không hỗ trợ.

Các công cụ lịch và cảm biến là tiện ích kỹ thuật, không phải lời phán cổ thư. Các mục đã nhập vẫn là diễn giải quan niệm truyền thống, chưa đồng nghĩa toàn bộ sách đã được số hóa.
