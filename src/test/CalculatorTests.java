package test;

import org.junit.jupiter.api.Test;
import task2.Calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTests {

    private final Calculator add = new Calculator(5, 10, '+');
    private final Calculator sub = new Calculator(5, 10, '-');
    private final Calculator mul = new Calculator(5, 10, '*');
    private final Calculator div = new Calculator(10, 5, '/');

    // Addition
    @Test
    void testAdditionEvaluate() {
        assertEquals(15, add.evaluate(), 0.001);
    }

    @Test
    void testAdditionWithZero() {
        assertEquals(5, new Calculator(5, 0, '+').evaluate(), 0.001);
    }

    @Test
    void testAdditionFractions() {
        assertEquals(0.3, new Calculator(0.1, 0.2, '+').evaluate(), 0.001);
    }

    // Subtraction
    @Test
    void testSubtractionEvaluate() {
        assertEquals(-5, sub.evaluate(), 0.001);
    }

    @Test
    void testSubtractionNegatives() {
        assertEquals(1, new Calculator(-2, -3, '-').evaluate(), 0.001);
    }

    @Test
    void testSubtractionFractions() {
        assertEquals(5.25, new Calculator(7.5, 2.25, '-').evaluate(), 0.001);
    }

    // Multiplication
    @Test
    void testMultiplicationEvaluate() {
        assertEquals(50, mul.evaluate(), 0.001);
    }

    @Test
    void testMultiplicationByZero() {
        assertEquals(0, new Calculator(12345.67, 0, '*').evaluate(), 0.001);
    }

    @Test
    void testMultiplicationMixedSigns() {
        assertEquals(-10, new Calculator(-4, 2.5, '*').evaluate(), 0.001);
    }

    // Division
    @Test
    void testDivisionEvaluate() {
        assertEquals(2, div.evaluate(), 0.001);
    }

    @Test
    void testDivisionZeroNumerator() {
        assertEquals(0, new Calculator(0, 5, '/').evaluate(), 0.001);
    }

    @Test
    void testDivisionMixedSigns() {
        assertEquals(-3, new Calculator(-9, 3, '/').evaluate(), 0.001);
    }

    @Test
    void testDivisionFractions() {
        assertEquals(3.5, new Calculator(7, 2, '/').evaluate(), 0.001);
    }

    // Invalid scenarios
    @Test
    void testDivisionByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Calculator(1, 0, '/'));
    }

    @Test
    void testInvalidOperatorThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Calculator(1, 2, '%'));
    }

    @Test
    void testWhitespaceOperatorThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Calculator(1, 2, ' '));
    }
}
