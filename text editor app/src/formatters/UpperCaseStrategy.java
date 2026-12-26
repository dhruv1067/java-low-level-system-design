package formatters;

import java.util.Locale;

public class UpperCaseStrategy implements TextFormattingStrategy{
    @Override
    public String format(String text){
        System.out.println("Converting to the Upper Case");
        return text.toUpperCase();
    }
}
