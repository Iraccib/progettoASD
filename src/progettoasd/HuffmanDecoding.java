package progettoasd;

import progettoasd.binary.ReadBinary;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class HuffmanDecoding {

    private String plainText = "";
    private String cipherText;

    private static Map<String, Character> reverseMapHuffmanCodes;

    private static ReadBinary readBinary = new ReadBinary();

    //Decodifica il file ricevuto
    public boolean decode(String pathInputFile) {
        plainText = "";
        
        try {
            readBinary.readBin(pathInputFile);
        } catch (IOException ex) {
            new PopUp().showPopUpErrorMessage("Errore nella lettura del file \n"
                    + "Prova a cambiare file, forse è corrotto", "Errore File");
            return false;
        }

        //Ottengo il testo cifrato
        cipherText = readBinary.getCipherText();
        //Ottengo la codifica dei caratteri di Huffman
        //La mappa è inverita rispetto al solito: <codice,carattere> uso il codice come chiave
        reverseMapHuffmanCodes = readBinary.getReversedHuffmanMap();

        String cipherCharacter = "";

        //Scorro tutti i caratteri del testo cifrato
        for (int i = 0; i < cipherText.length(); i++) {

            //Stringa dei caratteri da associare alla mappa
            cipherCharacter += cipherText.charAt(i);

            //Ottengo dalla mappa il valore associato al codice appena letto, se non esiste il
            //codice mi restituisce un carattere speciale § (è poco usato come carattere è difficile che coincide con i testi classici)
            char plainCharacter = reverseMapHuffmanCodes.getOrDefault(cipherCharacter, '§');

            //Il carattere § indica che il testo appena letto non è associato ad alcun carattere della
            //codifica di huffman
            if (plainCharacter != '§') {//Entro se la codifica è presente nella mappa
                plainText += plainCharacter;
                cipherCharacter = "";
            }
        }

        //Se non vi sono problemi
        return true;
    }

    //Ottengo il testo in chiaro
    public String getPlainText() {
        return plainText;
    }

    //Ottengo il testo cifrato
    public String getChipherText() {
        return cipherText;
    }
}
