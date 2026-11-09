package actors;

import observers.TextEditorObserver;

public interface TextEditorSubject {
    // Register the observers
    void registerObserver(TextEditorObserver observer);

    // Remove the observer
    void removeObserver(TextEditorObserver observer);

    // Notify the observer
    void notifyObserver();
}
