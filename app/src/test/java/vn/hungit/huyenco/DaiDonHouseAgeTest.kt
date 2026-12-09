package vn.hungit.huyenco

import org.junit.Assert.*
import org.junit.Test

class DaiDonHouseAgeTest {
    @Test fun explicitKimLauPositions(){
        val expected=mapOf(10 to "Khôn",20 to "Đoài",30 to "Càn",40 to "Khảm",50 to "Cung trung",60 to "Cấn",70 to "Chấn",80 to "Tốn",90 to "Ly")
        for((age,palace) in expected) assertEquals(palace,DaiDonHouseAge.kimLau(age)!!.palace)
        assertEquals("Nhứt Kim Lâu Thân",DaiDonHouseAge.kimLau(10)!!.meaning)
        assertEquals("Nhì Kim Lâu Thê",DaiDonHouseAge.kimLau(30)!!.meaning)
        assertEquals("Tam Kim Lâu Tử",DaiDonHouseAge.kimLau(60)!!.meaning)
        assertEquals("Tứ Kim Lâu Lục Súc",DaiDonHouseAge.kimLau(80)!!.meaning)
        for(age in listOf(19,28,37,46,56))assertEquals("Đoài",DaiDonHouseAge.kimLau(age)!!.palace)
        for(age in listOf(25,35,45,55,65,75))assertEquals("Cung trung",DaiDonHouseAge.kimLau(age)!!.palace)
        assertNull(DaiDonHouseAge.kimLau(31))
        assertNull(DaiDonHouseAge.kimLau(100))
    }
    @Test fun printedKhoanOcExamplesAndConflict(){
        for(age in listOf(19,28,37,46))assertEquals("Tứ tấn tài",DaiDonHouseAge.hoanOc(age)!!.name)
        val examples=mapOf(45 to "Tam địa sát",50 to "Ngũ thọ tử",65 to "Ngũ thọ tử",75 to "Lục khoan ốc",56 to "Ngũ thọ tử")
        for((age,name) in examples){
            assertEquals(name,DaiDonHouseAge.hoanOc(age)!!.name)
            assertNotNull(DaiDonHouseAge.hoanOc(age)!!.exception)
        }
        assertTrue(DaiDonHouseAge.hoanOc(50)!!.exception!!.contains("cất được"))
        assertTrue(DaiDonHouseAge.hoanOc(56)!!.exception!!.contains("Tứ tấn tài"))
        assertNull(DaiDonHouseAge.hoanOc(9))
        assertNull(DaiDonHouseAge.hoanOc(100))
    }
    @Test fun distinctRitualSources(){
        assertEquals(9,TamNguonRitualDetails.rows.map{it.star}.distinct().size)
        assertTrue(DaiDiecDestiny.stars.all{TamNguonRitualDetails.find(it.name)!=null})
        assertEquals("Tây",TamNguonRitualDetails.find("Thổ Tú")!!.direction)
        assertEquals("Vàng",TamNguonRitualDetails.find("Thái Dương")!!.paper)
        assertEquals(22,TamNguonRitualDetails.find("Kế Đô")!!.lamps)
        assertTrue(TamNguonRitualDetails.find("Vân Hớn")!!.months.contains("Tháng Hai"))
        assertTrue(TamNguonRitualDetails.preparation.contains("không cần bài vị"))
        assertNull(TamNguonRitualDetails.find("Không rõ"))
    }
}
