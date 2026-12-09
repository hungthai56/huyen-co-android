package vn.hungit.huyenco

/** Sách Coi Bói, trang in 179 (PDF 91). Preserve the printed table independently of supplemental methods. */
object ClassicalRelations {
    private val unions=listOf(0 to 1,2 to 11,3 to 10,4 to 9,5 to 8,6 to 7)
    private val unionNames=listOf("Thổ","Mộc","Hỏa","Kim","Thủy","Ngọ Thái dương, Mùi Thái âm")
    private val triples=listOf(setOf(8,0,4),setOf(11,3,7),setOf(2,6,10),setOf(5,9,1))
    private val tripleNames=listOf("Thủy","Mộc","Hỏa","Kim")
    private val harms=listOf(0 to 7,1 to 6,8 to 11,9 to 10)
    private fun match(a:Int,b:Int,p:Pair<Int,Int>)=p.first==a&&p.second==b||p.first==b&&p.second==a
    fun compare(a:Int,b:Int):List<String>{
        require(a in 0..59&&b in 0..59)
        val sa=a%10;val sb=b%10;val ca=a%12;val cb=b%12
        return buildList {
            if(kotlin.math.abs(sa-sb)==5)add("Năm can hợp hóa năm hành: "+listOf("Thổ","Kim","Thủy","Mộc","Hỏa")[minOf(sa,sb)])
            unions.indexOfFirst{match(ca,cb,it)}.takeIf{it>=0}?.let{add("Sáu chi hợp: "+unionNames[it])}
            if(ca!=cb)triples.indexOfFirst{ca in it&&cb in it}.takeIf{it>=0}?.let{add("Cùng nhóm ba chi hợp cục "+tripleNames[it]+" (mới xét hai chi)")}
            if(Math.floorMod(ca-cb,12)==6)add("Sáu chi xung nhau")
            if(harms.any{match(ca,cb,it)})add("Sáu chi hại nhau (cặp được in trong sách)")
            if(match(ca,cb,0 to 3))add("Hình vô lễ: Tý – Mão")
            if(ca!=cb&&ca in setOf(2,5,8)&&cb in setOf(2,5,8))add("Cùng nhóm hình thị thế (chưa đủ ba chi)")
            if(ca!=cb&&ca in setOf(1,10,7)&&cb in setOf(1,10,7))add("Cùng nhóm hình vô ân (chưa đủ ba chi)")
        }
    }
}
