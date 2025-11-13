package com.eniso;

import com.eniso.hello_world.service.CalculatorService;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MultiplicationTest {
    private final CalculatorService calculator = new CalculatorService();

    @Test
    public void testMultiplication() {
        assertEquals("40.0", calculator.multiplication(10, 4));
        assertEquals("200.0", calculator.multiplication(200, 1));
        assertEquals("0.0", calculator.multiplication(5, 0));
    }
}
