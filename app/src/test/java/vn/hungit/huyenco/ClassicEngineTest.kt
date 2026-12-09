package vn.hungit.huyenco
import org.junit.Assert.*
import org.junit.Test
class ClassicEngineTest {
    @Test fun bookExample() {
        val w=ClassicEngine.weight(0,1,1,0)
        assertEquals(12,w.year); assertEquals(6,w.month); assertEquals(5,w.day); assertEquals(16,w.hour)
        assertEquals(39,w.total)
        assertEquals("3 lượng 9 chỉ",ClassicEngine.display(w.total))
        assertEquals("6 chỉ",ClassicEngine.display(6))
    }
    @Test fun yearCycleAndLeap() {
        assertEquals(60,ClassicEngine.years.toSet().size)
        assertEquals("Kỷ Sửu",ClassicEngine.years[25])
        assertEquals(8,ClassicEngine.weight(25,1,1,0).year)
        assertEquals(6,ClassicEngine.weight(0,1,15,0,true).month)
        assertEquals(7,ClassicEngine.weight(0,1,16,0,true).month)
    }
}
