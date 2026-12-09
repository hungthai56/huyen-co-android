package vn.hungit.huyenco
import org.junit.Assert.*
import org.junit.Test

class SourceReadingsTest {
    @Test fun allFiftyWeightReadings(){
        assertEquals(50,WeightReadings.count)
        assertTrue((22..71).all{!WeightReadings.find(it).isNullOrBlank()})
        assertNull(WeightReadings.find(21))
        assertNull(WeightReadings.find(72))
        assertTrue(WeightReadings.find(68)!!.contains("mười năm"))
        assertTrue(WeightReadings.find(39)!!.contains("chiêm bao"))
    }
    @Test fun oracleVerifiedCoverage(){
        assertEquals(16,OracleReadings.count)
        assertEquals("183–184",OracleReadings.find(1)!!.pages)
        assertTrue(OracleReadings.find(3)!!.explanation.contains("từ trên xuống"))
        val grades=listOf("Thượng thượng","Thượng thượng","Thượng trung","Trung hạ","Trung bình","Thượng thượng","Thượng thượng","Thượng trung","Thượng thượng","Trung hạ","Thượng thượng","Hạ hạ","Thượng trung","Trung bình","Trung bình","Hạ hạ")
        for(i in 1..16){
            val reading=OracleReadings.find(i)!!
            val entry=OracleCatalog.byNumber(i)!!
            assertEquals(grades[i-1],reading.grade)
            assertEquals(entry.grade,reading.grade)
            assertEquals(entry.printedPage,reading.pages.substringBefore("–").toInt())
            assertEquals(i,OracleCatalog.find(entry.colors)!!.number)
            assertTrue(reading.image.isNotBlank()&&reading.explanation.isNotBlank()&&reading.prediction.isNotBlank())
        }
        assertTrue(OracleReadings.find(1)!!.conditions!!.contains("Tháng Hai"))
        assertTrue(OracleReadings.find(4)!!.prediction.contains("không bù phần mất"))
        assertTrue(OracleReadings.find(5)!!.explanation.contains("nước lại dập lửa"))
        assertTrue(OracleReadings.find(7)!!.conditions!!.contains("11"))
        assertTrue(OracleReadings.find(7)!!.advice!!.contains("tích đức"))
        assertTrue(OracleReadings.find(10)!!.advice!!.contains("Sửa lại đức"))
        assertTrue(OracleReadings.find(12)!!.explanation.contains("tiêu vĩ"))
        assertTrue(OracleReadings.find(15)!!.explanation.contains("Đào Uyên Minh"))
        assertNull(OracleReadings.find(17))
        assertNull(OracleReadings.find(125))
        assertNull(OracleReadings.find(0))
    }
}
