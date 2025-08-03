package org.example.MementoPattern;

public class TextEditor {
    private String context;

    public TextEditor() {
        this.context = "";
    }

    public void write(String text) {
        context += text;
    }

    public String getContent() {
        return context;
    }

    public EditorMemento save() {
        return new EditorMemento(context);
    }

    public void restore(EditorMemento memento) {
        this.context = memento.getContext();
    }


}
