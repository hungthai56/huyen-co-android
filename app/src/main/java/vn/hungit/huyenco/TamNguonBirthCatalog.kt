package vn.hungit.huyenco

/**
 * Tam Ngươn Đồ Hình, "Bài coi cung phi, coi trực gì, mạng gì", printed pp.6–14
 * (PDF pp.7–15). Each group contains three separately read pairs from the scan.
 * No extrapolation beyond years printed. Cung sanh is not cung phi.
 */
object TamNguonBirthCatalog {
    data class Entry(
        val year:Int,val male:Int,val female:Int,val birthPalace:Int,
        val element:String,val truc:String,val period:String,
        val printedPage:Int,val lastPrintedPage:Int
    ){
        val pageLabel get()=if(printedPage==lastPrintedPage)printedPage.toString() else "$printedPage–$lastPrintedPage"
        val pdfLabel get()=if(printedPage==lastPrintedPage)(printedPage+1).toString() else "${printedPage+1}–${lastPrintedPage+1}"
    }
    private data class Row(val first:Int,val pairs:String,val birth:Int,val element:String,val truc:String,val page:Int,val end:Int)
    private val rows=listOf(
        Row(1864,"12 46 72",3,"Kim","Bế",6,6),
        Row(1876,"72 12 46",0,"Thủy","Thành",6,6),
        Row(1888,"46 72 12",0,"Hỏa","Mãn",6,6),
        Row(1900,"12 46 72",0,"Thủy","Thành",6,6),
        Row(1912,"72 12 46",3,"Mộc","Chấp",6,6),
        Row(1865,"50 33 05",4,"Kim","Kiến",6,7),
        Row(1877,"05 50 33",5,"Thủy","Thâu",7,7),
        Row(1889,"33 05 50",7,"Hỏa","Bình",7,7),
        Row(1901,"12 33 05",7,"Thổ","Thâu",7,7),
        Row(1913,"05 50 33",4,"Mộc","Phá",7,7),
        Row(1914,"61 27 64",2,"Thủy","Khai",7,7),
        Row(1866,"27 64 61",1,"Hỏa","Định",7,7),
        Row(1878,"61 27 64",1,"Thổ","Khai",7,8),
        Row(1890,"64 61 27",2,"Mộc","Nguy",8,8),
        Row(1902,"27 64 61",2,"Kim","Trừ",8,8),
        Row(1915,"46 72 12",5,"Thủy","Bế",8,8),
        Row(1867,"72 12 46",0,"Hỏa","Chấp",8,8),
        Row(1879,"46 72 12",6,"Thổ","Bế",8,8),
        Row(1891,"12 46 72",5,"Mộc","Thành",8,8),
        Row(1903,"72 12 46",5,"Kim","Mãn",8,9),
        Row(1904,"05 50 33",4,"Hỏa","Phá",9,9),
        Row(1916,"33 05 50",1,"Thổ","Kiến",9,9),
        Row(1868,"05 50 33",7,"Mộc","Thâu",9,9),
        Row(1880,"33 05 50",3,"Kim","Bình",9,9),
        Row(1892,"50 33 05",1,"Thủy","Kiến",9,9),
        Row(1905,"61 27 64",7,"Hỏa","Nguy",9,9),
        Row(1917,"64 61 27",6,"Thổ","Trừ",9,9),
        Row(1869,"61 27 64",2,"Mộc","Khai",10,10),
        Row(1881,"64 61 47",4,"Kim","Định",10,10),
        Row(1893,"27 64 61",6,"Thủy","Trừ",10,10),
        Row(1894,"72 12 46",5,"Kim","Chấp",10,10),
        Row(1906,"46 72 12",0,"Thủy","Mãn",10,10),
        Row(1918,"12 46 72",3,"Hỏa","Thành",10,10),
        Row(1870,"46 72 14",5,"Thổ","Mãn",10,10),
        Row(1882,"12 46 72",5,"Mộc","Bế",10,11),
        Row(1895,"05 50 33",1,"Kim","Phá",11,11),
        Row(1907,"33 05 50",7,"Thủy","Bình",11,11),
        Row(1919,"50 33 05",4,"Hỏa","Thâu",11,11),
        Row(1871,"33 05 50",1,"Thổ","Bình",11,11),
        Row(1883,"50 33 05",0,"Mộc","Kiến",11,11),
        Row(1884,"27 64 61",6,"Thủy","Định",11,11),
        Row(1896,"61 27 64",6,"Hỏa","Khai",11,12),
        Row(1908,"64 61 27",2,"Thổ","Định",12,12),
        Row(1920,"27 64 61",6,"Mộc","Trừ",12,12),
        Row(1872,"64 61 67",6,"Kim","Nguy",12,12),
        Row(1885,"72 12 46",3,"Thủy","Chấp",12,12),
        Row(1897,"46 72 12",3,"Hỏa","Bế",12,12),
        Row(1909,"12 46 72",5,"Thổ","Chấp",12,12),
        Row(1921,"72 12 46",0,"Mộc","Mãn",12,13),
        Row(1873,"12 46 72",3,"Kim","Thành",13,13),
        Row(1874,"50 33 05",0,"Hỏa","Kiến",13,13),
        Row(1886,"05 50 33",4,"Thổ","Phá",13,13),
        Row(1898,"33 05 50",4,"Mộc","Bình",13,13),
        Row(1910,"50 33 05",1,"Kim","Thâu",13,13),
        Row(1922,"05 50 33",7,"Thủy","Phá",13,13),
        Row(1875,"37 64 61",7,"Hỏa","Trừ",13,13),
        Row(1887,"61 27 64",2,"Thổ","Nguy",14,14),
        Row(1899,"64 61 27",2,"Mộc","Định",14,14),
        Row(1911,"27 64 61",6,"Kim","Khai",14,14),
        Row(1923,"61 47 64",2,"Thủy","Nguy",14,14)
    )
    val entries:Map<Int,Entry> = rows.flatMap{row->
        row.pairs.split(" ").mapIndexed{i,pair->
            require(pair.length==2)
            Entry(row.first+i*60,pair[0].digitToInt(),pair[1].digitToInt(),row.birth,row.element,row.truc,listOf("Thượng sanh","Trung sanh","Hạ sanh")[i],row.page,row.end)
        }
    }.associateBy{it.year}
    fun find(year:Int)=entries[year]
}
