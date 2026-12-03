import java.util.Scanner;

public class MyUndoEditor {

    public static void main(String[] args) {
        UndoEditor editor = new UndoEditor();

        try (Scanner scanner = new Scanner(System.in)) {
            while (scanner.hasNextLine()) {
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    continue;
                }

                if (input.equals("EXIT")) {
                    break;
                }

                if (input.equalsIgnoreCase("UNDO")) {
                    String removed = editor.undo();
                    if (removed == null) {
                        System.out.println("Nothing to undo.");
                    }
                } else {
                    editor.addText(input);
                }
            }
        }

        editor.displayFinalSentence();
        editor.displayUndoHistory();
    }
}
