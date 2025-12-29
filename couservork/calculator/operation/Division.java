package couservork.calculator.operation;

import couservork.calculator.exception.DivisionByZeroException;

public class Division extends BinaryOperation {

    public Division() {
        super("/");
    }

    @Override
    protected double executeBinary(double left, double right) throws DivisionByZeroException {
        if (right == 0) {
            throw new DivisionByZeroException();
        }
        return left / right;
    }
}