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
        assertEquals(3,OracleReadings.count)
        assertEquals("183–184",OracleReadings.find(1)!!.pages)
        assertTrue(OracleReadings.find(3)!!.explanation.contains("không hợp nghĩa tương sinh"))
        assertNull(OracleReadings.find(4))
    }
}
