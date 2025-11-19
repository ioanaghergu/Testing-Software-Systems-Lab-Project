package org.market.tss_lab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CauseEffectGraphingTests {

    @Test
    void test(){
        assertEquals(TssLabApplication.checkNumber(6473L), String.valueOf(10));
        assertEquals(TssLabApplication.checkNumber(753L), "Numarul nu este in echilibru");
        assertEquals(TssLabApplication.checkNumber(404L), "Numarul nu este in echilibru");
        assertEquals(TssLabApplication.checkNumber(17L), "Numarul nu este in echilibru");
        assertEquals(TssLabApplication.checkNumber(3L), "Numarul este invalid");
    }
}





