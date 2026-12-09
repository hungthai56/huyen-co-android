package vn.hungit.huyenco

import org.junit.Assert.*
import org.junit.Test

class TamNguonSourceTest {
    @Test fun completePrintedYears(){
        val all=TamNguonBirthCatalog.entries
        assertEquals((1864..2043).toSet(),all.keys)
        assertEquals(180,all.size)
        assertTrue(all.values.all{it.male in 0..7&&it.female in 0..7&&it.birthPalace in 0..7&&it.printedPage in 6..14&&it.lastPrintedPage in it.printedPage..14})
        // Retain printed variants, not the common modern formula.
        assertEquals(6,all.getValue(1992).male)
        assertEquals(7,all.getValue(1992).female)
        assertEquals(1,all.getValue(1990).male)
        assertEquals(4,all.getValue(1990).female)
        assertEquals(4,all.getValue(1983).male)
        assertEquals(7,all.getValue(1983).female)
        assertEquals(4,all.getValue(2001).male)
        assertEquals(7,all.getValue(2001).female)
        assertEquals("Hạ sanh",all.getValue(1984).period)
        assertEquals(3,all.getValue(1984).birthPalace)
        assertEquals("Bế",all.getValue(1984).truc)
        assertNull(TamNguonBirthCatalog.find(1863))
        assertNull(TamNguonBirthCatalog.find(2044))
    }
    @Test fun eightGatesComplete(){
        assertEquals(60,BatMonTravel.count)
        val all=(0..59).map{BatMonTravel.find(it)!!}
        assertEquals(8,all.map{it.gate}.distinct().size)
        assertEquals(21,all.count{it.rank.startsWith("Tốt")})
        assertEquals("Hưu",BatMonTravel.find(0)!!.gate)
        assertEquals("Khai",BatMonTravel.find(12)!!.gate)
        assertNull(BatMonTravel.find(60))
    }
    @Test fun eightPalaceMarriage(){
        for(a in 0..7){
            assertEquals(8,(0..7).map{TamNguonMarriage.compare(a,it).name}.distinct().size)
            for(b in 0..7)assertEquals(TamNguonMarriage.compare(a,b).name,TamNguonMarriage.compare(b,a).name)
        }
        assertEquals("Sanh khí",TamNguonMarriage.compare(0,7).name)
        assertTrue(TamNguonMarriage.compare(7,3).special!!.contains("tuyệt mạng"))
        assertTrue(TamNguonMarriage.compare(0,3).special!!.contains("giao chiến"))
        assertTrue(TamNguonMarriage.branchTaboo(2,5))
        assertFalse(TamNguonMarriage.branchTaboo(0,1))
    }
}
