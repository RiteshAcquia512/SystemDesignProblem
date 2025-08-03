package org.example.MementoPattern;

public class TextEditorMain {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        CareTaker caretaker = new CareTaker(); //History / StateMgmt

        editor.write("Ritesh");
        caretaker.saveState(editor);

        editor.write("Will Join ");
        caretaker.saveState(editor);
        //Problem - > Undo the last write!
        editor.write("Acquia");
        caretaker.saveState(editor);

        //CareTaker Undo
        caretaker.undo(editor);

        System.out.println(editor.getContent());
    }
}
