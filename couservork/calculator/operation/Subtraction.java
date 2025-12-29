package couservork.calculator.operation;

public class Subtraction extends BinaryOperation {

    public Subtraction() {
        super("-");
    }

    @Override
    protected double executeBinary(double left, double right) {
        return left - right;
    }
}