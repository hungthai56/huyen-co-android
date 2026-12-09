package vn.hungit.huyenco

import org.junit.Assert.*
import org.junit.Test

class DaiDiecWeightTest {
    private fun cc(stem:Int,branch:Int)=(0..59).first{it%10==stem&&it%12==branch}
    @Test fun printedExample(){
        // Bài 7, printed p14: Bính Thân, month 6, day 28, Sửu hour.
        val w=DaiDiecWeight.weight(cc(2,8),6,28,1)!!
        assertEquals(listOf(5,16,8,6),listOf(w.year,w.month,w.day,w.hour))
        assertEquals(35,w.total)
        assertEquals(17,DaiDiecWeight.reading(35)!!.printedPage)
    }
    @Test fun preserveDifferentPrintedValues(){
        val expected=mapOf(cc(5,1) to (8 to 7),cc(9,1) to (5 to 7),cc(1,3) to (8 to 9),cc(9,11) to (7 to 6))
        for(i in 0..59){
            val a=ClassicEngine.weight(i,1,1,0).year
            val b=DaiDiecWeight.weight(i,1,1,0)!!.year
            assertEquals(expected[i]?: (a to a),a to b)
        }
        assertEquals(6,DaiDiecWeight.weight(0,1,1,4)!!.hour)
        assertEquals(9,DaiDiecWeight.weight(0,1,1,10)!!.hour)
        assertEquals(9,ClassicEngine.weight(0,1,1,4).hour)
        assertEquals(6,ClassicEngine.weight(0,1,1,10).hour)
        assertNull(DaiDiecWeight.weight(0,6,16,0,true))
    }
    @Test fun fiftyReadingsAndRange(){
        assertEquals(50,DaiDiecWeight.count)
        for(i in 22..71){
            val r=DaiDiecWeight.reading(i)!!
            assertEquals(i,r.total)
            assertTrue(r.summary.isNotBlank())
            assertTrue(r.printedPage in 16..21)
            assertEquals(r.printedPage+1,r.pdfPage)
        }
        assertNull(DaiDiecWeight.reading(21))
        assertNull(DaiDiecWeight.reading(72))
        assertTrue(DaiDiecWeight.reading(24)!!.summary.contains("Phước lộc nhiều"))
        assertTrue(DaiDiecWeight.reading(39)!!.summary.contains("tuổi muộn"))
        assertTrue(DaiDiecWeight.reading(70)!!.summary.contains("chẳng nhàn"))
    }
    @Test fun exhaustiveTable(){
        var missing=0
        var min=Int.MAX_VALUE
        var max=0
        for(y in 0..59)for(m in 1..12)for(d in 1..30)for(h in 0..11){
            val n=DaiDiecWeight.weight(y,m,d,h)!!.total
            min=minOf(min,n)
            max=maxOf(max,n)
            if(DaiDiecWeight.reading(n)==null)missing++
        }
        assertEquals(21,min)
        assertEquals(71,max)
        assertEquals(72,missing)
    }
}
