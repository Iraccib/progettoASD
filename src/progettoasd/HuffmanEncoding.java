package progettoasd;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;

public class HuffmanEncoding {

    private static String textEncoded;

    /*
    Cosa devo ricevere:
    Ricevo il testo
    Ricevo la codifica di Huffman
    Ricevo OUPUT_PATH (dove salvare il file codificato)
    
    Cosa restituire:
    Restituisco testo codificato in formato stringa/File
    
    Cosa devo fare: 
    Ad ogni lettera del testo in input devo associargli la codifica di Huffman
     */
    public static String encodingText(File file, Map<Character, String> mapHuffmanCodes) throws IOException {
        textEncoded = "";
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            //Leggo tutte le righe del file
            while ((line = br.readLine()) != null) {
                //Converto tutti i caratteri in minuscolo per ignorarne le differenze tra Maiuscolo/minuscolo
                line = line.toLowerCase();
                for (int i = 0; i < line.length(); i++) {
                    char character = line.charAt(i);
                    //
                    //COME GESTIAMO GLI SPAZI, VIRGOLE, ACCAPI?????
                    //Per ora ho messo uno spazio vuoto
                    String codeLetter = mapHuffmanCodes.getOrDefault(character, " ");
                    textEncoded = textEncoded + codeLetter;
                }
            }
        }
        return textEncoded;
    }

    public static String encodingText(String inputText, Map<Character, String> mapHuffmanCodes) {
        textEncoded = "";
        inputText = inputText.toLowerCase();
        //Leggo tutti i caratteri della stringa
        for (int i = 0; i < inputText.length(); i++) {
            char character = inputText.charAt(i);
            //
            //COME GESTIAMO GLI SPAZI, VIRGOLE, ACCAPI?????
            //Per ora ho messo uno spazio vuoto
            String codeLetter = mapHuffmanCodes.getOrDefault(character, " ");
            textEncoded = textEncoded + codeLetter;

        }
        return textEncoded;
    }

}
