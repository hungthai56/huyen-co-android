package vn.hungit.huyenco
import java.time.LocalDate
import java.time.YearMonth
import org.junit.Assert.*
import org.junit.Test
class AuspiciousEngineTest {
    @Test fun sixGoodGodsPerCycle(){
        for(m in 1..12){
            assertEquals(6,(0..11).count{AuspiciousEngine.dayGod(m,it) in AuspiciousEngine.goodGods})
            assertEquals(0,AuspiciousEngine.dayGod(m,(2*(m-1))%12))
        }
        for(b in 0..11){
            assertEquals(6,(0..11).count{AuspiciousEngine.hourGod(b,it) in AuspiciousEngine.goodGods})
        }
        assertEquals(0,AuspiciousEngine.hourGod(2,0))
        assertEquals(0,AuspiciousEngine.hourGod(0,8))
        assertEquals(listOf(0,1,4,5,7,10),(0..11).filter{AuspiciousEngine.hourGod(2,it) in AuspiciousEngine.goodGods})
    }
    @Test fun documentedExample(){
        val d=AuspiciousEngine.day(LocalDate.of(2026,11,17))
        assertEquals("Ất Mùi",d.canChi)
        assertEquals(10,d.lunar.month)
        assertEquals(9,d.lunar.day)
        assertEquals("Minh Đường",AuspiciousEngine.gods[d.god])
        assertEquals("Thành",AuspiciousEngine.officers[d.officer])
        assertEquals(AuspiciousEngine.Verdict.MATCH,AuspiciousEngine.evaluate(d,AuspiciousEngine.Event.WEDDING,emptyList()).verdict)
        assertEquals(AuspiciousEngine.Verdict.AVOID,AuspiciousEngine.evaluate(d,AuspiciousEngine.Event.WEDDING,listOf(1)).verdict)
    }
    @Test fun taboosAndClashes(){
        assertTrue("Tam nương" in AuspiciousEngine.taboos(4,7))
        assertTrue("Nguyệt kỵ" in AuspiciousEngine.taboos(4,5))
        assertTrue("Dương Công kỵ nhật" in AuspiciousEngine.taboos(7,29))
        assertTrue("Dương Công kỵ nhật" in AuspiciousEngine.taboos(2,11))
        assertTrue(AuspiciousEngine.clash(0,6));assertFalse(AuspiciousEngine.clash(0,5))
        assertEquals(0,AuspiciousEngine.officer(5,5))
        assertEquals(11,AuspiciousEngine.officer(4,5))
    }
    @Test fun monthlyResults(){
        val list=AuspiciousEngine.month(YearMonth.of(2026,12),AuspiciousEngine.Event.GROUND,listOf(0))
        assertEquals(31,list.size)
        assertEquals(31,list.map{it.day.date}.distinct().size)
        list.filter{it.verdict==AuspiciousEngine.Verdict.MATCH}.forEach{
            assertTrue(it.day.isGood);assertTrue(it.day.taboos.isEmpty());assertFalse(AuspiciousEngine.clash(it.day.branch,0))
            assertTrue(it.day.officer in AuspiciousEngine.Event.GROUND.suitable)
        }
    }
}
