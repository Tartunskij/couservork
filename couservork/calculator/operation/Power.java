package couservork.calculator.operation;

import couservork.calculator.exception.CalculatorException;

public class Power extends BinaryOperation {

    public Power() {
        super("^");
    }

    @Override
    protected double executeBinary(double base, double exponent) throws CalculatorException {
        if (base == 0 && exponent < 0) {
            throw new CalculatorException("Ноль не может быть возведен в отрицательную степень");
        }
        return Math.pow(base, exponent);
    }
}