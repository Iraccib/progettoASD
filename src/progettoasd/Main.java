package progettoasd;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import progettoasd.json.WriteJSON;

public class Main {

    private static WriteJSON writeJSON = new WriteJSON();
    private static HuffmanEncoding huffmanEncoding = new HuffmanEncoding();
    private static HuffmanDecoding huffmanDecoding = new HuffmanDecoding();

    private static ReadBinary readBinary = new ReadBinary();
    private static WriteBinary writeBinary = new WriteBinary();

    public static void main(String[] args) throws IOException {

        MainWindow wnd = new MainWindow();
        wnd.setVisible(true);

        //Codice di prova
        huffmanDecoding.decode(null);
        System.out.println("Testo decodificato: " + huffmanDecoding.getPlainText());

    }

    //Avvia la codifica del file come input, convertendolo prima in stringa
    public static HuffmanEncoding encode(File inputFile) throws IOException {
        return encode(fileToString(inputFile));
    }

    //Si occupa di codificare con Huffman la stringa in input
    public static HuffmanEncoding encode(String inputStr) {
        huffmanEncoding.encode(inputStr);

        //Stampo il testo codificato solo a fini di test
        System.out.println(huffmanEncoding.getCipherText());

        return huffmanEncoding;
    }

    public static void writeBin(Map<Character, String> mapHuffmanCodes, String cipherText, String pathOutputFile) {
        writeBinary.writeBin(mapHuffmanCodes, cipherText, pathOutputFile);
    }

    public static void readBin(String pathInputFile) {
        readBinary.readBin(pathInputFile);
    }

    /*
    //Avvia la decodifica del file come input, convertendolo prima in stringa
    public static String decode(File inputFile) throws IOException {
        
        huffmanDecoding.decode(inputFile);
        
        return huffmanDecoding.getPlainText();
    }

    
    //Si occupa di decodificare la stringa in input
    public static String decode(String inputStr) {
        huffmanDecoding.encode(inputStr);

        //Stampo il testo codificato solo a fini di test
        System.out.println(huffmanDecoding.getCipherText());

        //Da rimuovere è solo a fini di test
        //ReadJSON.readFile();
        return huffmanEncoding;
    }*/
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

}
