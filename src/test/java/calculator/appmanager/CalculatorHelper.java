package calculator.appmanager;

import calculator.helpers.HelperBase;

public class CalculatorHelper extends HelperBase {

    public CalculatorHelper(AppManager manager) {
        super(manager);
    }

    public void clickDigit(String digit) {

        driver.findElementByAccessibilityId(
                "num" + digit + "Button"
        ).click();
    }

    public void plus() {

        driver.findElementByAccessibilityId(
                "plusButton"
        ).click();
    }

    public void equals() {

        driver.findElementByAccessibilityId(
                "equalButton"
        ).click();
    }

    public void clear() {

        driver.findElementByAccessibilityId(
                "clearButton"
        ).click();
    }

    public String getResult() {

        String result = driver
                .findElementByAccessibilityId("CalculatorResults")
                .getText();

        return result
                .replace("Отображать как", "")
                .replace("Display is", "")
                .trim();
    }
    public void minus() {
        driver.findElementByAccessibilityId("minusButton").click();
    }
    public void subtraction(String a, String b) {

        clickDigit(a);
        minus();
        clickDigit(b);
        equals();
    }
}