package vn.hungit.huyenco

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Development inventory, not a divination engine. No external reader or unfinished feature links. */
internal object ClassicalCoverage {
    data class Source(val name:String,val available:String,val pending:List<String>)
    val sources get()=listOf(
        Source("Sách Coi Số","Can Chi, lịch và 50 lời cân lượng chi tiết",listOf("Phép đo tay đoán số (tr. in 17–47)","Đã đối chiếu lời tổng đoán; tiếp tục xác minh quy ước giao tiết và cách chia nửa tháng nhuận")),
        Source("Sách Coi Tướng","Mới có dữ liệu chỉ mục; chưa mở chức năng luận tướng",listOf("Bộ vị, ngũ nhạc, tam đình, 12 cung và các hình tướng","Mắt, mũi, tai, miệng, lông mày và từng hình dạng","Nốt ruồi theo vị trí; 72 mục vân bàn tay và vân lưng tay","Hình minh họa và mô tả đúng sách, không nhận diện hoặc phán đoán người thật bằng ảnh")),
        Source("Sách Đoán Mộng","${DreamReadings.entries.size} tình huống thuộc ${DreamReadings.coveredGroups.size}/27 nhóm; nhật ký, lời dặn tr. 148–149",listOf("Nhập nhóm 22–27 theo từng tình huống, giữ điều kiện và lời đoán","Đối chiếu các phần Khảo về Nghĩa Mộng và Khảo về điềm Mộng còn lại")),
        Source("Sách Coi Bói","${OracleReadings.count}/125 quẻ có lời luận nội bộ; có bảng quan hệ Can Chi",listOf("Rà soát các quẻ đã nhập theo bản in, đặc biệt những chỗ bất nhất","Đối chiếu phép gieo cổ; các bảng hợp, xung, hại, hình chưa đủ căn cứ và ngoại lệ")),
        Source("Đại Diệc Toàn Bộ","50 lời cân lượng chi tiết, 60 tuổi, mùa sanh, sao hạn và một phần Trực",listOf("Mở rộng lời luận từng tuổi, các đoạn riêng nam/nữ, điều kiện và lời khuyên","Đối chiếu đầy đủ 12 Trực, phép đếm đòn tay và các phần chưa nhập","Rà soát đủ ý lời sao, hạn và nghi thức; không trộn dị bản")),
        Source("Tam Ngươn Đại Lược","Bảng tháng cưới và một phần bảng ngày cưới/dựng nhà",listOf("Ngày bất tương, hung niên, các điều kỵ và ngoại lệ; giải câu viết tắt chưa rõ","Xác minh các phép chọn ngày còn thiếu theo từng việc, tháng nhuận")),
        Source("Tam Ngươn Tiểu Lược","Bát môn xuất hành, bảng tuổi sao hạn, tuổi cất nhà, Tam Tai",listOf("Rà soát toàn bộ các bài còn lại, điều kiện, lời luận tháng và nghi thức","Mở rộng phép chọn ngày và phương hướng chỉ khi có bảng nguồn")),
        Source("Tiên Thiên Diệc Số","Chưa có bộ luận Dịch đầy đủ trong ứng dụng",listOf("Đối chiếu từng quẻ, thứ tự, hào, lời giải, cách lập quẻ và điều kiện biến quẻ","Không dùng lời luận Kinh Dịch từ nguồn khác thay thế")),
        Source("Đại Độn Toán Số","Khoan Ốc và một phần vị trí Kim Lâu",listOf("Xác minh cách đếm Kim Lâu cho các tuổi còn thiếu, ngoại lệ và câu mâu thuẫn","Đối chiếu các phép toán số, bộ quẻ/xăm nếu có trong sách; nhập đủ lời giải trước khi mở chức năng")),
        Source("Tam Ngươn Đồ Hình","180 năm cung sanh/cung phi, bảng hướng nhà và 12 Trực",listOf("Rà soát các đồ hình, phạm vi năm sinh, điều kiện và lời luận riêng","Kiểm chứng nạp âm và các phép phối hợp còn thiếu trước khi kích hoạt"))
    )
    val unavailable=listOf(
        "Tử vi Đẩu Số" to "Chưa đủ quy tắc lập lá số, an sao và luận hạn từ bộ sách.",
        "Bát tự / Tứ trụ" to "Chưa đủ căn cứ luận trụ, nhật chủ, tàng can và vận.",
        "Nhân tướng, vân tay, nốt ruồi" to "Chưa có lời luận chi tiết cho từng hình tướng.",
        "Giải mộng nhóm 22–27" to "Hai mươi mốt nhóm đầu đã có mục tra cứu; các nhóm còn lại chưa nhập lời luận.",
        "Nhập trạch, khai trương, nhận xe, ký hợp đồng" to "Chưa có đủ phép chọn ngày riêng từ tài liệu.",
        "Ngày tốt tổng quát, giờ hoàng đạo" to "Chưa kiểm chứng đầy đủ bảng và ngoại lệ; không hiển thị suy đoán.",
        "Nạp âm và thước Lỗ Ban" to "Chưa đối chiếu được toàn bộ dữ liệu và phép tính trong bộ tài liệu.",
        "Kinh Dịch và Đại Độn / quẻ xăm" to "Chưa tích hợp lời luận hoàn chỉnh, cần xác định đúng phép và nguồn từng quẻ."
    )
}
@Composable internal fun UnavailableFeature(title:String){
    Panel{
        Text(title,color=Gold,fontSize=20.sp)
        Text("Chức năng chưa có. Chưa nhập đủ nội dung từ cổ thư để đưa ra kết quả.",color=Muted)
    }
}
@Composable internal fun CoverageScreen(go:(String)->Unit){
    Header("Nội dung & tiến độ","Chỉ mở các chức năng có dữ liệu nội bộ")
    var tab by rememberSaveable{mutableIntStateOf(0)}
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
        FilterChip(tab==0,{tab=0},{Text("Đã có")})
        FilterChip(tab==1,{tab=1},{Text("Chưa có")})
        FilterChip(tab==2,{tab=2},{Text("10 tài liệu")})
    }
    when(tab){
        0->{
            Panel{
                Text("Ngũ sắc chiêm vận",color=Gold,fontSize=20.sp)
                Text("${OracleReadings.count}/125 quẻ có lời luận · không cần mở tài liệu ngoài")
                LinearProgressIndicator(progress={OracleReadings.count/125f},modifier=Modifier.fillMaxWidth())
                OutlinedButton(onClick={go("cast")},modifier=Modifier.fillMaxWidth()){Text("Tra quẻ")}
            }
            listOf("dream","weight","index","classicaldestiny","auspicious:WEDDING","auspicious:GROUND","auspicious:TRAVEL","fengshui:HOUSE","fengshui:AGE","fengshui:PAIR").mapNotNull{FeatureCatalog.find(it)}.forEach{f->
                Panel{
                    Text(f.title,color=Gold,fontSize=18.sp)
                    Text(f.subtitle,color=Muted)
                    TextButton(onClick={go(f.route)}){Text("Mở chức năng")}
                }
            }
            Text("Có dữ liệu không đồng nghĩa đã số hóa toàn văn hoặc xác minh mọi ngoại lệ.",color=Muted,fontSize=12.sp)
        }
        1->{
            if(OracleReadings.count<125)Panel{
                Text("Ngũ sắc: ${125-OracleReadings.count} quẻ chưa có lời luận",color=Gold,fontSize=18.sp)
                Text("Danh mục chỉ trả số quẻ và thông báo chưa có nội dung nếu thiếu dữ liệu.")
            }
            ClassicalCoverage.unavailable.forEach{(title,why)->Panel{
                Text(title,color=Gold,fontSize=18.sp)
                Text("Chức năng chưa có",color=Muted,fontSize=12.sp)
                Text(why)
            }}
        }
        2->ClassicalCoverage.sources.forEachIndexed{i,source->
            DetailDisclosure("${i+1}. ${source.name}"){
                Text(source.available,color=Gold)
                Text("Nội dung cần hoàn thiện",color=Muted)
                source.pending.forEach{Text("• "+it)}
            }
        }
    }
    Text("Mọi lời luận mới cần đối chiếu tài liệu gốc, giữ đầy đủ ý, điều kiện, ngoại lệ và nguồn trang. Không bổ sung lời đoán hoặc cách hóa giải khi chưa có căn cứ.",color=Muted,fontSize=12.sp)
}
