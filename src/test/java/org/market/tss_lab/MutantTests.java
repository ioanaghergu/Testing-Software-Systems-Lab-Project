package org.market.tss_lab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MutantTests {

    @Test //mutant ne-echivalent omorat de test
    void test1(){
        assertEquals( "Numarul nu este in echilibru", TssLabApplication.checkNumber(13004L));
    }


    @Test //mutant ne-echivalent care trece testul
    void test2(){
        assertEquals(String.valueOf(7), TssLabApplication.checkNumber(5207L));
    }
}



