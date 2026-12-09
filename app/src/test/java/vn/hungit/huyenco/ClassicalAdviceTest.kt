package vn.hungit.huyenco

import org.junit.Assert.*
import org.junit.Test

class ClassicalAdviceTest {
    @Test fun sourceCoverage(){
        for(star in DaiDiecDestiny.stars){
            val a=ClassicalAdvice.star(star.name)!!
            assertTrue(a.text.isNotBlank())
            assertTrue(a.source.contains("bài 8"))
        }
        assertTrue(ClassicalAdvice.star("Thái Dương")!!.text.contains("không ỷ"))
        assertTrue(ClassicalAdvice.star("Thổ Tú")!!.text.contains("thi ân tích đức"))
        assertNull(ClassicalAdvice.star("Không có"))
        assertNull(ClassicalAdvice.limit("Tam Kheo"))
        assertTrue(ClassicalAdvice.limit("Thiên La")!!.source.contains("25"))
        assertTrue(ClassicalAdvice.age(14)!!.text.contains("nhân đức"))
        assertTrue(ClassicalAdvice.age(16)!!.source.contains("36"))
        assertTrue(ClassicalAdvice.age(27)!!.text.contains("nhân nghĩa"))
        assertNull(ClassicalAdvice.age(15))
        assertEquals(21,(0..59).count{ClassicalAdvice.age(it)!=null})
        assertTrue(ClassicalAdvice.age(34)!!.text.contains("dằn bớt"))
        assertTrue(ClassicalAdvice.age(41)!!.source.endsWith("50"))
        assertNull(ClassicalAdvice.age(29))
        assertNull(ClassicalAdvice.age(59))
    }
}
