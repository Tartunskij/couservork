package couservork.calculator.util;

import java.util.*;

import couservork.calculator.exception.InvalidExpressionException;
import couservork.calculator.operation.*;

public class ExpressionParser {

    private static final Map<String, Operation> OPERATIONS = new HashMap<>();
    private static final Map<String, String> SYMBOL_MAP = new HashMap<>(); // Карта для замены
    private static final Set<String> BINARY_OPERATORS = new HashSet<>();
    private static final Set<String> UNARY_OPERATORS = new HashSet<>();

    static {
        // Инициализация операций
        OPERATIONS.put("+", new Addition());
        OPERATIONS.put("-", new Subtraction());
        OPERATIONS.put("*", new Multiplication());
        OPERATIONS.put("/", new Division());
        OPERATIONS.put("^", new Power());
        OPERATIONS.put("√", new Root());
        // Унарный минус добавляется динамически

        // Карта замены символов
        SYMBOL_MAP.put("sqrt", "√");
        SYMBOL_MAP.put("v", "√");

        BINARY_OPERATORS.addAll(Arrays.asList("+", "-", "*", "/", "^"));

        UNARY_OPERATORS.add("√");
        UNARY_OPERATORS.add("u-");
    }

    public static List<Object> parse(String expression) throws InvalidExpressionException {
        List<Object> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        StringBuilder textBuffer = new StringBuilder();

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);

            if (Character.isDigit(c) || c == '.') {
                if (textBuffer.length() > 0) {
                    processTextBuffer(textBuffer.toString(), tokens);
                    textBuffer.setLength(0);
                }
                numberBuffer.append(c);
            } else if (Character.isLetter(c)) {
                if (numberBuffer.length() > 0) {
                    tokens.add(parseNumber(numberBuffer.toString()));
                    numberBuffer.setLength(0);
                }
                textBuffer.append(c);
            } else {
                if (numberBuffer.length() > 0) {
                    tokens.add(parseNumber(numberBuffer.toString()));
                    numberBuffer.setLength(0);
                }

                if (textBuffer.length() > 0) {
                    processTextBuffer(textBuffer.toString(), tokens);
                    textBuffer.setLength(0);
                }

                if (!Character.isWhitespace(c)) {
                    if (c == '(' || c == ')') {
                        tokens.add(String.valueOf(c));
                    } else if (c == '√') {
                        tokens.add(OPERATIONS.get("√"));
                    } else if (c == '-') {
                        // Проверяем, является ли минус унарным
                        if (tokens.isEmpty() ||
                                tokens.get(tokens.size() - 1).equals("(") ||
                                tokens.get(tokens.size() - 1) instanceof Operation) {
                            // Это унарный минус
                            tokens.add(new UnaryMinus());
                        } else {
                            // Это бинарный минус
                            tokens.add(OPERATIONS.get("-"));
                        }
                    } else if (OPERATIONS.containsKey(String.valueOf(c))) {
                        tokens.add(OPERATIONS.get(String.valueOf(c)));
                    } else {
                        throw new InvalidExpressionException(expression,
                                "Неизвестный оператор: " + c);
                    }
                }
            }
        }

        if (numberBuffer.length() > 0) {
            tokens.add(parseNumber(numberBuffer.toString()));
        }

        if (textBuffer.length() > 0) {
            processTextBuffer(textBuffer.toString(), tokens);
        }

        return tokens;
    }

    private static void processTextBuffer(String text, List<Object> tokens) throws InvalidExpressionException {
        String lowerText = text.toLowerCase();
        if (SYMBOL_MAP.containsKey(lowerText)) {
            String symbol = SYMBOL_MAP.get(lowerText);
            tokens.add(OPERATIONS.get(symbol));
        } else {
            throw new InvalidExpressionException(text, "Неизвестная операция: " + text);
        }
    }

    private static double parseNumber(String numberStr) throws InvalidExpressionException {
        try {
            return Double.parseDouble(numberStr);
        } catch (NumberFormatException e) {
            throw new InvalidExpressionException(numberStr, "Неправильный формат числа");
        }
    }

    public static Map<String, Operation> getOperations() {
        return new HashMap<>(OPERATIONS);
    }

    public static Set<String> getBinaryOperators() {
        return new HashSet<>(BINARY_OPERATORS);
    }

    public static Set<String> getUnaryOperators() {
        return new HashSet<>(UNARY_OPERATORS);
    }
}
