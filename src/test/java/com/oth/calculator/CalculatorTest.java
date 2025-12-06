package com.oth.calculator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private Calculator calc;

    @BeforeEach

    void setUp(){
        calc = new Calculator();
    }

    @AfterEach

    void terdown(){
        calc=null;
    }
    @Test
    public void addition(){
        int result= calc.add(2,4);
        assertEquals(6, result, "2 + 4 must equal 6");
    }
    @Test
    public void division(){
        int result = calc.divide(9,3);
        // assertEquals(6, result, "2 + 4 must equal 6");
        assertEquals(3, result, "9 / 3 must equal 3");
    }
}
