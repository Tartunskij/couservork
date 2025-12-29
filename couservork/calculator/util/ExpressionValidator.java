package couservork.calculator.util;

import couservork.calculator.exception.InvalidExpressionException;

public class ExpressionValidator {

    public static void validate(String expression) throws InvalidExpressionException {
        if (expression == null || expression.trim().isEmpty()) {
            throw new InvalidExpressionException("Выражение не может быть пустым");
        }

        // Проверка баланса скобок
        int balance = 0;
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (c == '(') {
                balance++;
            } else if (c == ')') {
                balance--;
                if (balance < 0) {
                    throw new InvalidExpressionException("Несбалансированные скобки");
                }
            }
        }

        if (balance != 0) {
            throw new InvalidExpressionException("Несбалансированные скобки");
        }

        // Проверка на некорректные символы
        if (!expression.matches("^[0-9\\s+\\-*/^().√vsqrtSqrtSQRT]+$")) {
            throw new InvalidExpressionException("Выражение содержит недопустимые символы");
        }
    }
}