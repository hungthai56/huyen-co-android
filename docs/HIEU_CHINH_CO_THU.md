# Hiệu chỉnh theo cổ thư — sau v1.0.0

Mục tiêu: kết quả hiển thị trực tiếp trong app, không xem việc mở trang PDF là đã hoàn thiện luận giải. Không đánh tráo nguồn; giữ ý cát/hung, thuật ngữ và bối cảnh cổ. Bản lược giải được ghi nhãn, không gọi là nguyên văn.

## Đã làm trong lần hiệu chỉnh này
- Sách Coi Số, PDF 11–19 / trang in 9–17: đủ 50 mục I–L (22–71 chỉ) được lược giải theo từng mục, hiển thị trực tiếp sau tính cân xương. Không sinh lời đoán cho 21 chỉ. Các kết quả bất lợi được giữ nguyên ý, kể cả mục XVIII 39 chỉ và XLVII 68 chỉ. Bảng năm/tháng/ngày/giờ ở trang in 7–9 được mở đối chiếu lại; tháng nhuận nửa đầu dùng tháng cùng tên trước nhuận, nửa sau dùng tháng kế.
- Sách Coi Bói, PDF 7–9 / trang in 183–185: ba quẻ đầu có tượng quẻ, lời giải, lời đoán lược giải trực tiếp; 122 quẻ còn lại chưa có văn bản giải, chỉ mục vẫn sử dụng được. Không suy diễn lời đoán từ ngũ hành chung.
- Sách Coi Bói, PDF 91 / trang in 179: thêm bảng năm can hợp, sáu chi hợp, nhóm ba chi hợp, sáu chi xung, bốn cặp hại thực sự in trong scan, các nhóm hình. Hiển thị riêng khi đối chiếu hai tuổi, cũng như đối chiếu ngày với tuổi. Không gọi việc ứng dụng bảng này là phép chọn ngày cưới hoàn chỉnh của sách. Chưa triển khai tự hình vì bản in có chi khác với bảng phổ biến; cần đối chiếu dị bản, không tự sửa.
- Cưới hỏi/động thổ: bộ lọc 12 trực, ngày kỵ, hoàng đạo vẫn là nguồn bổ sung; phần đối chiếu cổ thư và bộ lọc phải được phân biệt.
- Tử Vi Đẩu Số/Bát tự, Bát trạch, la bàn, thước Lỗ Ban: không gán công thức bổ sung cho 4 sách nếu chưa có căn cứ nguồn. La bàn là tiện ích cảm biến.

## Còn thiếu
- Sách Coi Số: mục 12 Phép đo tay đoán số (trang in 17–47, theo mục lục trang 52) chưa triển khai, không được bỏ qua.
- Sách Coi Bói: đủ lời giải/lời đoán và phân hạng cho toàn bộ 125 quẻ; giữ thứ tự, tượng quẻ, ý thuận/nghịch, điều kiện, thời điểm/phương hướng khi sách có. 
- Sách Coi Tướng: thư viện hình dạng, tên gọi, các hình và lời mô tả cổ thư; hiện là atlas/chỉ mục. Không dùng hình ảnh người thật để tự động kết luận tính cách, sức khỏe hay vận mệnh.
- Sách Đoán Mộng: nhập từng tình huống mộng cùng lời đoán và nguồn trang, thay vì chỉ tìm 27 nhóm. 
- Chưa xác minh đầy đủ quyền phân phối bản scan/toàn văn trên repo public; lược giải có nguồn, PDF gốc vẫn tùy chọn đối chiếu. Không bắt buộc nhập PDF để đọc các mục đã lược giải.

Mã nguồn hiệu chỉnh chưa được build hay phát hành. Không tăng version đến khi chốt phạm vi dữ liệu và chạy test. Bản v1.0.0 đã cài chưa có các thay đổi này.
