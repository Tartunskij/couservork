package couservork.calculator.operation;

import couservork.calculator.exception.CalculatorException;

public abstract class BinaryOperation extends Operation {

    public BinaryOperation(String symbol) {
        super(symbol);
    }

    @Override
    public double execute(double... operands) throws CalculatorException {
        if (operands.length != 2) {
            throw new CalculatorException("Бинарная операция требует 2 операнда");
        }
        return executeBinary(operands[0], operands[1]);
    }

    protected abstract double executeBinary(double left, double right) throws CalculatorException;
}