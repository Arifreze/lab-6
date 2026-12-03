import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BalanceHtmlTags {

    private static final Pattern TAG_PATTERN =
            Pattern.compile("<\\s*(/?)\\s*([a-zA-Z][a-zA-Z0-9]*)\\s*>");

    public static String checkHtmlBalance(String html) {
        if (html == null) {
            return "Balance";
        }

        Stack<String> tagStack = new Stack<>();
        Matcher matcher = TAG_PATTERN.matcher(html);

        while (matcher.find()) {
            boolean isClosingTag = !matcher.group(1).isEmpty();
            String tagName = matcher.group(2).toLowerCase();

            if (!isClosingTag) {
                tagStack.push(tagName);
            } else {
                if (tagStack.isEmpty()) {
                    return "Not balance";
                }
                String openTag = tagStack.pop();
                if (!openTag.equals(tagName)) {
                    return "Not balance";
                }
            }
        }

        return tagStack.isEmpty() ? "Balance" : "Not balance";
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextLine()) {
                String htmlLine = scanner.nextLine();
                System.out.println(checkHtmlBalance(htmlLine));
            }
        }
    }
}
