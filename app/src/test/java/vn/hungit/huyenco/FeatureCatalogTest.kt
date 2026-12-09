package vn.hungit.huyenco
import org.junit.Assert.*
import org.junit.Test
class FeatureCatalogTest {
    @Test fun activeRoutesOnly(){
        val items=FeatureCatalog.features
        assertEquals(items.size,items.map{it.route}.distinct().size)
        assertEquals(17,items.size)
        assertTrue(FeatureCatalog.quick.all{FeatureCatalog.find(it)!=null})
        assertEquals(3,items.count{it.route.startsWith("auspicious:")})
        assertEquals(4,items.count{it.route.startsWith("fengshui:")})
        listOf("source","destiny:0","destiny:1","physiognomy:FACE","physiognomy:PALM","physiognomy:MOLE","physiognomy:INDEX","fengshui:RULER","fengshui:NAP","auspicious:HOUSE","auspicious:BUSINESS","auspicious:VEHICLE","auspicious:CONTRACT","auspicious:GENERAL").forEach{assertNull(it,FeatureCatalog.find(it))}
    }
    @Test fun searchVietnameseWithoutDiacritics(){
        assertTrue(FeatureCatalog.search("cuoi hoi").any{it.route=="auspicious:WEDDING"})
        assertTrue(FeatureCatalog.search("luan mang").any{it.route=="classicaldestiny"})
        assertFalse(FeatureCatalog.search("lo ban").any{it.route=="fengshui:RULER"})
        assertFalse(FeatureCatalog.search("bat tu").any{it.route.startsWith("destiny:")})
        assertFalse(FeatureCatalog.search("not ruoi").any{it.route.startsWith("physiognomy:")})
        assertTrue(FeatureCatalog.search("zzzzzz").isEmpty())
        assertEquals(FeatureCatalog.features.size,FeatureCatalog.search("").size)
    }
    @Test fun coverageInventory(){
        assertEquals(10,ClassicalCoverage.sources.size)
        assertEquals(10,ClassicalCoverage.sources.map{it.name}.distinct().size)
        assertTrue(ClassicalCoverage.sources.all{it.pending.isNotEmpty()})
        assertTrue(ClassicalCoverage.unavailable.any{it.first.contains("Giải mộng")})
        assertTrue(ClassicalCoverage.unavailable.any{it.first.contains("Nhân tướng")})
    }
}
