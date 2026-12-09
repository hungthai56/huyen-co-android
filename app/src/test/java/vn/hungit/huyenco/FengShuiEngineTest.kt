package vn.hungit.huyenco

import java.math.BigDecimal
import org.junit.Assert.*
import org.junit.Test

class FengShuiEngineTest {
    @Test fun napAmCycle(){
        val all=(0..59).map{FengShuiEngine.napAm(it)}
        assertEquals(30,all.distinct().size)
        for(i in 0..29)assertEquals(all[i*2],all[i*2+1])
        assertEquals("Hải Trung Kim",all[0].name)
        assertEquals("Đại Hải Thủy",all[59].name)
        assertEquals("Lộ Bàng Thổ",FengShuiEngine.napAm(VietCalendar.yearIndex(1990)).name)
    }
    @Test fun palaceAcrossCentury(){
        val male=FengShuiEngine.Sex.MALE
        val female=FengShuiEngine.Sex.FEMALE
        assertEquals("Khảm",FengShuiEngine.palace(1900,male).name)
        assertEquals("Cấn",FengShuiEngine.palace(1900,female).name)
        assertEquals("Khôn",FengShuiEngine.palace(1995,male).name)
        assertEquals("Khảm",FengShuiEngine.palace(1995,female).name)
        assertEquals("Ly",FengShuiEngine.palace(2000,male).name)
        assertEquals("Càn",FengShuiEngine.palace(2000,female).name)
        assertEquals("Khảm",FengShuiEngine.palace(2008,male).name)
        val p=(1900..2099).flatMap{y->FengShuiEngine.Sex.entries.map{FengShuiEngine.palace(y,it)}}.distinct()
        assertEquals(8,p.size)
        p.forEach{a->
            val directions=FengShuiEngine.directions(a)
            assertEquals(8,directions.size)
            assertEquals(4,directions.values.count{it.good})
            assertEquals(FengShuiEngine.Fortune.PHUC,FengShuiEngine.pairFortune(a,a))
            p.forEach{b->assertEquals(FengShuiEngine.pairFortune(a,b),FengShuiEngine.pairFortune(b,a))}
        }
    }
    @Test fun houseAgeAndTamTai(){
        val a=FengShuiEngine.houseAge(1990,2026)
        assertEquals(37,a.age);assertEquals("Kim Lâu Thân",a.kimLau);assertEquals(3,a.hoangOc)
        assertFalse(a.tamTai)
        val b=FengShuiEngine.houseAge(1991,2026)
        assertTrue(b.tamTai)
        assertEquals(0,FengShuiEngine.houseAge(2000,2009).hoangOc)
        assertEquals(1,FengShuiEngine.houseAge(2000,2019).hoangOc)
        assertEquals(5,FengShuiEngine.houseAge(2000,2023).hoangOc)
    }
    @Test fun rulerExactBoundaries(){
        val r=FengShuiEngine.Ruler.CLEAR
        fun at(s:String)=FengShuiEngine.ruler(BigDecimal(s),r)
        assertEquals("Quý nhân",at("65.24999").name)
        assertEquals("Hiểm họa",at("65.25").name)
        assertEquals("Quý nhân",at("522").name)
        assertEquals("Nhân lộc",at("810").name)
        assertTrue(at("810").good)
        assertEquals("Bệnh",FengShuiEngine.ruler(BigDecimal("53.625"),FengShuiEngine.Ruler.SOLID).name)
        assertEquals("Hại",FengShuiEngine.ruler(BigDecimal("38.8"),FengShuiEngine.Ruler.ALTAR).name)
    }
    @Test fun directionBoundariesAndRelations(){
        assertEquals(FengShuiEngine.Direction.N,FengShuiEngine.direction(359.9))
        assertEquals(FengShuiEngine.Direction.NE,FengShuiEngine.direction(22.5))
        assertEquals(FengShuiEngine.Direction.N,FengShuiEngine.direction(-1.0))
        assertEquals("Mộc sinh Hỏa",FengShuiEngine.elementRelation("Mộc","Hỏa"))
        assertTrue(FengShuiEngine.compare(0,1).any{it.detail.startsWith("Lục hợp")})
        assertTrue(FengShuiEngine.compare(0,6).any{it.detail=="Lục xung"})
    }
}
