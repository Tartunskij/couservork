package couservork.calculator.exception;

public class DivisionByZeroException extends CalculatorException {
    public DivisionByZeroException() {
        super("Деление на ноль недопустимо");
    }

    public DivisionByZeroException(String expression) {
        super("Деление на ноль в выражении: " + expression);
    }
}