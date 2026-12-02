/*
 * Memento Pattern
 * Saves an object's previous state and restores it when required.
 */

// Stores the previous state
class Memento {

    private String state;

    Memento(String state) {
        this.state = state;
    }

    String getState() {
        return state;
    }
}

// Original object whose state needs to be saved
class TextEditor {

    private String text;

    void write(String text) {
        this.text = text;
    }

    Memento save() {
        return new Memento(text);
    }

    void restore(Memento memento) {
        text = memento.getState();
    }

    void display() {
        System.out.println("Text: " + text);
    }
}

public class MementoPattern {
    public static void main(String[] args) {

        TextEditor editor = new TextEditor();

        editor.write("Hello");
        Memento savedState = editor.save();

        editor.write("Hello World");
        editor.display();

        // Restore previously saved text
        editor.restore(savedState);

        editor.display();
    }
}