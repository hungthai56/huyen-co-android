# Huyền Cơ Android
Ứng dụng tra cứu huyền học cổ truyền Việt Nam. Kotlin + Jetpack Compose; dữ liệu tính toán tách khỏi lời giải.

## Bản thử 1.0.2 — Ngũ sắc và cân lượng
- 125/125 quẻ, 100 lời cân lượng có phần phân tích chi tiết theo hai sách; không cần PDF.
- [Nguồn và phạm vi cập nhật](docs/NGU_SAC_WEIGHT_SOURCE_6.md). Build thử theo yêu cầu, kiểm tra kết quả CI riêng.

## Đợt tinh gọn ngoại tuyến
- Không tự động build khi push; chỉ chạy Android CI khi chủ dự án chủ động yêu cầu. Giữ nguyên phiên bản, chữ ký và updater.
- Bỏ trình đọc/nhập PDF, nút mở nguồn bên ngoài, widget và chuyển sự kiện sang lịch Android. Chỉ tra cứu nội dung đã số hóa trực tiếp; phần chưa đủ nguồn đưa vào mục Nội dung & tiến độ.
- Giữ hồ sơ, nhật ký, lịch sử quẻ và sao lưu. 125/125 quẻ có lời luận; cần rà soát lại những bản ghi cũ. Không tự đặt lời đoán thay thế.
- [Lộ trình 10 tài liệu và quy định triển khai](docs/OFFLINE_SOURCE_ROADMAP.md). Chưa chạy CI hoặc kiểm thử thiết bị.

Các mục phiên bản bên dưới là lịch sử phát triển, không mô tả toàn bộ chức năng hiện tại.

## v1.0.0 — Release candidate (kiểm thử trước phát hành)
- Chốt mã nguồn 29 đường dẫn và toàn bộ module đã triển khai. Chưa xác nhận APK chạy thực tế.
- Khi tăng phiên bản trên main, tự động kiểm thử, build, ký và phát hành APK nếu đã có đủ bốn signing secrets. Nếu thiếu, chỉ tạo APK debug và cảnh báo; không công bố APK chưa ký.
- Kiểm tra package, versionCode, versionName, chữ ký APK cập nhật và chữ ký bản phát hành trước. Đính kèm SHA256 khi phát hành.
- [Quy trình phát hành và checklist thiết bị](docs/RELEASE_1_0.md).
## v0.9.0 — Giao diện thương mại (mã nguồn, chưa build)
- Trang chủ dashboard gọn, sáu lối tắt, ngày âm dương và sự kiện sắp tới; 29 đường dẫn chức năng được phân nhóm, tìm tiếng Việt bỏ dấu và chỉ mục cổ thư.
- Điều hướng 5 tab, mở thẳng chức năng con, icon Canvas thống nhất, hoạt ảnh nhẹ, ghi chú phương pháp thu gọn.
- Huyền ngọc tối, Giấy ngà sáng và Theo thiết bị, lưu lựa chọn. Không đổi thuật toán, dữ liệu hoặc package ID.
- [docs/GIAO_DIEN_THUONG_MAI.md](docs/GIAO_DIEN_THUONG_MAI.md): checklist QA. Đã rà tĩnh 29 route; chưa chạy test, chưa build APK, chưa đo hiệu năng hay kiểm thử giao diện thực tế.
## v0.8.0 — Cá nhân hóa (mã nguồn, chưa build)
- Hồ sơ ngày giờ sinh dùng chung cho cân xương, lá số và phong thủy; lưu/sửa/xóa sự kiện, lưu ngày từ kết quả chọn ngày.
- Đánh dấu trang cổ thư, widget lịch âm/can chi/giờ hoàng đạo, ghim qua launcher nếu hỗ trợ.
- Nhắc sự kiện thông qua lịch Android (người dùng xác nhận và đặt thông báo), không phải báo thức riêng.
- Xuất/khôi phục JSON 5 nhóm dữ liệu cục bộ, có kiểm tra và xác nhận thay thế; không gồm PDF, không mã hóa.
- [docs/CA_NHAN_HOA.md](docs/CA_NHAN_HOA.md): phạm vi và checklist kiểm thử. Theme sáng/tối dành cho v0.9.0; chưa thử thiết bị, chưa build APK.
## v0.7.0 — Tử vi & Bát tự (mã nguồn, chưa build)
- Tử Vi Đẩu Số: 12 cung tương tác, Mệnh/Thân, ngũ hành cục, 14 chính tinh, 9 phụ tinh, Tứ Hóa theo dị bản đã ghi, đại hạn và tam hợp/xung chiếu.
- Tứ trụ Bát tự: năm/tháng theo tiết khí, ngày/giờ, nhật chủ, tàng can, thập thần, nạp âm, đếm ngũ hành bề mặt, 10 đại vận và tra lưu niên.
- Tùy chọn tháng nhuận và giờ Tý đầu; dùng múi giờ UTC+7, lịch thiên văn gần đúng. Chưa luận toàn diện cách cục, dụng thần, vận hạn.
- [docs/TU_VI_BAT_TU.md](docs/TU_VI_BAT_TU.md): nguồn bổ sung và quy ước. Đã kiểm tĩnh bảng an Tử Vi 150/150; chưa chạy Android CI hay build APK.
## v0.6.0 — Phong thủy & Hợp tuổi (mã nguồn, chưa build)
- Sáu màn hình: hướng nhà Bát trạch, la bàn Bắc từ/có nhập góc, ba thước Lỗ Ban, tuổi làm nhà, đối chiếu tuổi và tra nạp âm.
- 60 hoa giáp/30 nạp âm; cung phi 1900–2099 theo năm âm lịch; tám hướng và tám du niên; can chi và ngũ hành, không chấm điểm hợp tuổi.
- Kim Lâu, Hoang Ốc, Tam Tai và tra 12 năm; Lỗ Ban tính chính xác cung lớn bằng BigDecimal, 52,2/42,9/38,8 cm.
- Cảm biến Android cần kiểm tra thực tế, không dùng GPS hay xác định Bắc thực.
- [docs/PHONG_THUY.md](docs/PHONG_THUY.md): tách quy tắc nguyên bản và nguồn bổ sung, ghi dị bản. Chưa chạy test và chưa build APK.
## v0.5.0 — Ngũ sắc chiêm vận và Giải mộng (mã nguồn, chưa build)
- Gieo ngũ sắc mô phỏng hoặc nhập tay, xác định đủ 125 quẻ theo thứ tự mục lục cổ thư, tìm theo số/tổ hợp màu, mở thơ, lời giải và lời đoán trong PDF gốc.
- Lịch sử quẻ lưu theo yêu cầu; 27 nhóm giấc mộng, tìm theo từ khóa/câu kể, nhật ký thêm/sửa/xóa, gợi ý nhóm liên quan.
- Dữ liệu riêng trên thiết bị, không tải lên server; không mã hóa riêng và chưa có sao lưu. Chưa nhập đầy đủ văn bản luận đoán hoặc phân hạng.
- Đối chiếu trang và dị bản in: [docs/NGU_SAC_GIAI_MONG.md](docs/NGU_SAC_GIAI_MONG.md). Bộ test mới chưa chạy, APK tiếp tục hoãn.
## v0.4.0 — Nhân tướng học (mã nguồn, chưa build)
- Atlas tương tác 13 bộ vị, 12 cung, Ngũ nhạc, Tam đình; chạm vào điểm hoặc chọn danh sách để tra vị trí và mở trang sách gốc.
- Chỉ mục nốt ruồi theo 10 vùng; hình bàn tay minh họa, 72 mục vân theo số và trang in; tìm kiếm tiếng Việt bỏ dấu.
- Danh mục chủ đề chọn lọc theo nhóm khuôn mặt, bàn tay, hình thể, cương yếu. Có liên kết đến bản scan Sách Coi Tướng đã nhập cục bộ.
- Giữ nguyên bản gốc, không đánh giá người thật qua ảnh. Không gán các đường chỉ tay hiện đại cho 72 vân của sách.
- Nguồn và phạm vi đối chiếu: [docs/NHAN_TUONG.md](docs/NHAN_TUONG.md). Chưa chép toàn văn và chưa chạy bộ kiểm thử mới. APK tiếp tục hoãn.
## v0.3.0 — Vạn sự cát hung (mã nguồn, chưa build)
- Chọn ngày theo 8 nhóm việc: cưới hỏi, động thổ, nhập trạch, khai trương, xuất hành, nhận xe, ký kết và việc khác.
- Lọc ngày trong tháng hoặc xem một ngày; đối chiếu tối đa hai tuổi can chi, lục xung, tùy chọn cuối tuần, hoàng đạo, ngày kỵ.
- Tra 12 thần, 12 trực, 12 giờ, Tam nương, Nguyệt kỵ, Dương Công kỵ nhật; hiển thị từng điều thuận, kỵ và trung tính.
- Quy tắc bổ sung và dị bản được ghi trong [docs/CHON_NGAY.md](docs/CHON_NGAY.md); không gán cho cổ thư. Bộ lọc chưa thay thế phép chọn ngày đầy đủ.
- Tích hợp vào trang chủ và lịch. Đã viết test, chưa chạy. Không build APK theo push.
## v0.2.0 — Cổ thư số hóa (đang phát triển, chưa build)
- Lịch Việt UTC+7, chuyển đổi âm ↔ dương, tháng nhuận, lịch tháng, can chi ngày/tháng/năm và tiết khí gần đúng.
- Phạm vi ngày dương 1976–2099; phép tính thiên văn gần đúng dựa trên công thức Meeus và quy tắc âm lịch Hồ Ngọc Đức (https://lyso.vn/co-ban/thuat-toan-tinh-am-lich-ho-ngoc-duc-t2093/). Nguồn tính lịch bổ sung độc lập, không gán cho cổ thư. Cần đối chiếu ngày sóc sát nửa đêm/giao tiết; không dùng để quyết định giờ chính xác tuyệt đối.
- Cân xương nhập ngày giờ dương lịch tự đổi sang âm; cho chọn năm theo Lập Xuân (Sách Coi Số, trang 3–5) hoặc năm âm lịch. Tháng/ngày cân xương vẫn dùng ngày âm, không lấy tháng tiết lệnh; hỗ trợ nhập tay để giữ quy ước gốc. Giờ Tý 23:00–00:59, không tự đổi ngày ở 23:00.
- Đối chiếu bảng 60 năm, 12 tháng, 30 ngày, 12 giờ. Trường hợp tổng 21 chỉ có thể sinh từ bảng, không có mục lời đoán tương ứng trong sách: hiển thị đúng tổng, không tự đặt lời.
- Chỉ mục đầy đủ 50 lời tổng đoán (2 lượng 2 chỉ đến 7 lượng 1 chỉ), trang in 9–17 (PDF 11–19). Mở đúng trang scan. Chưa phải 50 mục chép toàn văn dạng văn bản.
- Trình đọc PDF gốc cục bộ cho 4 sách. Người dùng chọn đúng PDF một lần, kiểm tra số trang và bìa; app lưu bản sao riêng, không tải lên server. Không đưa toàn văn lên repo public khi quyền sử dụng chưa xác minh.
- Tra cứu can chi, con giáp, âm dương, hành can/chi, sinh khắc; chưa phải nạp âm, chưa lập lá số Bát tự.
- Thêm bộ kiểm thử lịch, tháng nhuận, can chi và chỉ mục; chưa chạy Android CI cho bản mới.
- Tạm dừng build theo push. Chỉ chạy Android CI bằng workflow_dispatch khi chủ dự án yêu cầu. Không chạy công cụ thiết lập ký cho đến khi hoàn thành lộ trình.
## v0.1.0 — nền tảng thử nghiệm
- Cân xương: bảng 60 năm, 12 tháng, 30 ngày, 12 giờ chép đối chiếu Sách Coi Số trang in 7–9; nhập can chi và ngày âm lịch trực tiếp. Một số trích đoạn nguyên văn, các mục chưa nhập được thông báo rõ.
- Ngũ sắc: mô phỏng gieo ba lượt, hiển thị tổ hợp màu; chưa nhập đủ lời giải 125 quẻ.
- Thư viện: danh mục bốn nguồn, không sao chép toàn bộ bản scan lên repo.
- Kiểm tra bản cập nhật GitHub Releases; tải APK và mở trình cài đặt Android.
- Các chức năng xem ngày, tướng, giải mộng đầy đủ sẽ cần dữ liệu đã kiểm chứng; không hiển thị tính năng giả.
## Build (chỉ khi đã chốt phát triển)
Khi cập nhật gradle.properties trên main, workflow tự kiểm thử và phát hành nếu đủ cấu hình khóa ký. Có thể chạy thủ công Actions → Android CI → Run workflow → publish=false để chỉ kiểm thử, hoặc publish=true để phát hành. APK debug chỉ dùng thử.
## Thiết lập phát hành lần đầu trên Windows (khuyến nghị)

Sau khi CI build debug thành công, dùng [công cụ Setup-AndroidSigning.ps1](tools/Setup-AndroidSigning.ps1). Công cụ kiểm tra đúng tài khoản hungthai56, cài GitHub CLI/JDK nếu thiếu và được đồng ý, tạo hoặc tái sử dụng khóa ký cục bộ, lưu 4 GitHub Actions Secrets qua GitHub CLI rồi kích hoạt Android CI. Không thay khóa nếu đã có release. Không cần PAT.

Mở Windows PowerShell bình thường, tải công cụ từ commit cố định rồi chạy:

```powershell
$script = Join-Path $env:TEMP 'Setup-AndroidSigning.ps1'
Invoke-WebRequest -UseBasicParsing 'https://raw.githubusercontent.com/hungthai56/huyen-co-android/7591808bf035417952303cad3aff974c176f6bc7/tools/Setup-AndroidSigning.ps1' -OutFile $script
powershell.exe -NoProfile -ExecutionPolicy Bypass -File $script
```

Đăng nhập GitHub trong trình duyệt nếu được yêu cầu. Tạo mật khẩu ký ngẫu nhiên tối thiểu 16 ký tự chữ/số và lưu ở trình quản lý mật khẩu. Bản sao khóa tại `%LOCALAPPDATA%\HuyenCo\Signing\huyen-co-release.jks` cần sao lưu an toàn. Không gửi khóa, mật khẩu hoặc mã xác thực cho người khác. Nếu công cụ báo đã có release hoặc thiếu khóa gốc, không tạo khóa thay thế.

Khi workflow ký và phát hành thành công, tải APK lần đầu tại https://github.com/hungthai56/huyen-co-android/releases/latest. Không cài bản debug nếu muốn cập nhật lên bản release mà không phải gỡ app.

## Ký APK thủ công (phương án dự phòng)
Tạo keystore trên máy tin cậy bằng keytool (JDK 17):
`keytool -genkeypair -v -keystore huyen-co-release.jks -alias huyenco -keyalg RSA -keysize 2048 -validity 10000`
Giữ bản sao khóa và mật khẩu riêng. Trong Settings → Secrets and variables → Actions, tạo 4 repository secrets:
- ANDROID_KEYSTORE_BASE64: nội dung keystore mã hóa Base64 (PowerShell: [Convert]::ToBase64String([IO.File]::ReadAllBytes((Resolve-Path 'huyen-co-release.jks'))))
- ANDROID_STORE_PASSWORD
- ANDROID_KEY_ALIAS (huyenco)
- ANDROID_KEY_PASSWORD
Không gửi khóa hoặc mật khẩu trong chat hoặc commit. Chạy workflow thủ công với publish=true sau khi cấu hình.
Mỗi lần nâng cấp tăng APP_VERSION_CODE và APP_VERSION_NAME trong gradle.properties. Workflow dùng GITHUB_TOKEN contents:write, phát hành APK ký cố định vào Releases, không cần PAT. APK debug chỉ để thử nghiệm, không cập nhật đè sang release nếu khác chữ ký; nên cài release lần đầu.

## Hiệu chỉnh theo bộ 10 cổ thư (chưa phát hành)
- [Đợt Tam Ngươn 2](docs/TAM_NGUON_SOURCE_2.md): tra 180 năm in trong Tam Ngươn Đồ Hình (1864–2043), 8 cung biến/điều kỵ cưới gả và đủ 60 ngày xuất hành Bát-môn Tiểu-độn. Kết quả văn bản trực tiếp, nguồn trang rõ ràng. Chưa chạy Android CI và chưa phát hành.
- [Đợt Đại Diệc 1](docs/DAI_DIEC_SOURCE_1.md): hai phép cân lượng độc lập, 50 lời lược giải mới, đối chiếu 6 trọng lượng khác nhau; không bắt tải PDF để xem kết quả. Chưa build hay phát hành.
- [Đợt Đại Diệc 2](docs/DAI_DIEC_SOURCE_2.md): bốn mùa sanh, 9 sao, 8 hạn và 6/60 lời luận tuổi; tạm khóa lá số chưa đủ nguồn. Chưa build hoặc phát hành.
- [Đợt Đại Diệc 3](docs/DAI_DIEC_SOURCE_3.md): 15/60 tuổi, lời khuyên riêng 9 sao/2 hạn/4 tuổi, nghi thức dân gian tự nguyện. Chưa build hoặc phát hành.
- [Đợt Đại Diệc 4](docs/DAI_DIEC_SOURCE_4.md): 28/60 tuổi, 12 tuổi có lời khuyên riêng; đối chiếu bài 11 trang in 35–42. Chưa build hoặc phát hành.
- [Đợt Đại Diệc 5](docs/DAI_DIEC_SOURCE_5.md): 42/60 tuổi, 21 tuổi có lời khuyên riêng; đối chiếu bài 11 trang in 42–50. Chưa build hoặc phát hành.
- [Đợt Đại Diệc 6](docs/DAI_DIEC_SOURCE_6.md): hoàn thành 60/60 lời lược giải tuổi Can Chi, 34 tuổi có lời khuyên riêng; đối chiếu bài 11 trang in 51–61. Chưa build hoặc phát hành.
- [Đợt Đại Diệc 7 / Tam Ngươn](docs/DAI_DIEC_SOURCE_7.md): tự tra sao hạn theo bảng, tuổi cất nhà, Tam Tai, 12 Trực sanh khắc; giữ riêng dị bản. Chưa build hoặc phát hành.
- [Đợt Đại Độn 1](docs/DAI_DON_SOURCE_1.md): Kim Lâu/Khoan Ốc theo sách, ngoại lệ và mâu thuẫn tuổi 56, bổ sung chi tiết Tam Tai và chín sao theo Tam Ngươn; tiêu chuẩn diễn giải đầy đủ ý. Chưa build hoặc phát hành.
- [Đợt Ngũ sắc 1](docs/NGU_SAC_SOURCE_1.md): 16/125 lời luận chi tiết theo Sách Coi Bói, mở trực tiếp cả từ lịch sử; không bịa kết quả khi chưa có dữ liệu. Chưa build hoặc phát hành.
- [Đợt Ngũ sắc 2](docs/NGU_SAC_SOURCE_2.md): 33/125 lời luận chi tiết; bổ sung quẻ 17–33, giữ nguyên điển tích và điều kiện, sửa nguồn trang quẻ 23. Chưa build hoặc phát hành.
- [Đợt Ngũ sắc 3](docs/NGU_SAC_SOURCE_3.md): 50/125 quẻ có diễn giải chi tiết, hoàn thành hai nhóm Hồng và Hoàng; giữ điều kiện, điển tích và lời khuyên theo nguồn. Chưa build hoặc phát hành.
- [Đợt Ngũ sắc 4](docs/NGU_SAC_SOURCE_4.md): 67/125 quẻ có diễn giải, thêm quẻ 51–67 nhóm Lam; ghi rõ bất nhất bản in ở quẻ 53, 64, 65. Chưa build hoặc phát hành.
- [Đợt Ngũ sắc 5](docs/NGU_SAC_SOURCE_5.md): 105/125 bản ghi, đối chiếu dữ liệu có sẵn, bổ sung 101–105, sửa trang 79/81, chuẩn bị bản thử 1.0.1.
- [Giải mộng 1](docs/DREAM_SOURCE_1.md): 122 tình huống nhóm 1–2, tra cứu nội bộ, nhật ký và lời dặn trang 148–149; còn 25 nhóm. Không build APK.
- [Giải mộng 2](docs/DREAM_SOURCE_2.md): thêm 145 tình huống nhóm 3–6, tổng 267 mục thuộc 6/27 nhóm; lọc nội bộ, không build APK.
- [Giải mộng 3](docs/DREAM_SOURCE_3.md): thêm 155 tình huống nhóm 7–10, tổng 422 mục thuộc 10/27 nhóm; chọn nhóm gọn và ưu tiên khớp chính xác. Không build APK.
- [Giải mộng 4](docs/DREAM_SOURCE_4.md): thêm 177 tình huống nhóm 11–16, tổng 599 mục thuộc 16/27 nhóm; còn 11 nhóm. Không build APK.
- [Giải mộng 5](docs/DREAM_SOURCE_5.md): thêm 158 mục nhóm 17–21, tổng 757 mục thuộc 21/27 nhóm; còn 6 nhóm. Không build APK.
