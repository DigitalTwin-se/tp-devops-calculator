package com.eniso;

import com.eniso.hello_world.service.CalculatorService;
import com.eniso.hello_world.service.CalculatorService;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class SoustractionTest {
    private final CalculatorService calculator = new CalculatorService();

    @Test
    public void testSubstraction() {
        assertEquals("6.0", calculator.substraction(10, 4));
        assertEquals("199.0", calculator.substraction(200, 1));
    }

}
