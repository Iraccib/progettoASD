package progettoasd;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import progettoasd.json.ReadJSON;
import progettoasd.json.WriteJSON;

public class Main {

    private static WriteJSON writeJSON = new WriteJSON();
    private static HuffmanEncoding huffmanEncoding = new HuffmanEncoding();

    public static void main(String[] args) throws IOException {

        MainWindow wnd = new MainWindow();
        wnd.setVisible(true);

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

        //Salvo la codifica di Huffman
        if (!writeJSON.writeFile(huffmanEncoding.getHuffmanCodeMap(), huffmanEncoding.getCipherText())) {
            //Errore
            System.err.println("Errore Salvataggio");
        }
        
        //Da rimuovere è solo a fini di test
        //ReadJSON.readFile();

        return huffmanEncoding;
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
    
}
