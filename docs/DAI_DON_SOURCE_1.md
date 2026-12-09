# Bộ 10 cổ thư — Đại Độn 1: Kim Lâu, Khoan Ốc và nội dung giải hạn chi tiết

## Nguồn đã mở
- Đại Độn Toán Số của Lê Văn Nhân, trang in 131–132 (PDF 132–133): hai bài bàn tay Kim Lâu và Khoan Ốc.
- Tam Ngươn Tiểu Lược, bài 26–28, trang in 48–49 (PDF 49–50): cúng sao/hạn, Tam Tai và tháng thuận/kỵ. Trang 49 bị đóng dấu đỏ; đã phóng to đối chiếu trước khi nhập.

## Tuổi cất nhà
DaiDonHouseAge.kt và ClassicalConstructionScreens.kt thêm một phép tra độc lập với Tam Ngươn Tiểu Lược bài 21, không cộng điểm hoặc trộn hai phép.
- Kim Lâu: nhập 20 tuổi có vị trí rõ trong hình hoặc ví dụ. Các mốc 10 Khôn, 20 Đoài, 30 Càn, 40 Khảm, 50 cung trung, 60 Cấn, 70 Chấn, 80 Tốn, 90 Ly. Nhứt Kim Lâu Thân tại Khôn, nhì Thê tại Càn, tam Tử tại Cấn, tứ Lục Súc tại Tốn. Bốn cung Khảm, Chấn, Ly, Đoài được sách ghi tốt. Các tuổi 19,28,37,46,56 theo câu ví dụ tại Đoài; 25,35,45,55,65,75 vào cung trung. Câu đếm các tuổi lẻ ở trang 131 chưa nhất quán; không áp dụng công thức chia 9 hoặc suy đoán vị trí cho các tuổi còn lại.
- Khoan Ốc: tái lập cách đếm từ hình sáu cung và lời dặn đại tiểu số liên tiếp thuận hành trang 132: bắt đầu theo hàng chục, tính tiếp hàng đơn vị, đi thuận sáu vị trí. Giới hạn 10–99 tuổi là phạm vi triển khai, không phải giới hạn in trong sách. Giữ tên Nhứt kiết, Nhì nghi, Tam địa sát, Tứ tấn tài, Ngũ thọ tử, Lục khoan ốc; ba tốt, ba xấu. Đối chiếu ví dụ 19,28,37,46 -> Tứ tấn tài; 45 -> Tam địa sát; 65 -> Ngũ thọ tử; 75 -> Lục khoan ốc. Tuổi 50 có ngoại lệ cung trung, sách nói cất được dù Ngũ thọ tử. Tuổi 56 mâu thuẫn: tr.131 ghi Tứ tấn tài, phép đếm theo hình tr.132 cho Ngũ thọ tử; hiển thị cả hai, không phán quyết.
- Tam Tai: hiển thị năm đầu/giữa/cuối, lời luận bài 27, tên thần và ngày ghi cho 12 chi năm, mô tả lễ và điều kiêng. Không gán năm giữa luôn nặng nhất. Nghi thức là ghi chép lịch sử, không khuyến khích bỏ đồ ngoài đường hay gây cản trở giao thông, không bảo đảm giải hạn.

## Sao hạn
TamNguonRitualDetails.kt thêm đầy đủ chín dòng bài 26 (ngày, số đèn, hướng, màu giấy, hai đèn cúng hạn), mô tả cách cúng chung: có thể không dùng bài vị, lễ sao và lễ hạn đặt riêng, lễ vật, lời vái và số chục tuổi. Giữ riêng dữ liệu Đại Diệc và Tam Ngươn. Thêm chín lời luận tháng theo bài 28, kể cả Vân Hớn kỵ tháng Hai và Tám khác Đại Diệc, Thái Âm kỵ tháng Chín và Mười Một, Thái Dương sách ghi không cúng cũng được. Không tự chọn dị bản. Hiển thị trong phần chi tiết và nghi thức tự nguyện, không đòi tải PDF.

## Tiêu chuẩn nội dung từ đợt này
Không rút gọn đến mất điều kiện, câu phủ định, phân loại, thứ tự, ngoại lệ, lời dặn, nghi thức hay khác biệt giữa các bản. Ưu tiên bản diễn giải đầy đủ ý theo từng đoạn, ghi bài/trang. Kết quả chính đọc trực tiếp, phần chi tiết dài có thể mở rộng trong app; không bắt buộc PDF. Không bịa cách giải hạn khi sách không ghi. Chưa xác minh quyền phân phối toàn văn/bản scan trên repository công khai; sử dụng diễn giải có nguồn, không đăng toàn bộ sách.
Các lược giải đã nhập ở các đợt trước (60 tuổi, 100 mức cân lượng, chín sao/tám hạn, ba quẻ ngũ sắc...) còn cần rà soát lại để bổ sung các ý đã bị lược, nhất là các đoạn riêng nam/nữ và điều kiện. Đợt này chỉ mở rộng các phần nêu trên, chưa hoàn thiện tất cả lời luận.

## Kiểm tra
Kiểm tra tĩnh mã đã commit: 20 tuổi Kim Lâu có căn cứ trực tiếp; 90 tuổi trong phạm vi phép đếm Khoan Ốc, các ví dụ nhất quán trừ tuổi 56 đã đánh dấu; 9 dòng nghi thức riêng, liên kết màn hình đúng. Thêm DaiDonHouseAgeTest nhưng chưa chạy JUnit/Android CI, chưa kiểm thử thiết bị, chưa tăng version hoặc phát hành APK.
Tiếp theo: tiếp tục giải các câu đếm chưa rõ trong Đại Độn/Tam Ngươn, số hóa bộ quẻ và bổ sung chi tiết đầy đủ ý cho lời luận cũ.
