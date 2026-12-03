import java.util.Stack;

public class UndoEditor {

    private Stack<String> textStack;
    private Stack<String> undoStack;

    public UndoEditor() {
        this.textStack = new Stack<>();
        this.undoStack = new Stack<>();
    }

    public void addText(String word) {
        textStack.push(word);
    }

    public String undo() {
        if (textStack.isEmpty()) {
            return null;
        }
        String removedWord = textStack.pop();
        undoStack.push(removedWord);
        return removedWord;
    }

    public void displayUndoHistory() {
        System.out.println("Undo history:");
        System.out.println(String.join(" ", undoStack));
    }

    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        System.out.println(String.join(" ", textStack));
    }
}
