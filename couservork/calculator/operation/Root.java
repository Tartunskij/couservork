package couservork.calculator.operation;

import couservork.calculator.exception.CalculatorException;

public class Root extends Operation {

    public Root() {
        super("√");
    }

    @Override
    public double execute(double... operands) throws CalculatorException {
        if (operands.length == 1) {
            // Унарный корень - квадратный корень
            return executeSquareRoot(operands[0]);
        } else if (operands.length == 2) {
            // Бинарный корень - корень n-ной степени
            return executeNthRoot(operands[0], operands[1]);
        } else {
            throw new CalculatorException("Операция корня требует 1 или 2 операнда");
        }
    }

    private double executeSquareRoot(double number) throws CalculatorException {
        if (number < 0) {
            throw new CalculatorException("Квадратный корень из отрицательного числа не определен");
        }
        return Math.sqrt(number);
    }

    private double executeNthRoot(double number, double rootDegree) throws CalculatorException {
        if (rootDegree == 0) {
            throw new CalculatorException("Степень корня не может быть нулевой");
        }
        if (number < 0 && rootDegree % 2 == 0) {
            throw new CalculatorException("Четный корень из отрицательного числа не определен");
        }

        if (number < 0) {
            return -Math.pow(-number, 1.0 / rootDegree);
        }
        return Math.pow(number, 1.0 / rootDegree);
    }
}