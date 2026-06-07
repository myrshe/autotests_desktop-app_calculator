package calculator.tests;

import org.junit.Assert;
import org.junit.Test;

public class AdditionTest extends TestBase {

    @Test
    public void additionTest() {

        app.getCalculator().clear();

        app.getCalculator().clickDigit("1");
        app.getCalculator().plus();
        app.getCalculator().clickDigit("2");
        app.getCalculator().equals();

        String result = app.getCalculator().getResult();

        Assert.assertEquals("3", result);
    }
}