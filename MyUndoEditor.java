import java.util.*;
import java.util.ArrayDeque;
import java.util.Scanner;

public class MyUndoEditor {
    private ArrayDeque<String> textStack;
    private ArrayDeque<String> undoStack;

    public MyUndoEditor() {
        textStack = new ArrayDeque<>();
        undoStack = new ArrayDeque<>();
    }

    public void addText(String word) {
        textStack.push(word);
    }

    public String undo() {
        if (textStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return null;
        }
        String removed = textStack.pop();
        undoStack.push(removed);
        return removed;
    }

    public void displayUndoHistory() {
        System.out.println("Undo history:");
        Iterator<String> it = undoStack.descendingIterator();
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) sb.append(" ");
        }
        System.out.println(sb.toString());
    }

    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        Iterator<String> it = textStack.descendingIterator();
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) sb.append(" ");
        }
        System.out.println(sb.toString());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyUndoEditor editor = new MyUndoEditor();
        
        while (sc.hasNextLine()) {
            String word = sc.nextLine().trim();
            if (word.equals("EXIT")) {
                break;
            } else if (word.equalsIgnoreCase("UNDO")) {
                editor.undo();
            } else if (!word.isEmpty()) {
                editor.addText(word);
            }
        }

        editor.displayFinalSentence();
        editor.displayUndoHistory();
    }
}
