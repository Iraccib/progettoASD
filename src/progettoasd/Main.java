package progettoasd;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import progettoasd.tree.HuffmanNode;

public class Main {

    private static Map<Character, Integer> mapLetterFrequency;

    public static void main(String[] args) throws IOException {

        MainWindow wnd = new MainWindow();
        wnd.run();

    }

    public static String encode(File inputFile) throws IOException {

        //Credo la tabella che associa carattere-frequenza
        mapLetterFrequency = LetterFrequencyMap.countLetterFrequency(inputFile);

        //Stampo la tabella delle frequenze
        LetterFrequencyMap.printFrequencyTable(mapLetterFrequency);

        //Creo l'albero di Huffman
        HuffmanNode root = HuffmanTree.makeHuffmanTree(mapLetterFrequency);

        //Stampo la codifica di Huffman di tutte le lettere
        HuffmanTree.generateVariableLengthCodes(root, "");

        return "Prova file";
    }

    public static String encode(String inputStr) {
        
        //Credo la tabella che associa carattere-frequenza
        mapLetterFrequency = LetterFrequencyMap.countLetterFrequency(inputStr);

        //Stampo la tabella delle frequenze
        LetterFrequencyMap.printFrequencyTable(mapLetterFrequency);

        //Creo l'albero di Huffman
        HuffmanNode root = HuffmanTree.makeHuffmanTree(mapLetterFrequency);

        //Stampo la codifica di Huffman di tutte le lettere
        HuffmanTree.generateVariableLengthCodes(root, "");
        
        return "Prova testo";
    }

}
