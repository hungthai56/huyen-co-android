package vn.hungit.huyenco

import org.junit.Assert.*
import org.junit.Test

class DaiDiecDestinyTest {
    @Test fun completeSeasonTable(){
        val expected=listOf(
            listOf("Mộc","Hỏa","Thổ","Kim","Thủy"),
            listOf("Hỏa","Thổ","Kim","Thủy","Mộc"),
            listOf("Kim","Thủy","Mộc","Hỏa","Thổ"),
            listOf("Thủy","Mộc","Hỏa","Thổ","Kim"))
        val names=listOf("Vượng","Tướng","Tử","Tù","Hưu")
        for(m in 1..12)for(e in DaiDiecDestiny.elements){
            val s=DaiDiecDestiny.season(m,e)
            assertEquals(names[expected[(m-1)/3].indexOf(e)],s.status)
            assertEquals(m%3==0,s.monthElement=="Thổ")
        }
        assertEquals("Tù",DaiDiecDestiny.season(1,"Kim").status)
        assertEquals("Xấu nhì",DaiDiecDestiny.season(1,"Kim").explanation)
        assertEquals("Vượng",DaiDiecDestiny.season(8,"Kim").status)
        assertEquals("Tốt",DaiDiecDestiny.season(8,"Kim").explanation)
    }
    @Test fun nineStarsAndEightLimits(){
        assertEquals(9,DaiDiecDestiny.stars.size)
        assertEquals(9,DaiDiecDestiny.stars.map{it.name}.distinct().size)
        assertEquals(8,DaiDiecDestiny.limits.size)
        assertEquals(8,DaiDiecDestiny.limits.map{it.name}.distinct().size)
        val am=DaiDiecDestiny.stars.first{it.name=="Thái Âm"}
        assertEquals(26,am.ritualDay);assertEquals(7,am.lamps);assertEquals("Vàng",am.paper)
        assertTrue(am.summary.contains("vu oan"))
        val duong=DaiDiecDestiny.stars.first{it.name=="Thái Dương"}
        assertTrue(duong.summary.contains("thuộc Mộc"))
        assertEquals(27,duong.ritualDay)
    }
    @Test fun allSixtyAgeSections(){
        assertEquals((0..59).toList(),DaiDiecDestiny.ages.map{it.index})
        assertEquals("Bế",DaiDiecDestiny.age(0)!!.truc)
        assertEquals("Chấn",DaiDiecDestiny.age(0)!!.palace)
        assertEquals("28–29",DaiDiecDestiny.age(4)!!.pages)
        assertEquals("Ly",DaiDiecDestiny.age(6)!!.palace)
        assertEquals("Nguy",DaiDiecDestiny.age(8)!!.truc)
        assertEquals("Cấn",DaiDiecDestiny.age(12)!!.palace)
        assertEquals("34",DaiDiecDestiny.age(14)!!.pages)
        assertEquals("Khôn",DaiDiecDestiny.age(15)!!.palace)
        assertEquals("35–36",DaiDiecDestiny.age(16)!!.pages)
        assertEquals("Bế",DaiDiecDestiny.age(18)!!.truc)
        assertEquals("Càn",DaiDiecDestiny.age(19)!!.palace)
        assertEquals("Bình",DaiDiecDestiny.age(25)!!.truc)
        assertEquals("Thành",DaiDiecDestiny.age(27)!!.truc)
        assertEquals("Khảm",DaiDiecDestiny.age(28)!!.palace)
        assertEquals("42–43",DaiDiecDestiny.age(28)!!.pages)
        assertEquals("Phá",DaiDiecDestiny.age(31)!!.truc)
        assertEquals("Định",DaiDiecDestiny.age(35)!!.truc)
        assertEquals("47–48",DaiDiecDestiny.age(36)!!.pages)
        assertEquals("Nguy",DaiDiecDestiny.age(41)!!.truc)
        assertEquals("Càn",DaiDiecDestiny.age(42)!!.palace)
        assertEquals("Mãn",DaiDiecDestiny.age(42)!!.truc)
        assertEquals("51–52",DaiDiecDestiny.age(43)!!.pages)
        assertEquals("Khai",DaiDiecDestiny.age(46)!!.truc)
        assertEquals("Khai",DaiDiecDestiny.age(47)!!.truc)
        assertEquals("Phá",DaiDiecDestiny.age(48)!!.truc)
        assertEquals("Chấn",DaiDiecDestiny.age(54)!!.palace)
        assertEquals("60–61",DaiDiecDestiny.age(58)!!.pages)
        assertEquals("Cấn",DaiDiecDestiny.age(59)!!.palace)
        assertEquals("Nguy",DaiDiecDestiny.age(59)!!.truc)
        assertEquals("61",DaiDiecDestiny.age(59)!!.pages)
        assertTrue((0..59).all{DaiDiecDestiny.age(it)!!.summary.isNotBlank()})
        assertNull(DaiDiecDestiny.age(-1))
        assertNull(DaiDiecDestiny.age(60))
    }
}
