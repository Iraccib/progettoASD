package progettoasd;

import java.io.IOException;

public class Main {
    
    public static void main(String[] args) throws IOException {
        
        MainWindow wnd = new MainWindow();
        
        wnd.run();

        String fileTextToRead = "src/progettoasd/textToRead.txt";

        LetterFrequencyMap.printFrequencyTable(LetterFrequencyMap.sortByFrequency(LetterFrequencyMap.countLetterFrequency(fileTextToRead)));
    }

}
