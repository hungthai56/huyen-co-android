package vn.hungit.huyenco

import org.junit.Assert.*
import org.junit.Test

class DreamReadingsTest {
    @Test fun firstSixGroupsHaveStableRecords(){
        assertEquals(267,DreamReadings.entries.size)
        assertEquals(66,DreamReadings.byGroup(1).size)
        assertEquals(56,DreamReadings.byGroup(2).size)
        assertEquals((1..267).toList(),DreamReadings.entries.map{it.id})
        assertTrue(DreamReadings.entries.all{it.printedPage in 125..131 && it.scene.isNotBlank() && it.reading.isNotBlank()})
        assertEquals(29,DreamReadings.byGroup(3).size)
        assertEquals(50,DreamReadings.byGroup(4).size)
        assertEquals(39,DreamReadings.byGroup(5).size)
        assertEquals(27,DreamReadings.byGroup(6).size)
        assertEquals((1..6).toSet(),DreamReadings.coveredGroups)
        assertTrue(DreamReadings.byGroup(7).isEmpty())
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
    @Test fun preserveNewScenarioDistinctions(){
        assertTrue(DreamReadings.search("rang tu nhien rung",3).single().reading.contains("cha mẹ"))
        assertTrue(DreamReadings.search("rang rung moc lai",3).single().reading.contains("hưng vượng"))
        assertTrue(DreamReadings.search("ao moi phai mau",4).single().reading.contains("bất lợi"))
        assertTrue(DreamReadings.search("trong khong keu",5).single().reading.contains("bất lợi"))
        assertTrue(DreamReadings.search("trong vang tieng",5).single().reading.contains("phước lộc"))
        assertTrue(DreamReadings.search("than phat gian quo",6).single().reading.contains("không lành"))
    }
    @Test fun sourceGuidanceRetainsConditions(){
        assertTrue(DreamReadings.advice.contains("mơ tưởng"))
        assertTrue(DreamReadings.advice.contains("không thể máy móc"))
        assertTrue(DreamReadings.ethics.contains("Tân Tự"))
        assertTrue(DreamReadings.ritual.contains("hướng Đông"))
    }
}
