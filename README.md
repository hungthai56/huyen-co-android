# Huyền Cơ Android
Ứng dụng tra cứu huyền học cổ truyền Việt Nam. Kotlin + Jetpack Compose; dữ liệu tính toán tách khỏi lời giải.
## v0.1.0 — nền tảng thử nghiệm
- Cân xương: bảng 60 năm, 12 tháng, 30 ngày, 12 giờ chép đối chiếu Sách Coi Số trang in 7–9; nhập can chi và ngày âm lịch trực tiếp. Một số trích đoạn nguyên văn, các mục chưa nhập được thông báo rõ.
- Ngũ sắc: mô phỏng gieo ba lượt, hiển thị tổ hợp màu; chưa nhập đủ lời giải 125 quẻ.
- Thư viện: danh mục bốn nguồn, không sao chép toàn bộ bản scan lên repo.
- Kiểm tra bản cập nhật GitHub Releases; tải APK và mở trình cài đặt Android.
- Các chức năng xem ngày, tướng, giải mộng đầy đủ sẽ cần dữ liệu đã kiểm chứng; không hiển thị tính năng giả.
## Build
Actions → Android CI → Artifacts (APK debug dùng thử). Chỉ phát hành APK release khi đã cài đặt khóa ký ổn định.
## Ký APK một lần
Tạo keystore trên máy tin cậy bằng keytool (JDK 17):
`keytool -genkeypair -v -keystore huyen-co-release.jks -alias huyenco -keyalg RSA -keysize 2048 -validity 10000`
Giữ bản sao khóa và mật khẩu riêng. Trong Settings → Secrets and variables → Actions, tạo 4 repository secrets:
- ANDROID_KEYSTORE_BASE64: nội dung keystore mã hóa Base64 (PowerShell: [Convert]::ToBase64String([IO.File]::ReadAllBytes((Resolve-Path 'huyen-co-release.jks'))))
- ANDROID_STORE_PASSWORD
- ANDROID_KEY_ALIAS (huyenco)
- ANDROID_KEY_PASSWORD
Không gửi khóa hoặc mật khẩu trong chat hoặc commit. Chạy workflow thủ công sau khi cấu hình.
Mỗi lần nâng cấp tăng APP_VERSION_CODE và APP_VERSION_NAME trong gradle.properties. Workflow dùng GITHUB_TOKEN contents:write, phát hành APK ký cố định vào Releases, không cần PAT. APK debug chỉ để thử nghiệm, không cập nhật đè sang release nếu khác chữ ký; nên cài release lần đầu.
