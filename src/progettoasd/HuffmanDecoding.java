package progettoasd;

import progettoasd.binary.ReadBinary;
import java.io.File;
import java.util.Map;
import progettoasd.json.ReadJSON;

public class HuffmanDecoding {

    private String plainText = "";
    private String cipherText;

    private static Map<String, Character> reverseMapHuffmanCodes;

    private ReadJSON readJSON = new ReadJSON();
    private static ReadBinary readBinary = new ReadBinary();

    //Decodifica il file ricevuto
    public void decode(String pathInputFile) {
        plainText = "";
        readBinary.readBin(pathInputFile);
        
        //Ottengo il testo cifrato
        cipherText = readBinary.getCipherText();
        //Ottengo la codifica dei caratteri di Huffman
        //La mappa è inverita rispetto al solito: <codice,carattere> uso il codice come chiave
        reverseMapHuffmanCodes = readBinary.getReverseHuffmanMap();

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
