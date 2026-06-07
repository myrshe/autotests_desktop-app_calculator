package calculator.model;

public class CalculationData {

    private String firstNumber;
    private String secondNumber;

    public CalculationData(String firstNumber, String secondNumber) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
    }

    public String getFirstNumber() {
        return firstNumber;
    }

    public String getSecondNumber() {
        return secondNumber;
    }
}