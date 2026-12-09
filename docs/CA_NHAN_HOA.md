# Cá nhân hóa — v0.8.0

## Dữ liệu cá nhân
- 100 hồ sơ tối đa, tên, ngày sinh dương lịch trong 1976–2099, giờ/phút và giới tính theo phép tính cổ. Thêm/sửa/xóa có xác nhận xóa. Dùng chung cho cân xương, Tử vi/Bát tự, hướng nhà, tuổi làm nhà, đối chiếu hai tuổi. Phong thủy lấy năm âm lịch từ ngày sinh; không tự thay đổi quy ước từng bộ máy.
- 500 sự kiện tối đa (ngày dương, tên, ghi chú), lưu từ kết quả chọn ngày hoặc thêm thủ công, lọc sắp tới/tất cả. Mở chi tiết ngày để tính lại; không lưu ảnh chụp bộ lọc cũ.
- Nhắc lịch thông qua ACTION_INSERT của ứng dụng Lịch Android: người dùng xác nhận lưu và chọn nhắc trong Lịch. Sự kiện cả ngày, không yêu cầu quyền đọc/ghi lịch, không tự gửi thông báo hoặc đồng bộ lịch; sửa/xóa ở Huyền Cơ không đồng bộ với bản sao Lịch. Trường lead dành cho tương lai, hiện -1.
- 500 dấu trang PDF tối đa, theo sách và số trang. Không sao chép lời cổ thư thành văn bản. Các quẻ đã lưu từ v0.5.0 vẫn nằm trong lịch sử quẻ; hồ sơ cho phép lập lại lá số, chưa có kho lá số bất biến riêng.
- Tất cả nằm trong SharedPreferences riêng của ứng dụng, dùng cùng kho với nhật ký và lịch sử quẻ; không đưa dữ liệu cá nhân lên GitHub.

## Sao lưu
JSON schema 1, app ID vn.hungit.huyenco, gồm profiles/events/favorites/dream/oracle. Xuất/nhập bằng Android Storage Access Framework. Giới hạn nhập 16 MB, kiểm tra loại dữ liệu, số mục, ID trùng, ngày/giờ hồ sơ, trang PDF, số quẻ. Hiện số mục trước khi xác nhận. Khôi phục thay thế cả 5 nhóm bằng một lần commit, không trộn dữ liệu. Không sao lưu file PDF, khóa ký, cài đặt hệ thống. JSON không mã hóa, người dùng tự bảo quản. Dữ liệu cũ có thể bị mất nếu xác nhận khôi phục; nên xuất bản hiện tại trước.

## Widget
RemoteViews + AppWidgetProvider: ngày dương, ngày âm, can chi, hoàng/hắc đạo, sáu chi giờ hoàng đạo. Bấm để mở ứng dụng. Launcher hỗ trợ thì có nút ghim widget; nếu không, thêm từ menu màn hình chính. Android lên lịch cập nhật mỗi 30 phút theo yêu cầu, thực tế có thể trễ do giới hạn nền/pin; không bảo đảm đổi ngày đúng 00:00. Múi giờ UTC+7. Không dùng vị trí hay thông tin hồ sơ trên widget.
Nguồn API: https://developer.android.com/develop/ui/views/appwidgets/advanced ; https://developer.android.com/develop/ui/views/appwidgets/discoverability ; https://developer.android.com/guide/components/intents-common#Calendar .

## Kiểm thử cần thực hiện trước v1.0.0
1. Tạo hồ sơ A/B, sửa/xóa; chọn A trong cân xương và lá số, kiểm tra ngày/giờ và giới tính, chọn B từ màn hình cá nhân; đổi màn hình và quay lại.
2. Chọn hồ sơ trong phong thủy, kiểm tra năm âm với ngày trước Tết.
3. Lưu ngày từ bộ lọc hai lần (không trùng tên/ngày); tạo/sửa/xóa sự kiện, mở lại ngày, mở lịch thiết bị; xác nhận ngày cả ngày và lời nhắc trong lịch, kiểm tra khi không có ứng dụng Lịch.
4. Lưu/bỏ dấu trang trên từng sách, chuyển trang, khôi phục dấu trang khi chưa nhập PDF.
5. Xuất JSON, tạo thêm dữ liệu, nhập và hủy xác nhận (không thay đổi); nhập và xác nhận (thay đúng 5 nhóm). Từ chối tệp sai schema, ngày hồ sơ sai, ID trùng, trang sai, quá giới hạn. Kiểm tra nhật ký/lịch sử từ v0.5 không mất khi nâng cấp.
6. Ghim widget và thêm thủ công trên Android 8–15, đổi kích thước, thử nửa đêm UTC+7, mở app từ widget và kiểm tra khi không có mạng.
7. Kiểm tra giao diện 5 tab trên màn hình nhỏ. Theme sáng/tối và bố cục thương mại dành cho v0.9.0.

Chưa chạy Android CI, chưa thử trên thiết bị. Không build APK theo yêu cầu.
