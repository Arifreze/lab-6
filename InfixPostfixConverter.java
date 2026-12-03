import java.util.Scanner;
import java.util.Stack;

public class InfixPostfixConverter {

    private static int precedence(char operator) {
        switch (operator) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
            case '%':
                return 2;
            case '^':
                return 3;
            default:
                return -1;
        }
    }

    private static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '%' || ch == '^';
    }

    public static String convertToPostfix(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            return "";
        }

        String normalized = expression
                .replace('\u2013', '-')
                .replace('\u2014', '-')
                .replace('\u2212', '-');

        Stack<Character> operatorStack = new Stack<>();
        StringBuilder output = new StringBuilder();

        int i = 0;
        int n = normalized.length();

        while (i < n) {
            char ch = normalized.charAt(i);

            if (Character.isWhitespace(ch)) {
                i++;
                continue;
            }

            if (Character.isLetterOrDigit(ch)) {
                if (output.length() > 0) {
                    output.append(' ');
                }
                while (i < n && (Character.isLetterOrDigit(normalized.charAt(i))
                        || normalized.charAt(i) == '.')) {
                    output.append(normalized.charAt(i));
                    i++;
                }
                continue;
            }

            if (ch == '(') {
                operatorStack.push(ch);
            } else if (ch == ')') {
                while (!operatorStack.isEmpty() && operatorStack.peek() != '(') {
                    if (output.length() > 0) {
                        output.append(' ');
                    }
                    output.append(operatorStack.pop());
                }
                if (!operatorStack.isEmpty() && operatorStack.peek() == '(') {
                    operatorStack.pop();
                }
            } else if (isOperator(ch)) {
                while (!operatorStack.isEmpty() && operatorStack.peek() != '(') {
                    char top = operatorStack.peek();
                    int topPrec = precedence(top);
                    int currPrec = precedence(ch);

                    if ((ch != '^' && topPrec >= currPrec) || (ch == '^' && topPrec > currPrec)) {
                        if (output.length() > 0) {
                            output.append(' ');
                        }
                        output.append(operatorStack.pop());
                    } else {
                        break;
                    }
                }
                operatorStack.push(ch);
            }

            i++;
        }

        while (!operatorStack.isEmpty()) {
            char top = operatorStack.pop();
            if (top != '(') {
                if (output.length() > 0) {
                    output.append(' ');
                }
                output.append(top);
            }
        }

        return output.toString();
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextLine()) {
                String expression = scanner.nextLine();
                System.out.println(convertToPostfix(expression));
            }
        }
    }
}
