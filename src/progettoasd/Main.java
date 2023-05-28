package progettoasd;

import java.io.File;
import java.io.IOException;

public class Main {
    
    public static void main(String[] args) throws IOException {
        
        MainWindow wnd = new MainWindow();
        
        wnd.run();

        File fileTextToRead = new File("src/progettoasd/textToRead.txt");
        //String fileTextToRead = "src/progettoasd/textToRead.txt";

        LetterFrequencyMap.printFrequencyTable(LetterFrequencyMap.sortByFrequency(LetterFrequencyMap.countLetterFrequency(fileTextToRead)));
    }

}
