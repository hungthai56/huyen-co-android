package vn.hungit.huyenco
import org.junit.Assert.*
import org.junit.Test
class FeatureCatalogTest {
    @Test fun uniqueAndReachableRoutes(){
        val items=FeatureCatalog.features
        assertEquals(items.size,items.map{it.route}.distinct().size)
        assertEquals(30,items.size)
        assertTrue(FeatureCatalog.quick.all{FeatureCatalog.find(it)!=null})
        assertEquals(8,items.count{it.route.startsWith("auspicious:")})
        assertEquals(6,items.count{it.route.startsWith("fengshui:")})
    }
    @Test fun searchVietnameseWithoutDiacritics(){
        assertTrue(FeatureCatalog.search("cuoi hoi").any{it.route=="auspicious:WEDDING"})
        assertTrue(FeatureCatalog.search("lo ban").any{it.route=="fengshui:RULER"})
        assertTrue(FeatureCatalog.search("bat tu").any{it.route=="destiny:1"})
        assertTrue(FeatureCatalog.search("luan mang").any{it.route=="classicaldestiny"})
        assertTrue(FeatureCatalog.search("not ruoi").any{it.route=="physiognomy:MOLE"})
        assertTrue(FeatureCatalog.search("zzzzzz").isEmpty())
        assertEquals(FeatureCatalog.features.size,FeatureCatalog.search("").size)
    }
}
