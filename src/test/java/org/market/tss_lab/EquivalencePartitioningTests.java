package org.market.tss_lab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EquivalencePartitioningTests {

    @Test //n valid si in echilibru
    void testC1() {
        assertEquals(TssLabApplication.checkNumber(5207L), String.valueOf(7));
    }

    @Test //n valid, dar nu in echilibru
    void testC2(){
        assertEquals(TssLabApplication.checkNumber(13004L), "Numarul nu este in echilibru");

//        //n are numar impar de cifre
//        assertEquals(TssLabApplication.checkNumber(67941L), "Numarul nu este in echilibru");
//
//        //n are numar par de cifre, dar sumele nu sunt egale
//        assertEquals(TssLabApplication.checkNumber(1078L),"Numarul nu este in echilibru");
    }

    @Test //n invalid, conditia n < 10
    void testC3(){
        assertEquals(TssLabApplication.checkNumber(7L),"Numarul este invalid");
    }

    @Test //n invalid, conditia n > 999.999
    void testC4(){
        assertEquals(TssLabApplication.checkNumber(1487123L),"Numarul este invalid");
    }
}



