# Bộ 10 cổ thư — đợt Đại Diệc 1: cân lượng

## Nguồn đã mở và đọc
- Lê Văn Nhân, Đại Diệc Toàn Bộ, bản PDF người dùng cung cấp, bài 7, trang in 14–21 (PDF 15–22). Bảng sửa lại ở PDF 5 được kiểm tra; không sửa các số cân lượng theo bảng thông dụng bên ngoài.
- Sách Coi Số, trang in 7–9 (PDF 9–11): đối chiếu lại toàn bộ trọng lượng 60 năm Can Chi, 12 tháng, 30 ngày, 12 giờ với ClassicEngine. Hai bảng tháng và ngày giống nhau; bảng năm và giờ có khác biệt.
- 50 lời tổng đoán từ 22 đến 71 chỉ của Đại Diệc được lược giải theo từng mục, giữ cả nội dung cát/hung và khác biệt với Sách Coi Số. Không phải nguyên văn bài thơ.

## Các số khác nhau
| Mục | Sách Coi Số (chỉ) | Đại Diệc (chỉ) |
|---|---:|---:|
| Kỷ Sửu | 8 | 7 |
| Quý Sửu | 5 | 7 |
| Ất Mão | 8 | 9 |
| Quý Hợi | 7 | 6 |
| Giờ Thìn | 9 | 6 |
| Giờ Tuất | 6 | 9 |

Năm được ánh xạ theo Can Chi thực tế: bảng Đại Diệc sắp theo Can Giáp/Bính/Mậu/Canh/Nhâm hoặc Ất/Đinh/Kỷ/Tân/Quý cho từng Chi, không dùng thứ tự cột vòng 60 năm của bảng cũ.
Ví dụ trong Đại Diệc trang 14: Bính Thân + tháng 6 + ngày 28 + giờ Sửu = 5+16+8+6=35 chỉ. Sách ghi 3 giờ rưỡi và gọi giờ Sửu; không tự đồng nhất với quy đổi giờ đồng hồ hiện nay. Có thể nhập trực tiếp Chi giờ. Màn hình sử dụng cùng Can Chi/chi giờ do người dùng chọn cho cả hai bảng, quy đổi dương lịch theo bộ lịch hiện có. Quy ước Lập Xuân được ghi là tùy chọn nhập liệu, không gán cho bài 7.
Sách Coi Số trang 8 ghi quy tắc tháng nhuận; bài 7 Đại Diệc không ghi. Đại Diệc từ chối luận cân lượng cho tháng nhuận, không mượn quy tắc của Sách Coi Số.
Mỗi phương pháp hiển thị bốn thành phần, tổng và lược giải riêng, kèm trang. Không lấy trung bình hay hợp nhất hai lời đoán. Không cần PDF để xem lời lược giải đã nhập.

## Kiểm tra
- Kiểm tra tĩnh mã nguồn đã commit: 60+12+30+12 trọng lượng, 50 lời lược giải, 259.200 tổ hợp đầu vào Đại Diệc. Tổng 21–71; 72 tổ hợp ở 21 chỉ không có lời đoán, giữ số và thông báo thiếu nguồn.
- Đã thêm JUnit kiểm tra ví dụ trang 14, sáu khác biệt, trang lời đoán và toàn bộ tổ hợp. Chưa chạy Android CI, chưa tăng version, chưa build hay phát hành.
- Lời luận 60 tuổi, mùa sinh, sao hạn, Kim Lâu/Hoang Ốc vẫn chưa nhập ở đợt này. Các chức năng khác còn phương pháp ngoài bộ 10 sách cần thay trước phát hành. Không coi đây là hoàn thành toàn bộ dữ liệu.
