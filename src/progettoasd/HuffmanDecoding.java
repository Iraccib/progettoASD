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

        StringBuilder cipherCharacter = new StringBuilder(8);
        
        //Assumo che il plainText sia lungo quanto il 21 22testo cifrato
        StringBuilder plainTextBuilder = new StringBuilder(cipherText.length());
        
        //Scorro tutti i caratteri del testo cifrato
        for (int i = 0; i < cipherText.length(); i++) {

            //Stringa dei caratteri da associare alla mappa
            cipherCharacter.append(cipherText.getBitAsChar(i));

            //Ottengo dalla mappa il valore associato al codice appena letto, se non esiste il
            //codice mi restituisce un carattere speciale § (è poco usato come carattere è difficile che coincide con i testi classici)
            char plainCharacter = reversedHuffmanCodeMap.getOrDefault(cipherCharacter.toString(), Main.SPECIAL_CHARACTER);

            //Il carattere § indica che il testo appena letto non è associato ad alcun carattere della
            //codifica di huffman
            if (plainCharacter != Main.SPECIAL_CHARACTER) {//Entro se la codifica è presente nella mappa
                plainTextBuilder.append(plainCharacter);
                cipherCharacter.setLength(0);
            }
        }

        long endTime = System.nanoTime();
        
        plainText = plainTextBuilder.toString();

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
            
            String character = String.valueOf(entry.getValue());
            character = character.replace("\n", "\\n");
            
            System.out.println(entry.getKey() + ": " + character);
        }
    }
    
    public String getStatisticsAsCsv(){
        StringBuilder outputBuilder = new StringBuilder();
        
        outputBuilder.append("Carattere;Codifica\n");
        
        for (Map.Entry<String, Character> entry : reversedHuffmanCodeMap.entrySet()) {
            String character = String.valueOf(entry.getValue());
            character = character.replace("\n", "\\n");
            character = character.replace(";", "sc");
            
            outputBuilder.append(character + ";" + entry.getKey()+ "\n");
        }
        
        String tempPlainText;
        
        tempPlainText = plainText.replace("\n", "\\n");
        tempPlainText = tempPlainText.replace(";", "sc");
        
        outputBuilder.append("\nPlaintext:;");
        outputBuilder.append(tempPlainText + "\n");
        
        outputBuilder.append("CipherText:;");
        outputBuilder.append(cipherText + "\n");
        
        outputBuilder.append("TempoDecodifica:;");
        outputBuilder.append(getTime() + "\n");
        
        outputBuilder.append("PlainText/CipherText:;");
        outputBuilder.append(getPlainTextCipherTextRatio() + "\n");
        
        
        return outputBuilder.toString();
    }
    
    //Rapporto tra PlainText e CipherText
    public double getPlainTextCipherTextRatio(){
        return (double) getChipherText().length() / (getPlainText().length() * 8);
    }

}//end class
