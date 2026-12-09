package vn.hungit.huyenco

import org.junit.Assert.*
import org.junit.Test
import java.time.LocalDateTime
import java.time.LocalDate

class DestinyEngineTest {
    @Test fun emperorReferenceTable(){
        // Rows from the independent 30-day x 5-bureau reference table.
        val table=listOf(
            "1 4 11 6 9","2 1 4 11 6","2 2 1 4 11","3 5 2 1 4","3 2 0 2 1",
            "4 3 5 7 2","4 6 2 0 10","5 3 3 5 7","5 4 1 2 0","6 7 6 3 5",
            "6 4 3 8 2","7 5 4 1 3","7 8 2 6 11","8 5 7 3 8","8 6 4 4 1",
            "9 9 5 9 6","9 6 3 2 3","10 7 8 7 4","10 10 5 4 0","11 7 6 5 9",
            "11 8 4 10 2","0 11 9 3 7","0 8 6 8 4","1 9 7 5 5","1 0 5 6 1",
            "2 9 10 11 10","2 10 7 4 3","3 1 8 9 8","3 10 6 6 5","4 11 11 7 6"
        )
        table.forEachIndexed{i,row->
            row.split(" ").forEachIndexed{j,v->assertEquals("Day ${i+1}, bureau ${j+2}",v.toInt(),DestinyEngine.emperor(i+1,j+2))}
        }
    }
    @Test fun classicalExample(){
        val c=DestinyEngine.ziWei(0,1,1,0,true)
        assertEquals(2,c.life);assertEquals(2,c.body);assertEquals(6,c.bureau)
        assertEquals("Mệnh",c.palaces[2].name)
        assertTrue(c.palaces[9].stars.any{it.name=="Tử Vi"})
        assertTrue(c.palaces[7].stars.any{it.name=="Thiên Phủ"})
        assertEquals("Hóa Kỵ",c.palaces[6].stars.first{it.name=="Thái Dương"}.transformation)
        assertEquals(14,c.palaces.flatMap{it.stars}.count{it.primary})
        assertEquals(23,c.palaces.flatMap{it.stars}.size)
        assertEquals(4,c.palaces.flatMap{it.stars}.count{it.transformation!=null})
        assertEquals(12,c.palaces.map{it.name}.distinct().size)
        assertEquals(12,c.palaces.map{it.limitAge}.distinct().size)
        assertEquals(6,c.palaces[2].limitAge)
        assertEquals(16,c.palaces[3].limitAge)
        assertEquals(16,DestinyEngine.ziWei(0,1,1,0,false).palaces[1].limitAge)
    }
    @Test fun tenGodsAndPillars(){
        assertEquals(10,(0..9).map{DestinyEngine.tenGod(0,it)}.distinct().size)
        assertEquals("Tỷ Kiên",DestinyEngine.tenGod(0,0))
        assertEquals("Chính Quan",DestinyEngine.tenGod(0,7))
        assertEquals("Thiên Ấn",DestinyEngine.tenGod(0,8))
        assertEquals(listOf(0,2,4),DestinyEngine.hiddenStems(2))
        val t=LocalDateTime.of(2000,1,1,12,0)
        val c=DestinyEngine.fourPillars(t,true,false)
        assertEquals("Mậu Ngọ",c.pillars[2].name)
        assertEquals(4,c.pillars.size)
        assertEquals(10,c.major.size)
        assertTrue(c.startMonths in 0..132)
        assertFalse(c.forward)
        assertTrue(c.termBoundary<=t)
        val late=t.withHour(23)
        val old=DestinyEngine.fourPillars(late,true,false)
        val next=DestinyEngine.fourPillars(late,true,true)
        assertEquals((old.pillars[2].index+1)%60,next.pillars[2].index)
        assertEquals(0,next.pillars[3].branch)
    }
    @Test fun solarMonthBoundary(){
        val t=LocalDateTime.of(2026,2,1,12,0)
        val edge=DestinyEngine.boundary(t,true)
        assertEquals(2,edge.monthValue)
        assertTrue(edge.dayOfMonth in 3..5)
        assertNotEquals(VietCalendar.solarMonthCanChi(edge.minusSeconds(1)),VietCalendar.solarMonthCanChi(edge))
        assertEquals(2025,VietCalendar.solarYear(edge.minusSeconds(1)))
        assertEquals(2026,VietCalendar.solarYear(edge))
    }
}
