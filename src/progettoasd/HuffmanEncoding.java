package progettoasd;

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
