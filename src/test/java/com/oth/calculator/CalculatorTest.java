package com.oth.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    @Test
    public void addition(){
        Calculator calc = new Calculator();
        int result=calc.add(2,4);
        assertEquals(6, result, "2 + 4 must equal 6");
    }
    @Test
    public void division(){
        Calculator calc = new Calculator();
        int result = calc.divide(9,3);
        // assertEquals(6, result, "2 + 4 must equal 6");
        assertEquals(3, result, "9 / 3 must equal 3");
    }
}
