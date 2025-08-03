package org.example.BehaviouralDP.Memento;

import java.util.List;
import java.util.Stack;

public class Caretaker {
    private Stack<EditorMemento> history = new Stack<>();

    public void saveState(TextEditor editor) {
        history.push(editor.save());
    }

    public void undo(TextEditor editor) {
        if (!history.isEmpty()) {
            history.pop();
            editor.restore(!history.empty() ? history.peek() : new EditorMemento(""));
        }
    }
}
