package couservork.calculator.operation;

public class Multiplication extends BinaryOperation {

    public Multiplication() {
        super("*");
    }

    @Override
    protected double executeBinary(double left, double right) {
        return left * right;
    }
}