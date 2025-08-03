package org.example.BehaviouralDP.Memento;

public class TextEditor {
    private String content;

    public TextEditor() {
        this.content = "";
    }

    public void write(String text) {
        content += text;
    }

    public String getContent() {
        return content == "" ? "Stack is empty" : content;
    }

    public EditorMemento save() {
        return new EditorMemento(content);
    }

    public void restore(EditorMemento memento) {
        this.content = memento.getContent();
    }
}
