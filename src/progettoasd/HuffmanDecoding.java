package progettoasd;

import java.io.File;
import java.util.Map;
import progettoasd.json.ReadJSON;

public class HuffmanDecoding {

    private String plainText = "";
    private String cipherText;

    private static Map<String, Character> mapHuffmanCodes;

    private ReadJSON readJSON = new ReadJSON();

    //Decodifica il fiel ricevuto
    public void decode(File inputFile) {
        //Leggo il file JSON
        readJSON.readFile();
        //Ottengo il testo cifrato
        cipherText = readJSON.getCipherText();
        //Ottengo la codifica dei caratteri di Huffman
        //La mappa è inverita rispetto al solito: <codice,carattere> uso il codice come chiave
        mapHuffmanCodes = readJSON.getMapHuffmanCodes();

        String cipherCharacter = "";

        //Scorro tutti i caratteri del testo cifrato
        for (int i = 0; i < cipherText.length(); i++) {
            
            //Stringa dei caratteri da associare alla mappa
            cipherCharacter += cipherText.charAt(i);

            //Ottengo dalla mappa il valore associato al codice appena letto, se non esiste il
            //codice mi restituisce un carattere speciale § (è poco usato come carattere è difficile che coincide con i testi classici)
            char plainCharacter = mapHuffmanCodes.getOrDefault(cipherCharacter, '§');

            //Il carattere § indica che il testo appena letto non è associato ad alcun carattere della
            //codifica di huffman
            if (plainCharacter != '§') {//Entro se la codifica è presente nella mappa
                plainText += plainCharacter;
                cipherCharacter = "";
            }
        }
    }
    
    //Ottengo il testo in chiaro
    public String getPlainText() {
        return plainText;
    }
}
