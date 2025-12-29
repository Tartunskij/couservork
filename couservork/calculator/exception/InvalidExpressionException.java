package couservork.calculator.exception;

public class InvalidExpressionException extends CalculatorException {
    public InvalidExpressionException(String message) {
        super(message);
    }

    public InvalidExpressionException(String expression, String details) {
        super("Неверное выражение: '" + expression + "'. " + details);
    }
}