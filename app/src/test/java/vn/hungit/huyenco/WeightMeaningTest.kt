package vn.hungit.huyenco

import org.junit.Assert.*
import org.junit.Test

class WeightMeaningTest {
    @Test fun bothBooksHaveExplicitHighlights() {
        for (second in listOf(false,true)) {
            for (total in 22..71) {
                val item=WeightMeaning.find(total,second)!!
                assertTrue(!item.favorable.isNullOrBlank() || !item.caution.isNullOrBlank())
            }
            assertNull(WeightMeaning.find(21,second))
            assertNull(WeightMeaning.find(72,second))
        }
    }
    @Test fun keepSourceAndTimingDistinct() {
        assertTrue(WeightMeaning.find(38)!!.favorable!!.contains("36 tuổi"))
        assertNull(WeightMeaning.find(39)!!.favorable)
        assertTrue(WeightMeaning.find(39,true)!!.favorable!!.contains("Tuổi muộn"))
        assertNotNull(WeightMeaning.find(68)!!.favorable)
        assertTrue(WeightMeaning.find(68)!!.caution!!.contains("Mười năm"))
        assertTrue(WeightMeaning.find(68,true)!!.caution!!.contains("không ghi tuổi bắt đầu"))
        assertEquals(45,WeightMeaning.glossary.size)
        assertTrue(WeightMeaning.termsIn("Y LỘC và phước tinh").any{it.word=="Y lộc"})
        assertTrue(WeightMeaning.termsIn("Y LỘC và phước tinh").any{it.word=="Phước tinh"})
    }
}
