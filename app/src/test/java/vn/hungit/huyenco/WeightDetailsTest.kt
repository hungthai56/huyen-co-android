package vn.hungit.huyenco
import org.junit.Assert.*
import org.junit.Test
class WeightDetailsTest{
    @Test fun allEntriesAndMissingValues(){
        for(second in listOf(false,true)){
            assertEquals(50,WeightDetails.count(second))
            for(n in 22..71){
                val d=WeightDetails.find(n,second)!!
                assertTrue(listOf(d.trajectory,d.livelihood,d.family,d.counsel).any{!it.isNullOrBlank()})
            }
            assertNull(WeightDetails.find(21,second))
            assertNull(WeightDetails.find(72,second))
        }
    }
    @Test fun preserveSourceDifferences(){
        assertTrue(WeightDetails.find(38)!!.trajectory!!.contains("36 tuổi"))
        assertTrue(WeightDetails.find(39)!!.livelihood!!.contains("hóa không"))
        assertTrue(WeightDetails.find(39,true)!!.trajectory!!.contains("tuổi muộn"))
        assertTrue(WeightDetails.find(39,true)!!.counsel!!.contains("siêng năng"))
        assertTrue(WeightDetails.find(68)!!.trajectory!!.contains("mười năm"))
        assertNull(WeightDetails.find(36)!!.counsel)
        assertTrue(WeightDetails.find(65,true)!!.counsel!!.contains("Bền chí"))
    }
}
