package progettoasd;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {

        String fileTextToRead = "src/progettoasd/textToRead.txt";

        LetterFrequencyMap letterFrequency = new LetterFrequencyMap();

        letterFrequency.printFrequencyTable(letterFrequency.countLetterFrequency(fileTextToRead));
    }

}
