package org.example.BehaviouralDP.Memento;

public class TextEditorMain {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        Caretaker caretaker = new Caretaker();

        // User writes some text
        editor.write("Hello, ");
        caretaker.saveState(editor);

        editor.write("world!");
        caretaker.saveState(editor);

        System.out.println("Current content: " + editor.getContent());

        // Undo last change
        caretaker.undo(editor);
        System.out.println("After undo: " + editor.getContent());

        // Undo again
        caretaker.undo(editor);
        System.out.println("After another undo: " + editor.getContent());
    }
}
