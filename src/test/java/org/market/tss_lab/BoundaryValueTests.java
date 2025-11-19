package org.market.tss_lab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BoundaryValueTests {

    @Test
    void test() {
        assertEquals(TssLabApplication.checkNumber(9L), "Numarul este invalid");
        assertEquals(TssLabApplication.checkNumber(10L), "Numarul nu este in echilibru");
        assertEquals(TssLabApplication.checkNumber(11L), String.valueOf(1));
        assertEquals(TssLabApplication.checkNumber(999999L), String.valueOf(27));
        assertEquals(TssLabApplication.checkNumber(1000000L), "Numarul este invalid");
    }
}


