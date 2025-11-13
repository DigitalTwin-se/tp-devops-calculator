package com.eniso;

import com.eniso.hello_world.service.CalculatorService;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DivisionTest {
    private final CalculatorService calculator = new CalculatorService();

    @Test
    public void testDivision() {
        assertEquals("5.0", calculator.division(25, 5));
        assertEquals("10.0", calculator.division(10, 1));
    }
}
