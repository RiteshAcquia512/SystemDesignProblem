package org.example.MementoPattern;

import java.util.Stack;

public class CareTaker {
    private Stack<EditorMemento> history = new Stack<>();

    public void saveState(TextEditor editor){
        history.push(editor.save());
    }

    public void undo(TextEditor editor) {
        if (!history.isEmpty()) {
            history.pop();
            editor.restore(history.isEmpty() ? null : history.peek());
        }
    }

}
