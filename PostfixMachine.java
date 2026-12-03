import java.util.Scanner;
import java.util.Stack;

public class PostfixMachine {

    private static final String NO_END_ERROR = "ERROR: no END OF STRING in the expression";

    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    private static int applyOperator(int operand1, int operand2, String operator) {
        switch (operator) {
            case "+":
                return operand1 + operand2;
            case "-":
                return operand1 - operand2;
            case "*":
                return operand1 * operand2;
            case "/":
                if (operand2 == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return operand1 / operand2;
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public static String evaluate(String input) {
        if (input == null || input.trim().isEmpty()) {
            return NO_END_ERROR;
        }

        String normalized = input
                .replace('\u2013', '-')
                .replace('\u2014', '-')
                .replace('\u2212', '-')
                .trim();

        if (!normalized.contains(";")) {
            return NO_END_ERROR;
        }

        Stack<Integer> stack = new Stack<>();
        String[] tokens = normalized.split("\\s+");
        boolean foundEnd = false;

        for (String rawToken : tokens) {
            if (rawToken.equals(";")) {
                foundEnd = true;
                break;
            }

            boolean endsWithSemicolon = rawToken.endsWith(";");
            String token = endsWithSemicolon
                    ? rawToken.substring(0, rawToken.length() - 1)
                    : rawToken;

            if (!token.isEmpty()) {
                if (isOperator(token)) {
                    if (stack.size() < 2) {
                        return "ERROR: invalid postfix expression";
                    }
                    int operand2 = stack.pop();
                    int operand1 = stack.pop();
                    int result = applyOperator(operand1, operand2, token);
                    stack.push(result);
                } else {
                    try {
                        int value = Integer.parseInt(token);
                        stack.push(value);
                    } catch (NumberFormatException e) {
                        return "ERROR: invalid token '" + token + "'";
                    }
                }
            }

            if (endsWithSemicolon) {
                foundEnd = true;
                break;
            }
        }

        if (!foundEnd) {
            return NO_END_ERROR;
        }

        if (stack.size() != 1) {
            return "ERROR: invalid postfix expression";
        }

        return String.valueOf(stack.pop());
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextLine()) {
                String expression = scanner.nextLine();
                System.out.println(evaluate(expression));
            }
        }
    }
}
