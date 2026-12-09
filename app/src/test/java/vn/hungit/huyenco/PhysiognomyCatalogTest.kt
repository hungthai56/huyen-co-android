package vn.hungit.huyenco

import org.junit.Assert.*
import org.junit.Test

class PhysiognomyCatalogTest {
    @Test fun classicalFaceSystems(){
        val kinds=PhysiognomyCatalog.MapKind.entries
        assertEquals(listOf(13,12,5,3),kinds.map{PhysiognomyCatalog.points(it).size})
        kinds.forEach{kind->
            val points=PhysiognomyCatalog.points(kind)
            assertEquals(points.size,points.map{it.id}.distinct().size)
            assertTrue(points.all{it.x in 0f..1f && it.y in 0f..1f && it.pdfPage in 4..76})
        }
        val m=PhysiognomyCatalog.points(PhysiognomyCatalog.MapKind.MOUNTAINS)
        assertTrue(m.first{it.id=="dong"}.x>m.first{it.id=="tay"}.x)
    }
    @Test fun completePalmNumberIndex(){
        val entries=PhysiognomyCatalog.palms
        assertEquals((1..72).toList(),entries.map{it.number})
        assertEquals(listOf(46,47,48,49,50,51),entries.map{it.pdfPage}.distinct())
        assertEquals(46,entries.first().pdfPage)
        assertEquals(51,entries.last().pdfPage)
    }
    @Test fun chapterLinksAndSearch(){
        val topics=PhysiognomyCatalog.topics
        assertEquals(topics.size,topics.map{it.id}.distinct().size)
        assertTrue(topics.all{it.pdfPage in 3..76 && it.printedEnd>=it.printedStart && it.printedEnd<=126})
        assertEquals(33,topics.first{it.id=="moles"}.pdfPage)
        assertEquals(46,topics.first{it.id=="palmlines"}.pdfPage)
        assertTrue(PhysiognomyCatalog.matches("nhon trung","Nhơn-trung"))
        assertTrue(PhysiognomyCatalog.matches("dien trach","Điền-trạch"))
        assertFalse(PhysiognomyCatalog.matches("mắt rồng","Coi tướng tay"))
    }
}
