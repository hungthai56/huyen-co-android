package vn.hungit.huyenco

import org.junit.Assert.*
import org.junit.Test

class TamNguonAnnualTest {
    @Test fun printedAgeBoundsAndPairedLimits(){
        for(male in listOf(true,false)){
            assertEquals(81,(0..100).count{TamNguonAnnual.star(it,male)!=null})
            assertEquals(79,(0..100).count{TamNguonAnnual.limit(it,male)!=null})
            assertNull(TamNguonAnnual.star(9,male))
            assertNull(TamNguonAnnual.star(91,male))
            assertNull(TamNguonAnnual.limit(89,male))
        }
        assertEquals("La Hầu",TamNguonAnnual.star(19,true))
        assertEquals("Kế Đô",TamNguonAnnual.star(19,false))
        assertEquals("Tam Kheo",TamNguonAnnual.limit(19,true))
        assertEquals("Tam Kheo",TamNguonAnnual.limit(20,true))
        assertEquals("Ngũ Mộ",TamNguonAnnual.limit(29,false))
        assertEquals("Ngũ Mộ",TamNguonAnnual.limit(30,false))
        assertEquals("Địa Võng",TamNguonAnnual.limit(69,true))
        assertEquals("Địa Võng",TamNguonAnnual.limit(70,true))
        assertEquals("Thiên La",TamNguonAnnual.limit(88,false))
        assertTrue(TamNguonAnnual.variant("Kế Đô")!!.description.contains("22"))
    }
    @Test fun constructionRelations(){
        assertEquals(12,ConstructionTruc.names.distinct().size)
        assertEquals("Hỏa",ConstructionTruc.element("Phá"))
        assertEquals("Kim",ConstructionTruc.element("Thành"))
        assertEquals("Mộc",ConstructionTruc.element("Trừ"))
        assertEquals("Thổ",ConstructionTruc.element("Mãn"))
        assertEquals("Thủy",ConstructionTruc.element("Nguy"))
        assertEquals(ConstructionTruc.Relation.RIDGE_OVERCOMES,ConstructionTruc.compare("Phá","Thành"))
        assertEquals(ConstructionTruc.Relation.PURLIN_OVERCOMES,ConstructionTruc.compare("Thành","Phá"))
        assertEquals(ConstructionTruc.Relation.RIDGE_GROWS,ConstructionTruc.compare("Phá","Mãn"))
        assertEquals(ConstructionTruc.Relation.SAME,ConstructionTruc.compare("Chấp","Phá"))
        assertNull(ConstructionTruc.compare("Không rõ","Phá"))
        for(a in ConstructionTruc.names)for(b in ConstructionTruc.names)assertNotNull(ConstructionTruc.compare(a,b))
    }
    @Test fun originalHouseAgeLists(){
        assertEquals(setOf(7,8,16,25,26,37,38,55),TamNguonAnnual.exemptBirthIndices)
        assertEquals(19,TamNguonAnnual.listedAges.size)
        assertTrue(45 in TamNguonAnnual.listedAges)
        assertFalse(43 in TamNguonAnnual.listedAges)
        assertFalse(38 in TamNguonAnnual.listedAges)
        for(b in 0..11)assertEquals(3,TamNguonAnnual.tamTaiYears(b).distinct().size)
        assertEquals(listOf(2,3,4),TamNguonAnnual.tamTaiYears(0))
        assertEquals(listOf(11,0,1),TamNguonAnnual.tamTaiYears(5))
        assertEquals(listOf(8,9,10),TamNguonAnnual.tamTaiYears(6))
        assertEquals(listOf(5,6,7),TamNguonAnnual.tamTaiYears(11))
    }
}
