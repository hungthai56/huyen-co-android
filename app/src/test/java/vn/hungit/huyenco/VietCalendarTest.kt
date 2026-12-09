package vn.hungit.huyenco
import java.time.LocalDate
import java.time.LocalTime
import org.junit.Assert.*
import org.junit.Test

class VietCalendarTest{
    @Test fun vietnameseTetDates(){
        val dates=listOf("2007-02-17","2023-01-22","2024-02-10","2025-01-29","2026-02-17")
        dates.forEach{iso->
            val d=LocalDate.parse(iso)
            val l=VietCalendar.fromSolar(d)
            assertEquals(iso,1,l.day)
            assertEquals(iso,1,l.month)
            assertEquals(iso,d.year,l.year)
            assertFalse(l.leap)
            assertEquals(d,VietCalendar.toSolar(1,1,l.year))
        }
    }
    @Test fun leapMonth(){
        val dates=listOf(Triple("2023-03-22",2,2023),Triple("2025-07-25",6,2025))
        dates.forEach{(iso,m,y)->
            val d=LocalDate.parse(iso)
            val l=VietCalendar.fromSolar(d)
            assertEquals(1,l.day);assertEquals(m,l.month);assertEquals(y,l.year);assertTrue(l.leap)
            assertEquals(d,VietCalendar.toSolar(1,m,y,true))
            assertNull(VietCalendar.toSolar(l.length+1,m,y,true))
        }
        assertNull(VietCalendar.toSolar(1,1,2024,true))
        assertNull(VietCalendar.toSolar(31,1,2024))
    }
    @Test fun roundTripAcrossSupportedYears(){
        for(y in VietCalendar.MIN_YEAR..VietCalendar.MAX_YEAR){
            for(m in 1..12){
                val d=LocalDate.of(y,m,15)
                val l=VietCalendar.fromSolar(d)
                assertTrue(l.length in 29..30)
                assertEquals(d,VietCalendar.toSolar(l.day,l.month,l.year,l.leap))
            }
        }
    }
    @Test fun canChiAndLapXuan(){
        assertEquals(0,VietCalendar.yearIndex(1984))
        assertEquals("Bính Ngọ",ClassicEngine.years[VietCalendar.yearIndex(2026)])
        assertEquals(2025,VietCalendar.solarYear(LocalDate.of(2026,1,20).atNoon()))
        assertEquals(2026,VietCalendar.solarYear(LocalDate.of(2026,2,15).atNoon()))
        assertEquals(0,VietCalendar.hourBranch(LocalTime.of(23,0)))
        assertEquals(0,VietCalendar.hourBranch(LocalTime.of(0,59)))
        assertEquals(1,VietCalendar.hourBranch(LocalTime.of(1,0)))
        assertEquals(11,VietCalendar.hourBranch(LocalTime.of(22,59)))
    }
    private fun LocalDate.atNoon()=atTime(12,0)
    @Test fun allOriginalReadingsIndexed(){
        assertEquals((22..71).toList(),WeightSource.entries.map{it.total})
        assertEquals(11,WeightSource.find(22)?.pdfPage)
        assertEquals(14,WeightSource.find(39)?.pdfPage)
        assertEquals(19,WeightSource.find(71)?.pdfPage)
        assertNull(WeightSource.find(72))
    }
}
