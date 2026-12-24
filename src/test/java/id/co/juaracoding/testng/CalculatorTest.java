package id.co.juaracoding.testng;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import id.co.juaracoding.util.Calculator;

public class CalculatorTest {

    Calculator calculator;

    @BeforeClass
    public void setUp() {
        calculator = new Calculator();
    }

    @Test(priority = 1)
    public void add_returns_sum_of_two_numbers() {
        int result = calculator.add(2, 3);
        Assert.assertEquals(result, 5);
    }

    @Test(priority = 2)
    public void subtract_returns_difference_of_two_numbers() {
        int result = calculator.subtract(5, 3);
        Assert.assertEquals(result, 2);
    }

    @Test(priority = 3)
    public void multiply_returns_product_of_two_numbers() {
        int result = calculator.multiply(4, 3);
        Assert.assertEquals(result, 12);
    }

    @Test(priority = 4)
    public void divide_returns_quotient_for_valid_divisor() {
        double result = calculator.divide(10, 2);
        Assert.assertEquals(result, 5.0);
    }

    // TEST GAGAL / NEGATIF: Menguji pembagian dengan nol agar melempar
    // IllegalArgumentException
    @Test(priority = 5, expectedExceptions = IllegalArgumentException.class)
    public void divide_throws_exception_for_zero_divisor() {
        calculator.divide(10, 0);
    }

}
