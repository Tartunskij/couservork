package couservork.calculator.util;

import java.util.*;

import couservork.calculator.exception.InvalidExpressionException;
import couservork.calculator.operation.Operation;

public class ShuntingYardAlgorithm {

    private static final Map<String, Integer> PRECEDENCE = new HashMap<>();
    private static final Map<String, Associativity> ASSOCIATIVITY = new HashMap<>();

    static {
        // Приоритет операций
        PRECEDENCE.put("+", 1);
        PRECEDENCE.put("-", 1);
        PRECEDENCE.put("*", 2);
        PRECEDENCE.put("/", 2);
        PRECEDENCE.put("^", 3);
        PRECEDENCE.put("√", 4);
        PRECEDENCE.put("u-", 5); // Унарный минус имеет высший приоритет

        // Ассоциативность
        ASSOCIATIVITY.put("+", Associativity.LEFT);
        ASSOCIATIVITY.put("-", Associativity.LEFT);
        ASSOCIATIVITY.put("*", Associativity.LEFT);
        ASSOCIATIVITY.put("/", Associativity.LEFT);
        ASSOCIATIVITY.put("^", Associativity.RIGHT);
        ASSOCIATIVITY.put("√", Associativity.RIGHT);
        ASSOCIATIVITY.put("u-", Associativity.RIGHT); // Унарный минус правоассоциативен
    }

    public static List<Object> infixToRPN(List<Object> tokens) throws InvalidExpressionException {
        List<Object> output = new ArrayList<>();
        Stack<Object> stack = new Stack<>();

        for (int i = 0; i < tokens.size(); i++) {
            Object token = tokens.get(i);

            if (token instanceof Double) {
                output.add(token);
            } else if (token instanceof Operation) {
                Operation op1 = (Operation) token;
                String opSymbol = op1.getSymbol();

                // Обработка унарных операций (корень и унарный минус)
                if (opSymbol.equals("√") || opSymbol.equals("u-")) {
                    stack.push(op1);
                } else {
                    while (!stack.isEmpty() && stack.peek() instanceof Operation) {
                        Operation op2 = (Operation) stack.peek();
                        String op2Symbol = op2.getSymbol();

                        if ((ASSOCIATIVITY.get(opSymbol) == Associativity.LEFT &&
                                PRECEDENCE.get(opSymbol) <= PRECEDENCE.get(op2Symbol)) ||
                                (ASSOCIATIVITY.get(opSymbol) == Associativity.RIGHT &&
                                        PRECEDENCE.get(opSymbol) < PRECEDENCE.get(op2Symbol))) {
                            output.add(stack.pop());
                        } else {
                            break;
                        }
                    }
                    stack.push(op1);
                }
            } else if (token.equals("(")) {
                stack.push(token);
            } else if (token.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    output.add(stack.pop());
                }
                if (stack.isEmpty()) {
                    throw new InvalidExpressionException("Несбалансированные скобки");
                }
                stack.pop(); // Удаляем "("

                // Если после закрывающей скобки идет унарная операция, добавляем ее
                if (!stack.isEmpty() && stack.peek() instanceof Operation) {
                    Operation op = (Operation) stack.peek();
                    if (op.getSymbol().equals("√") || op.getSymbol().equals("u-")) {
                        output.add(stack.pop());
                    }
                }
            }
        }

        while (!stack.isEmpty()) {
            Object token = stack.pop();
            if (token.equals("(")) {
                throw new InvalidExpressionException("Несбалансированные скобки");
            }
            output.add(token);
        }

        return output;
    }

    private enum Associativity {
        LEFT, RIGHT
    }
}