package vn.hungit.huyenco
import org.junit.Assert.*
import org.junit.Test

class TamNguonRulesTest {
    private fun cc(stem:Int,branch:Int)=(0..59).first{it%10==stem&&it%12==branch}
    @Test fun printedWeddingMonthTable(){
        val expected=listOf(listOf(6,4,3,2,1,5),listOf(5,4,3,2,1,6),listOf(2,3,4,5,6,1),listOf(1,6,5,4,3,2),listOf(4,5,6,1,2,3),listOf(3,2,1,6,5,4))
        for(b in 0..11)for(m in 1..12)assertEquals(TamNguonRules.monthLabels[expected[b%6].indexOf((m-1)%6+1)],TamNguonRules.weddingMonth(b,m))
    }
    @Test fun explicitDayRules(){
        assertEquals("Tốt",TamNguonRules.weddingDay(2,cc(2,2)))
        assertEquals("Không ngày tốt theo bảng này",TamNguonRules.weddingDay(3,0))
        assertEquals("Kỵ",TamNguonRules.weddingDay(10,cc(8,10)))
        assertNull(TamNguonRules.weddingDay(2,cc(2,2),true))
        assertNull(TamNguonRules.groundDay(2,0))
        assertEquals("Kỵ",TamNguonRules.groundDay(8,cc(0,8)))
        assertTrue(TamNguonRules.groundDay(1,cc(1,3))!!.contains("không còn mẹ"))
    }
    @Test fun directionCoverageAndPrintedVariant(){
        for(p in 0..7){
            val rows=(0..7).map{TamNguonRules.direction(p,it)}
            assertEquals(8,rows.map{it.fortune}.distinct().size)
            assertTrue(rows.all{it.printedPage==24+p})
            assertEquals(2,rows.count{it.rank=="Đại kiết"})
            assertEquals(2,rows.count{it.rank=="Đại hung"})
        }
        assertEquals("Sanh khí",TamNguonRules.direction(0,6).fortune)
        assertEquals("Tuyệt mạng",TamNguonRules.direction(0,4).fortune)
        assertEquals("Khôn",TamNguonRules.palaces[TamNguonRules.printedPalace(1992)!!.male])
        assertEquals("Đoài",TamNguonRules.palaces[TamNguonRules.printedPalace(1993)!!.male])
        assertNull(TamNguonRules.printedPalace(2044))
    }
}
