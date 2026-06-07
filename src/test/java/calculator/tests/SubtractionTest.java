package calculator.tests;

import org.junit.Assert;
import org.junit.Test;

public class SubtractionTest extends TestBase {

    @Test
    public void subtractionTest() {

        app.getCalculator().clear();

        app.getCalculator().subtraction("9", "4");

        String result = app.getCalculator().getResult();

        Assert.assertEquals("5", result);
    }
}