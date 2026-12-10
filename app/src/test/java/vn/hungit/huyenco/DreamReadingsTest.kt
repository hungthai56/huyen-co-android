package vn.hungit.huyenco

import org.junit.Assert.*
import org.junit.Test

class DreamReadingsTest {
    @Test fun firstTwentyOneGroupsHaveStableRecords(){
        assertEquals(757,DreamReadings.entries.size)
        assertEquals(66,DreamReadings.byGroup(1).size)
        assertEquals(56,DreamReadings.byGroup(2).size)
        assertEquals((1..757).toList(),DreamReadings.entries.map{it.id})
        assertTrue(DreamReadings.entries.all{it.printedPage in 125..142 && it.scene.isNotBlank() && it.reading.isNotBlank()})
        assertEquals(29,DreamReadings.byGroup(3).size)
        assertEquals(50,DreamReadings.byGroup(4).size)
        assertEquals(39,DreamReadings.byGroup(5).size)
        assertEquals(27,DreamReadings.byGroup(6).size)
        assertEquals(54,DreamReadings.byGroup(7).size)
        assertEquals(52,DreamReadings.byGroup(8).size)
        assertEquals(25,DreamReadings.byGroup(9).size)
        assertEquals(24,DreamReadings.byGroup(10).size)
        assertEquals(57,DreamReadings.byGroup(11).size)
        assertEquals(29,DreamReadings.byGroup(12).size)
        assertEquals(16,DreamReadings.byGroup(13).size)
        assertEquals(22,DreamReadings.byGroup(14).size)
        assertEquals(39,DreamReadings.byGroup(15).size)
        assertEquals(14,DreamReadings.byGroup(16).size)
        assertEquals(42,DreamReadings.byGroup(17).size)
        assertEquals(30,DreamReadings.byGroup(18).size)
        assertEquals(22,DreamReadings.byGroup(19).size)
        assertEquals(36,DreamReadings.byGroup(20).size)
        assertEquals(28,DreamReadings.byGroup(21).size)
        assertEquals((1..21).toSet(),DreamReadings.coveredGroups)
        assertTrue(DreamReadings.byGroup(22).isEmpty())
    }
    @Test fun lookupRequiresSpecificScenario(){
        val red=DreamReadings.search("cau vong do").single()
        val black=DreamReadings.search("mơ thấy cầu vồng đen").single()
        assertTrue(red.reading.contains("tốt lành"))
        assertTrue(black.reading.contains("hung dữ"))
        assertEquals(126,black.printedPage)
        assertTrue(DreamReadings.search("cây khô",1).isEmpty())
        assertTrue(DreamReadings.search("cay kho",2).size>=2)
        assertTrue(DreamReadings.search("cá",1).isEmpty())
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
    @Test fun preserveSeasonAndSourceGroup(){
        val matches=DreamReadings.search("cua nha doi moi")
        val doors=matches.filter{it.scene=="Cửa nhà đổi mới"}
        assertEquals(doors,matches.take(2))
        assertEquals(listOf(7,8),doors.map{it.group})
        assertTrue(doors[0].reading.contains("trùng hưng"))
        assertTrue(doors[1].reading.contains("sinh con"))
        val money=DreamReadings.byGroup(9).single{it.scene=="Thấy tiền"}
        assertTrue(money.reading.contains("Xuân và Hạ thì tốt"))
        assertTrue(money.reading.contains("Thu và Đông thì xấu"))
        assertTrue(DreamReadings.search("lay nuoc trong gieng",8).single().reading.contains("cát lẫn hung"))
        assertTrue(DreamReadings.search("gieng kho can",8).single().reading.contains("tiêu tán"))
        assertTrue(DreamReadings.search("guong vo",10).single().reading.contains("ly biệt"))
        assertTrue(DreamReadings.search("kim chi",10).single().reading.contains("mọi việc thành"))
    }
    @Test fun preserveHouseholdTravelAndFoodConditions(){
        fun exact(group:Int,scene:String)=DreamReadings.byGroup(group).single{it.scene==scene}
        assertTrue(exact(11,"Thấy thùng đựng nước").reading.contains("đại cát"))
        assertTrue(exact(11,"Thấy thùng không nước").reading.contains("đại hung"))
        assertTrue(exact(11,"Đổi chiếu").reading.contains("vô thì tốt, ra thì xấu"))
        assertEquals("Xe đi",DreamReadings.search("xe di",12).first().scene)
        assertTrue(exact(12,"Xe đi").reading.contains("thuận lợi"))
        assertTrue(exact(12,"Xe chẳng đi").reading.contains("chẳng xong"))
        assertTrue(exact(13,"Sửa sang cầu cống").reading.contains("thuận hòa"))
        assertTrue(exact(14,"Vợ chồng cãi lộn").reading.contains("tật bệnh"))
        assertTrue(exact(14,"Vợ chồng đánh lộn").reading.contains("hòa hiệp"))
        assertTrue(exact(15,"Ăn thịt sống hoặc chín").reading.contains("sống là xấu, thịt chín là tốt"))
        assertTrue(exact(15,"Ăn bánh bột").reading.contains("ly tán"))
        assertTrue(exact(15,"Thấy bánh bột chưa ăn").reading.contains("tức khí"))
        assertTrue(exact(16,"Trên mồ mọc cây").reading.contains("cây gãy"))
        assertEquals(139,exact(16,"Người chết ra ngoài quan tài").printedPage)
    }
    @Test fun preserveStudyMusicAndJusticeConditions(){
        fun exact(group:Int,scene:String)=DreamReadings.byGroup(group).single{it.scene==scene}
        assertTrue(exact(17,"Người lấy bút của mình").reading.contains("thụt lùi"))
        assertTrue(exact(17,"Người khác đưa bút").reading.contains("tiến triển"))
        assertTrue(exact(17,"Được cuốn nhật lịch").reading.contains("Hoàng giáp"))
        assertEquals(140,exact(17,"Dây cung khó lên").printedPage)
        assertTrue(exact(18,"Trong nhà vui vẻ").reading.contains("tốt lành"))
        assertTrue(exact(18,"Trên thềm hát vui").reading.contains("việc tang"))
        assertTrue(exact(18,"Người bệnh đứng dậy").reading.contains("không phải căn cứ tiên lượng"))
        assertTrue(exact(19,"Thấy thần Phật trên thềm").reading.contains("đại cát"))
        assertTrue(exact(19,"Thấy thần Phật chẳng thành hàng").reading.contains("đại hung"))
        assertTrue(exact(20,"Mơ tự sát").reading.contains("không luận cát hung"))
        assertTrue(exact(21,"Gông khóa hư gãy").reading.contains("tiêu tan"))
        assertTrue(exact(21,"Gông khóa vào nhà").reading.contains("rất xấu"))
        assertEquals("Người khác đưa bút",DreamReadings.search("nguoi khac dua but",17).first().scene)
    }
    @Test fun sourceGuidanceRetainsConditions(){
        assertTrue(DreamReadings.advice.contains("mơ tưởng"))
        assertTrue(DreamReadings.advice.contains("không thể máy móc"))
        assertTrue(DreamReadings.ethics.contains("Tân Tự"))
        assertTrue(DreamReadings.ritual.contains("hướng Đông"))
    }
}
