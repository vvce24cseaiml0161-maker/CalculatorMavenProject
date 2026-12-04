
package com.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatorTest {

    Calculator cal = new Calculator();

    @Test
    public void testAddition() {
        int result = cal.add(20, 10);
        Assert.assertEquals(result, 30);
        System.out.println("Addition Test Passed");
    }

    @Test
    public void testSubtraction() {
        int result = cal.subtract(20, 10);
        Assert.assertEquals(result, 10);
        System.out.println("Subtraction Test Passed");
    }

    @Test
    public void testMultiplication() {
        int result = cal.multiply(20, 10);
        Assert.assertEquals(result, 200);
        System.out.println("Multiplication Test Passed");
    }

    @Test
    public void testDivision() {
        double result = cal.divide(20, 10);
        Assert.assertEquals(result, 2.0);
        System.out.println("Division Test Passed");
    }

    @Test
    public void testDivideByZero() {
        Assert.expectThrows(
            ArithmeticException.class,
            () -> cal.divide(20, 0)
        );
        System.out.println("Divide By Zero Test Passed");
    }
}
