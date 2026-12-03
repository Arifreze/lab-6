import java.util.Scanner;
import java.util.Stack;

public class BalanceSymbolChecker {

    private static final String NO_END_ERROR = "ERROR: no END OF STRING in the expression";

    private static boolean isOpeningSymbol(char ch) {
        return ch == '(' || ch == '[' || ch == '{';
    }

    private static boolean isClosingSymbol(char ch) {
        return ch == ')' || ch == ']' || ch == '}';
    }

    private static boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')')
                || (open == '[' && close == ']')
                || (open == '{' && close == '}');
    }

    public static String checkBalance(String input) {
        if (input == null || !input.trim().endsWith(";")) {
            return NO_END_ERROR;
        }

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (ch == ';') {
                break;
            }

            if (isOpeningSymbol(ch)) {
                stack.push(ch);
            } else if (isClosingSymbol(ch)) {
                if (stack.isEmpty()) {
                    return "Unbalance";
                }
                char top = stack.pop();
                if (!isMatchingPair(top, ch)) {
                    return "Unbalance";
                }
            }
        }

        return stack.isEmpty() ? "Balance" : "Unbalance";
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextLine()) {
                String expression = scanner.nextLine();
                System.out.println(checkBalance(expression));
            }
        }
    }
}
