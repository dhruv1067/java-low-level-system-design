import actors.TextEditor;
import commands.FormatTextCommand;
import commands.TextEditorCommand;
import formatters.TextFormattingStrategy;
import formatters.UpperCaseStrategy;
import observers.TextConsoleObserver;
import observers.TextEditorObserver;

public class TextEditorApp {
    public static void main(String[] args) {

        // Need to create a text editor
        TextEditor textEditor = new TextEditor();

        // Text editor observers
        TextEditorObserver observer = new TextConsoleObserver();

        // Register all the observers with the text editor
        textEditor.registerObserver(observer);

        textEditor.setCurrentText("Hello");

        // Formatters
        TextFormattingStrategy upperCaseStrategy = new UpperCaseStrategy();

        // Commands to create the text
        TextEditorCommand command = new FormatTextCommand(upperCaseStrategy,textEditor, "Hello");

        command.execute();

        textEditor.notifyObserver();

    }
}
