package progettoasd;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import progettoasd.json.ReadJSON;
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

    //Avvia la codifica del file come input, convertendolo prima in stringa
    public static String encode(File inputFile) throws IOException {
        return encoding(fileToString(inputFile));
    }

    //Avvia la codifica del testo ricevuto come input
    public static String encode(String inputStr) {
        return encoding(inputStr);
    }

    //Converto il contenuto del file in input come stringa
    private static String fileToString(File inputFile) throws FileNotFoundException, IOException {

        String textFile = "";

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line;
            //Leggo tutte le righe del file
            while ((line = br.readLine()) != null) {
                //Converto tutti i caratteri in minuscolo per ignorarne le differenze tra Maiuscolo/minuscolo
                line = line.toLowerCase();
                for (int i = 0; i < line.length(); i++) {
                    char character = line.charAt(i);
                    textFile = textFile + character;
                }
            }
        }
        return textFile;
    }

    //Si occupa di codificare con Huffman il testo in input
    private static String encoding(String inputStr) {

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
        if (!writeJSON.writeFile(mapHuffmanCodes, textEncoded)) {
            //Errore
            return "-1";
        }

        ReadJSON.readFile();

        return textEncoded;
    }

}
