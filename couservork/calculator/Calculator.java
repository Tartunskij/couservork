package couservork.calculator;

import java.util.*;

import couservork.calculator.exception.*;
import couservork.calculator.operation.*;
import couservork.calculator.util.*;

public class Calculator {

    private final LinkedList<String> history = new LinkedList<>();
    private static final int MAX_HISTORY_SIZE = 5;

    public double calculate(String expression) throws CalculatorException {
        String cleanExpression = expression.replaceAll("\\s+", " ").trim();

        ExpressionValidator.validate(cleanExpression);
        List<Object> tokens = ExpressionParser.parse(cleanExpression);
        List<Object> rpn = ShuntingYardAlgorithm.infixToRPN(tokens);
        double result = evaluateRPN(rpn);

        addToHistory(cleanExpression + " = " + result);

        return result;
    }

    private double evaluateRPN(List<Object> rpn) throws CalculatorException {
        Stack<Double> stack = new Stack<>();

        for (Object token : rpn) {
            if (token instanceof Double) {
                stack.push((Double) token);
            } else if (token instanceof Operation) {
                Operation operation = (Operation) token;
                String symbol = operation.getSymbol();

                // Проверяем, является ли операция унарной (корень или унарный минус)
                if (symbol.equals("√") || symbol.equals("u-")) {
                    // Унарная операция
                    if (stack.isEmpty()) {
                        throw new InvalidExpressionException("Недостаточно операндов для операции " + symbol);
                    }
                    double operand = stack.pop();
                    double result = operation.execute(operand);
                    stack.push(result);
                } else {
                    // Бинарные операции
                    if (stack.size() < 2) {
                        throw new InvalidExpressionException("Недостаточно операндов для операции " + symbol);
                    }
                    double right = stack.pop();
                    double left = stack.pop();
                    double result = operation.execute(left, right);
                    stack.push(result);
                }
            }
        }

        if (stack.size() != 1) {
            throw new InvalidExpressionException("Некорректное выражение");
        }

        return stack.pop();
    }

    private void addToHistory(String calculation) {
        history.addFirst(calculation);
        if (history.size() > MAX_HISTORY_SIZE) {
            history.removeLast();
        }
    }

    public List<String> getHistory() {
        return new ArrayList<>(history);
    }

    public void clearHistory() {
        history.clear();
    }

    public void printHistory() {
        if (history.isEmpty()) {
            System.out.println("История пуста.");
            return;
        }

        System.out.println("\nИстория вычислений (последние " + MAX_HISTORY_SIZE + " операций)");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Операции: + - * / ^ sqrt (корень)");
        System.out.println("Корень: sqrt(144) - квадратный корень, 8 sqrt 3 - кубический корень");
        System.out.println("Команды: history - показать историю, clear - очистить историю, exit - выход");
        System.out.println();

        while (true) {
            System.out.print("Введите выражение или команду: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                break;
            } else if (input.equalsIgnoreCase("history")) {
                calculator.printHistory();
                continue;
            } else if (input.equalsIgnoreCase("clear")) {
                calculator.clearHistory();
                System.out.println("История очищена.");
                continue;
            } else if (input.isEmpty()) {
                continue;
            }

            try {
                double result = calculator.calculate(input);
                System.out.println("Результат: " + result);
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }

        scanner.close();
        System.out.println("Работа калькулятора завершена.");
    }
}
