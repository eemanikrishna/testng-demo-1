package org.example;
import org.example.Calculator;
import org.testng.Assert;
import org.testng.annotations.Test;
public class CalculatorTest {
    @Test
    public void testAddition() {
        Calculator calc = new Calculator();
        int result = calc.add(5, 3);
        Assert.assertEquals(result, 8, "Addition result should be 8");
    }

    @Test
    public void testSubtraction() {
        Calculator calc = new Calculator();
        int result = calc.subtract(10, 4);
        Assert.assertEquals(result, 6, "Subtraction result should be 6");
    }
}

