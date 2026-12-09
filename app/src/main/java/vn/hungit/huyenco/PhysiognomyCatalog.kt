package vn.hungit.huyenco

import java.text.Normalizer
import java.util.Locale

/** Index of the supplied 76-page scan. Printed page = PDF page + 50 (PDF 4–76). */
object PhysiognomyCatalog {
    enum class Group(val title:String){ FACE("Khuôn mặt"), HAND("Bàn tay"), BODY("Hình thể"), THEORY("Cương yếu") }
    data class Topic(val id:String,val title:String,val group:Group,val printedStart:Int,val printedEnd:Int=printedStart,val aliases:String=""){
        val pdfPage get()=printedStart-50
    }
    data class Point(val id:String,val title:String,val x:Float,val y:Float,val location:String,val printedPage:Int){
        val pdfPage get()=printedPage-50
    }
    enum class MapKind(val title:String){ REGIONS("13 bộ vị"), PALACES("12 cung"), MOUNTAINS("Ngũ nhạc"), DIVISIONS("Tam đình") }
    val topics=listOf(
        Topic("intro","Tựa",Group.THEORY,53,54,"tướng tâm hình"),
        Topic("regions","Hình tổng yếu 13 bộ vị",Group.FACE,54,56,"120 bộ vị"),
        Topic("stars","Ngũ tinh, Lục diệu, Ngũ nhạc, Tứ độc",Group.FACE,56,58,"năm tinh núi sông"),
        Topic("divisions","Lục phủ, Tam tài và Tam đình",Group.FACE,58,59,"thượng trung hạ"),
        Topic("study","Bốn Học đường và Tám Học đường",Group.FACE,59,60),
        Topic("elements","Năm hình",Group.THEORY,61,62,"kim mộc thủy hỏa thổ"),
        Topic("palaces","12 cung",Group.FACE,62,66,"mạng tài bạch huynh đệ điền trạch"),
        Topic("brows","Coi tướng lông mày",Group.FACE,66,68,"mày quỉ vàng mỏng hổ rồng"),
        Topic("eyes","Coi tướng mắt",Group.FACE,68,72,"mắt rồng khỉ voi sư tử trâu phượng"),
        Topic("nose","Coi tướng mũi",Group.FACE,72,74,"mũi rồng hồ dương trái mật treo"),
        Topic("mouth","Coi tướng miệng",Group.FACE,74,76,"miệng chữ tứ vòng cung"),
        Topic("philtrum","Coi tướng nhơn-trung",Group.FACE,76,77,"nhân trung"),
        Topic("lips","Coi tướng môi",Group.FACE,77,78),
        Topic("tongue","Coi tướng lưỡi",Group.FACE,78,79),
        Topic("teeth","Coi tướng răng",Group.FACE,79,80),
        Topic("ears","Coi tướng tai",Group.FACE,80,82),
        Topic("face","Coi tướng mặt",Group.FACE,82,83),
        Topic("moles","Coi tướng nốt ruồi",Group.FACE,83,85,"chí điểm ban nốt ban"),
        Topic("head","Coi tướng đầu",Group.BODY,85,85),
        Topic("hair","Coi tướng tóc",Group.BODY,85,86),
        Topic("beard","Coi tướng râu",Group.FACE,86),
        Topic("forehead","Coi tướng trán",Group.FACE,86,87,"vân trán"),
        Topic("cheeks","Coi tướng gò má",Group.FACE,87,88),
        Topic("neck","Coi tướng cổ",Group.BODY,88),
        Topic("body","Coi tướng mình",Group.BODY,89),
        Topic("flesh","Coi tướng thịt",Group.BODY,90),
        Topic("bones","Coi tướng xương",Group.BODY,90,91),
        Topic("back","Coi tướng lưng và ngực",Group.BODY,92),
        Topic("hands","Coi tướng tay",Group.HAND,95,96,"bàn tay ngón tay"),
        Topic("palmlines","Coi tướng vân bàn tay",Group.HAND,96,101,"chỉ tay vân tay 72"),
        Topic("handback","Coi tướng vân lưng tay",Group.HAND,101,102,"mu bàn tay"),
        Topic("feet","Coi tướng chưn",Group.BODY,102,aliases="chân"),
        Topic("footlines","Coi tướng vân chưn",Group.BODY,102,103,"vân chân"),
        Topic("knees","Coi tướng ống chưn",Group.BODY,103,aliases="ống chân"),
        Topic("arms","Coi tướng cánh tay, đùi gối",Group.BODY,103),
        Topic("skin","Coi tướng da",Group.BODY,104),
        Topic("walk","Coi tướng đi",Group.BODY,104,105,"dáng đi"),
        Topic("voice","Coi tướng nói",Group.BODY,105),
        Topic("eating","Coi tướng ăn uống",Group.BODY,105,106),
        Topic("shape","Bàn về hình",Group.THEORY,106),
        Topic("spirit","Bàn về thần",Group.THEORY,106,107),
        Topic("shape-full","Bàn về hình có dư",Group.THEORY,108),
        Topic("spirit-full","Bàn về thần có dư",Group.THEORY,108),
        Topic("shape-not-full","Bàn về hình chẳng đủ",Group.THEORY,108)
    )
    private fun p(id:String,title:String,x:Float,y:Float,location:String,page:Int)=Point(id,title,x,y,location,page)
    private val regions=listOf(
        p("thien-trung","Thiên-trung",.50f,.10f,"Trên trục giữa trán",55),
        p("thien-dinh","Thiên-đình",.50f,.16f,"Trán trên",55),
        p("tu-khong","Tư-không",.50f,.22f,"Trán, dưới Thiên-đình",55),
        p("trung-chanh","Trung-chánh",.50f,.28f,"Giữa trán",55),
        p("an-duong","Ấn-đường",.50f,.36f,"Giữa hai đầu lông mày",55),
        p("son-can","Sơn-căn",.50f,.43f,"Gốc mũi",55),
        p("nien-thuong","Niên-thượng",.50f,.49f,"Sống mũi, dưới Sơn-căn",55),
        p("tho-thuong","Thọ-thượng",.50f,.55f,"Sống mũi, dưới Niên-thượng",55),
        p("chuan-dau","Chuẩn-đầu",.50f,.61f,"Đầu mũi",55),
        p("nhon-trung","Nhơn-trung",.50f,.68f,"Rãnh giữa mũi và môi trên",55),
        p("hai-khau","Hải-khẩu (Thủy-tinh)",.50f,.75f,"Miệng",55),
        p("thua-tuong","Thừa-tương",.50f,.81f,"Dưới miệng",55),
        p("dia-cac","Địa-các",.50f,.88f,"Cằm",55)
    )
    private val palaces=listOf(
        p("mang","Mạng",.50f,.36f,"Giữa hai đầu lông mày",62),
        p("tai-bach","Tài-bạch",.50f,.61f,"Mũi",62),
        p("huynh-de","Huynh-đệ",.32f,.35f,"Hai lông mày",63),
        p("dien-trach","Điền-trạch",.68f,.43f,"Hai mắt",64),
        p("nam-nu","Nam-nữ",.32f,.50f,"Phía dưới hai mắt",64),
        p("no-boc","Nô-bộc",.30f,.79f,"Hai bên phần hàm dưới",64),
        p("the-thiep","Thê-thiếp",.79f,.45f,"Ngư-vĩ, đuôi mắt",64),
        p("tat-ach","Tật-ách",.50f,.49f,"Sơn-căn và dưới Ấn-đường",65),
        p("thien-di","Thiên-di",.22f,.30f,"Góc lông mày",65),
        p("quan-loc","Quan-lộc",.50f,.21f,"Chính giữa trán",65),
        p("phuoc-duc","Phước-đức",.70f,.21f,"Thiên-thương, vùng trán",65),
        p("tuong-mao","Tướng-mạo",.72f,.75f,"Toàn hình khuôn mặt",65)
    )
    private val mountains=listOf(
        p("nam","Hành-sơn (Nam-nhạc)",.50f,.20f,"Trán",57),
        p("bac","Hằng-sơn (Bắc-nhạc)",.50f,.88f,"Cằm",57),
        p("trung","Tung-sơn (Trung-nhạc)",.50f,.60f,"Mũi",57),
        p("dong","Thái-sơn (Đông-nhạc)",.68f,.58f,"Gò má bên trái của người được vẽ (bên phải hình)",57),
        p("tay","Hoa-sơn (Tây-nhạc)",.32f,.58f,"Gò má bên phải của người được vẽ (bên trái hình)",57)
    )
    private val divisions=listOf(
        p("thuong","Thượng-đình",.50f,.22f,"Từ chân tóc tới Ấn-đường",58),
        p("trung","Trung-đình",.50f,.51f,"Từ Sơn-căn tới Chuẩn-đầu",58),
        p("ha","Hạ-đình",.50f,.78f,"Từ Nhơn-trung tới Địa-các",58)
    )
    fun points(kind:MapKind)=when(kind){MapKind.REGIONS->regions;MapKind.PALACES->palaces;MapKind.MOUNTAINS->mountains;MapKind.DIVISIONS->divisions}

    data class PalmEntry(val number:Int,val printedPage:Int,val title:String){
        val pdfPage get()=printedPage-50
    }
    private val palmRanges=listOf(1..1,2..15,16..30,31..47,48..63,64..72)
    // Only readable, individually checked names are entered; the rest retain original number and page.
    private val palmNames=mapOf(1 to "Vân Tứ-quí",2 to "Vân Đới ấn",3 to "Vân ấn kim-hoa",4 to "Vân Song ngư",5 to "Vân bút trượng",6 to "Vân binh-phù",7 to "Vân nhạn-trận",8 to "Vân lục hoa",9 to "Vân huyền ngư",10 to "Vân đế triệu",12 to "Vân kim-qui",13 to "Vân ngọc-quế",14 to "Vân bát trận",15 to "Vân tứ trực",16 to "Vân thiên ấn",17 to "Vân tam nhựt",19 to "Vân tam kỳ",20 to "Vân lập thân",21 to "Vân ngọc tinh",23 to "Vân phật nhãn",24 to "Vân phước hậu",25 to "Vân tiểu qui",26 to "Vân chữ Xuyên",27 to "Vân tam phong",29 to "Vân xa-luân",30 to "Vân dị-học",31 to "Vân thiên-hỉ",32 to "Vân Triết quế",33 to "Vân tam tài",34 to "Vân Ly-quái",35 to "Vân Ngân-hà",36 to "Vân Khảm-ngư",37 to "Vân trí-tuệ",38 to "Vân trừ-sơn",39 to "Vân thiên kim",40 to "Vân Chấn-quái",41 to "Vân hoa-cái",42 to "Vân âm đức",43 to "Vân sơn quang",44 to "Vân ẩn sơn",45 to "Vân dật dã",46 to "Vân loạn-hoa",47 to "Vân hoa tửu",48 to "Vân hoa liễu",49 to "Vân hoa thoa",50 to "Vân thâu hoa",51 to "Vân sắc dục",52 to "Vân sắc lao",53 to "Vân đào-hoa",54 to "Vân uyên-ương",55 to "Vân đào hồng",56 to "Vân Ngư-vân",57 to "Vân nguyệt-đức",58 to "Vân nô bộc",59 to "Vân thê thiếp",60 to "Vân khắc phụ mẫu",61 to "Vân quả tú",62 to "Vân triều thiên",63 to "Vân sanh chi",64 to "Vân tam sát",65 to "Vân khắc mẫu",66 to "Vân tham tâm",67 to "Vân vong thân",68 to "Vân kiếp sát",69 to "Vân nhứt trung",70 to "Vân châu triều",71 to "Vân tử tức",72 to "Cung vân hoa-cái")
    val palms=palmRanges.flatMapIndexed{i,range->range.map{PalmEntry(it,96+i,palmNames[it]?:"Mục vân số "+it)}}
    val moleRegions=listOf(
        p("forehead","Thiên-trung / trán",.50f,.18f,"Vùng trán",84),
        p("temple","Thiên-thương",.76f,.27f,"Góc trán",84),
        p("brow","Lông mày",.33f,.35f,"Vùng lông mày",84),
        p("eye","Ngư-vĩ / mắt",.76f,.44f,"Đuôi mắt và quanh mắt",84),
        p("nose","Sơn-căn / mũi",.50f,.56f,"Gốc và sống mũi",84),
        p("cheek","Quanh gò má",.30f,.62f,"Vùng má",84),
        p("philtrum","Nhơn-trung",.50f,.68f,"Giữa mũi và môi trên",84),
        p("mouth","Miệng / môi",.50f,.75f,"Vùng môi và khóe miệng",84),
        p("chin","Địa-các / cằm",.50f,.88f,"Vùng cằm",85),
        p("ear","Tai",.88f,.47f,"Vùng tai",84)
    )
    fun normalize(s:String)=Normalizer.normalize(s.lowercase(Locale.ROOT).replace('đ','d'),Normalizer.Form.NFD)
        .replace(Regex("\\p{M}+"),"").replace(Regex("[^a-z0-9]+")," ").trim()
    fun matches(query:String,vararg values:String):Boolean {
        val q=normalize(query)
        val hay=normalize(values.joinToString(" "))
        return q.isBlank() || q.split(" ").all{hay.contains(it)}
    }
}
