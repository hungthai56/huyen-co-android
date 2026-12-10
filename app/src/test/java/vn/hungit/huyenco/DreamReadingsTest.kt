package vn.hungit.huyenco

import org.junit.Assert.*
import org.junit.Test

class DreamReadingsTest {
    @Test fun firstTwoGroupsHaveStableRecords(){
        assertEquals(122,DreamReadings.entries.size)
        assertEquals(66,DreamReadings.byGroup(1).size)
        assertEquals(56,DreamReadings.byGroup(2).size)
        assertEquals((1..122).toList(),DreamReadings.entries.map{it.id})
        assertTrue(DreamReadings.entries.all{it.printedPage in 125..127 && it.scene.isNotBlank() && it.reading.isNotBlank()})
        assertTrue(DreamReadings.byGroup(3).isEmpty())
    }
    @Test fun lookupRequiresSpecificScenario(){
        val red=DreamReadings.search("cau vong do").single()
        val black=DreamReadings.search("mơ thấy cầu vồng đen").single()
        assertTrue(red.reading.contains("tốt lành"))
        assertTrue(black.reading.contains("hung dữ"))
        assertEquals(126,black.printedPage)
        assertTrue(DreamReadings.search("cây khô",1).isEmpty())
        assertTrue(DreamReadings.search("cay kho",2).size>=2)
        assertTrue(DreamReadings.search("cá").isEmpty())
        assertTrue(DreamReadings.search("tuyết đúng mùa").single().reading.contains("đại cát"))
        assertTrue(DreamReadings.search("ngắm núi cao").single().reading.contains("mùa xuân và mùa hạ"))
    }
    @Test fun sourceGuidanceRetainsConditions(){
        assertTrue(DreamReadings.advice.contains("mơ tưởng"))
        assertTrue(DreamReadings.advice.contains("không thể máy móc"))
        assertTrue(DreamReadings.ethics.contains("Tân Tự"))
        assertTrue(DreamReadings.ritual.contains("hướng Đông"))
    }
}
