package couservork.calculator.operation;

import couservork.calculator.exception.CalculatorException;

public class UnaryMinus extends Operation {

    public UnaryMinus() {
        super("u-"); // "u" от "unary"
    }

    @Override
    public double execute(double... operands) throws CalculatorException {
        if (operands.length != 1) {
            throw new CalculatorException("Унарный минус требует 1 операнд");
        }
        return -operands[0];
    }
}
