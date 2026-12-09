package vn.hungit.huyenco

/** Index transcribed from the supplied scan's printed pp. 263–264 (PDF 87–88). */
object OracleCatalog {
    data class Entry(val number:Int,val colors:List<Int>,val printedPage:Int,val grade:String?){
        val pdfPage get()=printedPage-176
        val title get()=colors.joinToString(" "){ClassicEngine.colors[it]}
    }
    private val pages=intArrayOf(
        183,184,185,185,186,187,187,188,188,189,190,190,191,192,192,193,194,194,195,196,196,197,198,198,199,
        200,200,201,202,202,203,203,204,205,205,206,207,207,208,209,209,210,210,211,212,212,213,213,214,215,
        215,216,217,217,218,219,219,220,221,221,222,223,223,224,225,225,226,226,227,228,228,229,230,230,231,
        232,232,233,233,234,234,235,236,236,237,238,238,239,239,240,241,241,242,242,243,244,244,245,245,246,
        247,247,248,248,249,250,250,251,251,252,253,253,254,255,255,256,256,257,258,258,259,259,260,261,261
    )
    // Grade only where the actual heading has been visually checked.
    private val grades=mapOf(1 to "Thượng thượng",2 to "Thượng thượng",3 to "Thượng trung",4 to "Trung hạ",5 to "Trung bình",6 to "Thượng thượng",7 to "Thượng thượng",8 to "Thượng trung",9 to "Thượng thượng",10 to "Trung hạ",11 to "Thượng thượng",12 to "Hạ hạ",13 to "Thượng trung",14 to "Trung bình",15 to "Trung bình",16 to "Hạ hạ",17 to "Trung hạ",18 to "Hạ hạ",19 to "Trung bình",20 to "Thượng trung",21 to "Hạ hạ",22 to "Trung hạ",23 to "Thượng trung",24 to "Trung bình",25 to "Trung bình",26 to "Thượng thượng",27 to "Thượng trung",28 to "Trung bình",29 to "Thượng thượng",30 to "Hạ hạ",31 to "Thượng thượng",32 to "Thượng trung",33 to "Trung bình",34 to "Hạ hạ",35 to "Trung bình",36 to "Hạ hạ",37 to "Thượng thượng",38 to "Thượng trung",39 to "Trung hạ",40 to "Trung bình",41 to "Thượng thượng",42 to "Thượng trung",43 to "Trung hạ",44 to "Thượng thượng",45 to "Thượng thượng",46 to "Hạ hạ",47 to "Hạ hạ",48 to "Thượng trung",49 to "Trung hạ",50 to "Hạ hạ",51 to "Thượng thượng",52 to "Thượng thượng",53 to "Hạ hạ",54 to "Trung hạ",55 to "Thượng trung",56 to "Thượng thượng",57 to "Thượng thượng",58 to "Thượng thượng",59 to "Trung hạ",60 to "Thượng trung",61 to "Hạ hạ",62 to "Trung hạ",63 to "Trung hạ",64 to "Thượng trung",65 to "Hạ hạ",66 to "Hạ hạ",67 to "Trung bình",68 to "Trung hạ",69 to "Trung bình",70 to "Thượng trung",71 to "Thượng thượng",72 to "Hạ hạ",73 to "Trung hạ",74 to "Trung bình",75 to "Thượng trung",76 to "Thượng thượng",77 to "Trung bình",78 to "Thượng trung",79 to "Trung hạ",80 to "Thượng thượng",81 to "Hạ hạ",82 to "Trung bình",83 to "Thượng trung",84 to "Trung bình",85 to "Trung hạ",86 to "Thượng thượng",87 to "Trung bình",88 to "Thượng trung",89 to "Trung bình",90 to "Hạ hạ",91 to "Trung hạ",92 to "Thượng trung",93 to "Hạ hạ",94 to "Trung hạ",95 to "Trung bình",96 to "Thượng thượng",97 to "Trung hạ",98 to "Thượng trung",99 to "Thượng thượng",100 to "Thượng thượng",101 to "Thượng thượng",102 to "Hạ hạ",103 to "Trung bình",104 to "Thượng thượng",105 to "Thượng trung",106 to "Hạ hạ",107 to "Trung hạ",108 to "Thượng trung",109 to "Trung bình",110 to "Hạ hạ",111 to "Hạ hạ",112 to "Trung bình",113 to "Trung hạ",114 to "Trung bình",115 to "Thượng trung",116 to "Thượng trung",117 to "Thượng thượng",118 to "Trung hạ",119 to "Thượng thượng",120 to "Trung bình",121 to "Thượng thượng",122 to "Trung hạ",123 to "Trung bình",124 to "Hạ hạ",125 to "Thượng trung")
    // The first color heads the ordering for both remaining positions.
    val entries=(0..4).flatMap{a->
        val order=listOf(a)+(0..4).filter{it!=a}
        order.flatMap{b->order.map{c->listOf(a,b,c)}}
    }.mapIndexed{i,colors->Entry(i+1,colors,pages[i],grades[i+1])}
    fun find(colors:List<Int>)=entries.firstOrNull{it.colors==colors}
    fun byNumber(number:Int)=entries.getOrNull(number-1)
    const val METHOD_PAGE=5
    const val TABLE_PAGE=87
    const val ADVICE_PAGE=86
}
object DreamCatalog {
    data class Topic(val number:Int,val title:String,val printedPage:Int,val keywords:String){
        val pdfPage get()=printedPage-122
    }
    val topics=listOf(
        Topic(1,"Trời, mặt trời, mặt trăng, sao, mây, mưa, gió, sương, tuyết, sấm, sét",125,"bầu trời cầu vồng thiên nhiên trăng nắng"),
        Topic(2,"Đất, đá, núi non, cây cối",126,"cây hoa rừng núi đất động"),
        Topic(3,"Thân thể, mặt, mắt, răng, tóc",128,"rụng răng cắt tóc thân thể"),
        Topic(4,"Mão (mũ), đai, quần áo, giày, vớ",128,"mặc áo giày dép tất nón"),
        Topic(5,"Dao, gươm, cờ, phan, chuông, trống",129,"kiếm kéo chuông trống"),
        Topic(6,"Vua, quan, tiên, phật, đòi gọi",130,"vua chúa quan chức quý nhân"),
        Topic(7,"Cung điện, thành quách, cửa nhà, kho đụn",131,"nhà cửa xây nhà chuyển nhà cung điện"),
        Topic(8,"Cửa, cổng, giếng, bếp, cầu tiêu",132,"giếng nước bếp nhà vệ sinh"),
        Topic(9,"Vàng bạc, châu ngọc, vóc lụa",133,"tiền vàng bạc đá quý ngọc tiền tài"),
        Topic(10,"Gương, lược, vòng, thoa, xuyến, nhẫn, phấn, sáp, kim chỉ",134,"soi gương nhẫn trang sức chải tóc"),
        Topic(11,"Giường, mùng, chăn, chiếu, đệm, thìa, đũa, xanh, chậu và các đồ vật",135,"màn mền muỗng bát đĩa đồ gia dụng"),
        Topic(12,"Thuyền, xe, vật kiện, du hành",136,"đi xe đi thuyền du lịch xe cộ"),
        Topic(13,"Đàng sá, cầu cống, chợ búa",137,"đường sá đi chợ qua cầu"),
        Topic(14,"Vợ chồng, sanh đẻ, giao hoan, anh em, trai gái",137,"sinh con mang thai cưới chồng vợ gia đình"),
        Topic(15,"Ăn uống, rượu thịt, bông trái",138,"ăn cơm uống nước trái cây hoa quả"),
        Topic(16,"Phần mộ, quan quách",138,"mồ mả quan tài mộ người chết"),
        Topic(17,"Văn thơ, nghiên bút, đồ binh, ấn tín",139,"sách vở học thi viết chữ bút quân lính"),
        Topic(18,"Thương, vui, bịnh, chết, xướng ca, âm nhạc",140,"bệnh chết khóc cười ca hát âm nhạc"),
        Topic(19,"Tiên phật, tăng ni, quỉ thần",140,"chùa tượng phật thần linh ma quỷ"),
        Topic(20,"Sát hại, đấu thương, đả mạ",141,"đánh nhau cãi nhau bị thương"),
        Topic(21,"Bắt bớ, hình phạt, giam cầm",142,"bị bắt tù lao ngục"),
        Topic(22,"Ruộng, vườn, lúa mạ, trồng cấy",142,"trồng cây gặt lúa ruộng vườn"),
        Topic(23,"Nước, lửa, trộm cướp, đèn đuốc",143,"cháy lửa ngập nước mất trộm"),
        Topic(24,"Dơ dáy, tắm gội, lăng nhục",144,"tắm rửa gội đầu phân tiểu"),
        Topic(25,"Rồng, rắn, chim muông",144,"rồng rắn chim phượng hạc hổ chuột"),
        Topic(26,"Các giống súc vật",146,"trâu bò ngựa dê heo chó mèo gia súc"),
        Topic(27,"Rùa, rắn, tôm, cá, ba ba và sâu bọ",147,"cua ốc cá tôm côn trùng kiến ong bướm")
    )
    const val ADVICE_PAGE=26
    const val THEORY_PAGE=27
    fun search(query:String):List<Topic>{
        val words=PhysiognomyCatalog.normalize(query).split(" ").filter{it.length>1 && it !in setOf("toi","minh","mo","thay","mong","co","mot","va","dang","giac","dem","qua","ve","trong")}
        if(words.isEmpty())return topics
        return topics.map{t->
            val hay=PhysiognomyCatalog.normalize(t.title+" "+t.keywords).split(" ").toSet()
            t to words.distinct().count{it in hay}
        }.filter{it.second>0}.sortedWith(compareByDescending<Pair<Topic,Int>>{it.second}.thenBy{it.first.number}).map{it.first}
    }
}
