package org.market.tss_lab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ModifiedConditionTests {

    @Test
    void testD1(){
        assertEquals(TssLabApplication.checkNumber(4L), "Numarul este invalid");
        assertEquals(TssLabApplication.checkNumber(2984567L), "Numarul este invalid");
        assertEquals(TssLabApplication.checkNumber(6648L), String.valueOf(12));
    }

    @Test
    void testD2(){
        assertEquals(TssLabApplication.checkNumber(636438L), String.valueOf(15));
        assertEquals(TssLabApplication.checkNumber(27L), "Numarul nu este in echilibru");
        assertEquals(TssLabApplication.checkNumber(505L), "Numarul nu este in echilibru");
    }

    @Test
    void testD3(){
        assertEquals(TssLabApplication.checkNumber(44L), String.valueOf(4));

        assertEquals(TssLabApplication.checkNumber(17L), "Numarul nu este in echilibru");

    }


    @Test
    void testD4(){
        assertEquals(TssLabApplication.computeSum(""), 0); }
}

