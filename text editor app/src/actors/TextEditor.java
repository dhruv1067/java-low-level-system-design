package actors;

import observers.TextEditorObserver;

import java.util.ArrayList;
import java.util.List;

public class TextEditor implements TextEditorSubject{

    private List<TextEditorObserver> observerList =  new ArrayList<>();
    private String currentText = "";

    public void setCurrentText(String currentText) {
        this.currentText = currentText;
    }

    @Override
    public void registerObserver(TextEditorObserver observer) {
        observerList.add(observer);
    }

    @Override
    public void removeObserver(TextEditorObserver observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifyObserver() {
        for(TextEditorObserver observer : observerList){
            observer.update(this.currentText);
        }
    }


}
