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
        assertEquals(50,OracleReadings.count)
        assertEquals("183–184",OracleReadings.find(1)!!.pages)
        assertTrue(OracleReadings.find(3)!!.explanation.contains("từ trên xuống"))
        val grades=listOf("Thượng thượng","Thượng thượng","Thượng trung","Trung hạ","Trung bình","Thượng thượng","Thượng thượng","Thượng trung","Thượng thượng","Trung hạ","Thượng thượng","Hạ hạ","Thượng trung","Trung bình","Trung bình","Hạ hạ","Trung hạ","Hạ hạ","Trung bình","Thượng trung","Hạ hạ","Trung hạ","Thượng trung","Trung bình","Trung bình","Thượng thượng","Thượng trung","Trung bình","Thượng thượng","Hạ hạ","Thượng thượng","Thượng trung","Trung bình","Hạ hạ","Trung bình","Hạ hạ","Thượng thượng","Thượng trung","Trung hạ","Trung bình","Thượng thượng","Thượng trung","Trung hạ","Thượng thượng","Thượng thượng","Hạ hạ","Hạ hạ","Thượng trung","Trung hạ","Hạ hạ")
        for(i in 1..50){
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
        assertTrue(OracleReadings.find(17)!!.explanation.contains("Đào hoa"))
        assertTrue(OracleReadings.find(19)!!.advice!!.contains("không vì",ignoreCase=true))
        assertTrue(OracleReadings.find(20)!!.prediction.contains("hung hóa kiết"))
        assertEquals(198,OracleCatalog.byNumber(23)!!.printedPage)
        assertEquals(listOf(0,4,2),OracleCatalog.byNumber(23)!!.colors)
        assertEquals(listOf(1,1,1),OracleCatalog.byNumber(26)!!.colors)
        assertEquals(listOf(1,1,0),OracleCatalog.byNumber(27)!!.colors)
        assertTrue(OracleReadings.find(28)!!.explanation.contains("Luận Ngữ"))
        assertEquals(listOf(1,0,1),OracleCatalog.byNumber(31)!!.colors)
        assertTrue(OracleReadings.find(31)!!.conditions!!.contains("Đông Nam"))
        assertTrue(OracleReadings.find(32)!!.conditions!!.contains("không có phương hướng",ignoreCase=true))
        assertTrue(OracleReadings.find(34)!!.explanation.contains("Tô Tần"))
        assertTrue(OracleReadings.find(38)!!.conditions!!.contains("phương Đông"))
        assertTrue(OracleReadings.find(38)!!.explanation.contains("Kiến Dần"))
        assertNull(OracleReadings.find(40)!!.conditions)
        assertTrue(OracleReadings.find(42)!!.advice!!.contains("danh dự"))
        assertTrue(OracleReadings.find(43)!!.explanation.contains("Tái Ông"))
        assertTrue(OracleReadings.find(46)!!.advice!!.contains("điều thiện"))
        assertTrue(OracleReadings.find(48)!!.conditions!!.contains("Chạp"))
        assertTrue(OracleReadings.find(50)!!.advice!!.contains("chuyển họa thành phước"))
        assertEquals(listOf(1,0,3),OracleCatalog.byNumber(34)!!.colors)
        assertEquals(listOf(1,4,4),OracleCatalog.byNumber(50)!!.colors)
        assertNull(OracleReadings.find(51))
        assertNull(OracleReadings.find(125))
        assertNull(OracleReadings.find(0))
    }
}
