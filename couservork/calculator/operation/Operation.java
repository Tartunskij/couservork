package couservork.calculator.operation;

import couservork.calculator.exception.CalculatorException;

public abstract class Operation {
    private final String symbol;

    public Operation(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public abstract double execute(double... operands) throws CalculatorException;

    @Override
    public String toString() {
        return symbol;
    }
}