package vn.hungit.huyenco

/** Tam Ngươn Đại Lược pp.35–37 (PDF 36–38); preserve the separate rules. */
object TamNguonMarriage {
    // Printed table order: sanh khí, ngũ quỉ, diên niên, lục sát, họa hại, thiên y, tuyệt mạng, phục vị.
    private val names=listOf("Sanh khí","Ngũ quỉ","Diên niên (Phước đức)","Lục sát (Du hồn)","Họa hại (Tuyệt thể)","Thiên y","Tuyệt mạng","Phục vị (Qui hồn)")
    private val rows=listOf(
        listOf(7,3,6,1,4,2,5,0),
        listOf(4,2,5,0,7,3,6,1),
        listOf(6,1,7,3,5,0,4,2),
        listOf(5,0,4,2,6,1,7,3),
        listOf(1,6,3,7,0,5,2,4),
        listOf(3,7,1,6,2,4,0,5),
        listOf(2,4,0,5,3,7,1,6),
        listOf(0,5,2,4,1,6,3,7)
    )
    data class Reading(val name:String,val page:Int,val special:String?)
    private fun pair(a:Int,b:Int,x:Int,y:Int)=(a==x&&b==y)||(a==y&&b==x)
    fun compare(a:Int,b:Int):Reading{
        require(a in 0..7&&b in 0..7)
        val i=rows[a].indexOf(b)
        val special=when{
            listOf(7 to 3,1 to 6,0 to 5,2 to 4).any{pair(a,b,it.first,it.second)}->"Bát san tuyệt mạng · kỵ cưới gả (tr.37)"
            listOf(0 to 3,1 to 2,4 to 6,5 to 7).any{pair(a,b,it.first,it.second)}->"Bát san giao chiến · sách ghi hai tuổi gặp nhau xấu lắm (tr.37)"
            else->null
        }
        return Reading(names[i],if(a<2)35 else 36,special)
    }
    fun branchTaboo(a:Int,b:Int):Boolean{
        require(a in 0..11&&b in 0..11)
        return listOf(2 to 5,3 to 0,4 to 7,6 to 9,8 to 11,10 to 1).any{pair(a,b,it.first,it.second)}
    }
}
