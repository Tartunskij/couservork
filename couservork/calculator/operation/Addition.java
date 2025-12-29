package couservork.calculator.operation;

import couservork.calculator.exception.CalculatorException;

public class Addition extends BinaryOperation {

    public Addition() {
        super("+");
    }

    @Override
    protected double executeBinary(double left, double right) throws CalculatorException {
        return left + right;
    }
}