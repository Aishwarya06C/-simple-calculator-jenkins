package com.calculator;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class calTest {
    private final calc calc = new calc();

    @Test
    public void testAdd() { 
        assertEquals(8, calc.add(5, 3)); 
    }

    @Test
    public void testSubtract() { 
        assertEquals(2, calc.subtract(5, 3)); 
    }
}
