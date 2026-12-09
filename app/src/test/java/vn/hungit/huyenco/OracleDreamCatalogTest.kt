package vn.hungit.huyenco

import org.junit.Assert.*
import org.junit.Test

class OracleDreamCatalogTest {
    @Test fun allOrderedCombinations(){
        val entries=OracleCatalog.entries
        assertEquals(125,entries.size)
        assertEquals(125,entries.map{it.colors}.distinct().size)
        assertEquals((1..125).toList(),entries.map{it.number})
        assertTrue(entries.all{it.pdfPage in 7..85})
        assertTrue(entries.zipWithNext().all{(a,b)->a.printedPage<=b.printedPage})
        for(a in 0..4)for(b in 0..4)for(c in 0..4){
            val e=OracleCatalog.find(listOf(a,b,c))
            assertNotNull(e)
            assertEquals(e,OracleCatalog.byNumber(e!!.number))
        }
        assertNull(OracleCatalog.find(listOf(0,1)))
        assertNull(OracleCatalog.byNumber(126))
    }
    @Test fun printedTableOrderAndPages(){
        assertEquals(3,OracleCatalog.find(listOf(0,0,2))!!.number)
        assertEquals(26,OracleCatalog.find(listOf(1,1,1))!!.number)
        assertEquals(31,OracleCatalog.find(listOf(1,0,1))!!.number)
        assertEquals(51,OracleCatalog.find(listOf(2,2,2))!!.number)
        assertEquals(119,OracleCatalog.find(listOf(4,2,2))!!.number)
        assertEquals(125,OracleCatalog.find(listOf(4,3,3))!!.number)
        assertEquals(7,OracleCatalog.byNumber(1)!!.pdfPage)
        assertEquals(82,OracleCatalog.byNumber(119)!!.pdfPage)
        assertEquals(85,OracleCatalog.byNumber(125)!!.pdfPage)
    }
    @Test fun dreamTopicsAndQueries(){
        assertEquals((1..27).toList(),DreamCatalog.topics.map{it.number})
        assertTrue(DreamCatalog.topics.all{it.pdfPage in 3..25})
        assertEquals(27,DreamCatalog.search("").size)
        assertTrue(DreamCatalog.search("Tôi mơ thấy rắn").any{it.number==25})
        assertTrue(DreamCatalog.search("rụng răng").any{it.number==3})
        assertTrue(DreamCatalog.search("rụng rang").any{it.number==3})
        assertTrue(DreamCatalog.search("mưa").any{it.number==1})
        assertTrue(DreamCatalog.search("zzzzzz").isEmpty())
    }
}
