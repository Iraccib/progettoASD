package progettoasd;

import progettoasd.binary.ReadBinary;
import java.io.IOException;
import java.util.Map;

public class HuffmanDecoding {

    private String plainText = "";
    private BitArray cipherText;

    private static Map<String, Character> reversedHuffmanCodeMap;

    private static ReadBinary readBinary = new ReadBinary();

    private long time;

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

        long startTime = System.nanoTime();

        //Ottengo la codifica dei caratteri di Huffman
        //La mappa è inverita rispetto al solito: <codice,carattere> uso il codice come chiave
        reversedHuffmanCodeMap = readBinary.getReversedHuffmanMap();

        String cipherCharacter = "";

        //Scorro tutti i caratteri del testo cifrato
        for (int i = 0; i < cipherText.length(); i++) {

            //Stringa dei caratteri da associare alla mappa
            cipherCharacter += cipherText.getBitAsChar(i);

            //Ottengo dalla mappa il valore associato al codice appena letto, se non esiste il
            //codice mi restituisce un carattere speciale § (è poco usato come carattere è difficile che coincide con i testi classici)
            char plainCharacter = reversedHuffmanCodeMap.getOrDefault(cipherCharacter, Main.SPECIAL_CHARACTER);

            //Il carattere § indica che il testo appena letto non è associato ad alcun carattere della
            //codifica di huffman
            if (plainCharacter != Main.SPECIAL_CHARACTER) {//Entro se la codifica è presente nella mappa
                plainText += plainCharacter;
                cipherCharacter = "";
            }
        }

        long endTime = System.nanoTime();

        //Tempo impiegato per la decodifica in (nanosecondi) 
        time = endTime - startTime;

        //Se non vi sono problemi
        return true;
    }

    //Ottengo il testo in chiaro
    public String getPlainText() {
        return plainText;
    }

    //Ottengo il testo cifrato
    public BitArray getChipherText() {
        return cipherText;
    }

    //Ritorna il tempo impiegato per la decodifica (in millisecondi)
    public double getTime() {
        return (double) time / 1000000;
    }
    
    //Stampa la tabella delle lettere con la corrispettiva codifica
    public void printReversedHuffmanCodeMap() {

        System.out.println("Mappa di Huffman:");
        
        //Scorro tutti gli elementi (Entry) dell'oggetto Map
        for (Map.Entry<String, Character> entry : reversedHuffmanCodeMap.entrySet()) {
            System.out.println(entry.getKey()+ ": " + entry.getValue());
        }
    }

}//end class
