package progettoasd;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import progettoasd.tree.HuffmanNode;

public class Main {
    
    public static void main(String[] args) throws IOException {
        Map<Character, Integer> mapLetterFrequency;
        MainWindow wnd = new MainWindow();
        
        wnd.run();

        File fileTextToRead = new File("src/progettoasd/textToRead.txt");
        //String fileTextToRead = "src/progettoasd/textToRead.txt";
        
        //Credo la tabella che associa carattere-frequenza
        mapLetterFrequency = LetterFrequencyMap.countLetterFrequency(fileTextToRead);
        
        //Stampo la tabella delle frequenze
        LetterFrequencyMap.printFrequencyTable(mapLetterFrequency);
        
        //Creo l'albero di Huffman
        HuffmanNode root = HuffmanTree.makeHuffmanTree(mapLetterFrequency);
        
        //Stampo la codifica di Huffman di tutte le lettere
        HuffmanTree.generateVariableLengthCodes(root, "");
    }

}
