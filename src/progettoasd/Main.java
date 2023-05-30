package progettoasd;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import progettoasd.json.WriteJSON;
import progettoasd.tree.HuffmanNode;

public class Main {

    private static Map<Character, Integer> mapLetterFrequency;
    private static Map<Character, String> mapHuffmanCodes;
    private static WriteJSON writeJSON = new WriteJSON();
    private static String textEncoded;

    public static void main(String[] args) throws IOException {
        
        MainWindow wnd = new MainWindow();
        wnd.setVisible(true);

    }

    public static String encode(File inputFile) throws IOException {

        //Credo la tabella che associa carattere-frequenza
        mapLetterFrequency = LetterFrequencyMap.countLetterFrequency(inputFile);

        //Stampo la tabella delle frequenze
        LetterFrequencyMap.printFrequencyTable(mapLetterFrequency);

        //Creo l'albero di Huffman
        HuffmanNode root = HuffmanTree.makeHuffmanTree(mapLetterFrequency);

        //Stampo la codifica di Huffman di tutte le lettere
        mapHuffmanCodes = HuffmanTree.getMapHuffmanCodes(root);
        
        //Codifico il testo
        textEncoded = HuffmanEncoding.encodingText(inputFile, mapHuffmanCodes);
        
        //Stampo il testo codificato
        System.out.println(textEncoded);
        
        //Salvo la codifica di Huffman (NON il testo codificato)
        if(!writeJSON.writeFile(mapHuffmanCodes, textEncoded)){
            return "Errore - Codifica NON salvata";
        }
        
        return "SUCCESSO - Codifica salvata";
    }

    public static String encode(String inputStr) {
        
        //Credo la tabella che associa carattere-frequenza
        mapLetterFrequency = LetterFrequencyMap.countLetterFrequency(inputStr);

        //Stampo la tabella delle frequenze
        LetterFrequencyMap.printFrequencyTable(mapLetterFrequency);

        //Creo l'albero di Huffman
        HuffmanNode root = HuffmanTree.makeHuffmanTree(mapLetterFrequency);

        //Stampo la codifica di Huffman di tutte le lettere
        mapHuffmanCodes = HuffmanTree.getMapHuffmanCodes(root);
        
        //Codifico il testo
        textEncoded = HuffmanEncoding.encodingText(inputStr, mapHuffmanCodes);
        
        //Stampo il testo codificato
        System.out.println(textEncoded);
        
        //Salvo la codifica di Huffman (NON il testo codificato)
        if(!writeJSON.writeFile(mapHuffmanCodes, textEncoded)){
            return "Errore - Codifica NON salvata";
        }
        
        return "SUCCESSO - Codifica salvata";
    }

}
