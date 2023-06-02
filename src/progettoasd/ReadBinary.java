package progettoasd;

import java.io.DataInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ReadBinary {

    //Legge la sequenza di 0 ed 1 del testo criptato con Huffman
    public static String readBinarySequence(DataInputStream inputStream, int sequenceLength) throws IOException {
        //USato per concatenare le stringhe
        StringBuilder binarySequence = new StringBuilder();

        //Legge la sequenza di bit dal file a chunk di 8 bit
        for (int i = 0; i < sequenceLength; i += 8) {
            //Legge il valore byte dal file
            byte value = inputStream.readByte();

            //Converte il valore byte in una stringa binaria utilizzando il metodo Integer.toBinaryString()
            String chunk = String.format("%8s", Integer.toBinaryString(value & 0xFF)).replace(' ', '0');//replace(' ', '0'): sostituisce eventuali spazi vuoti nella stringa binaria con zeri (0)

            // Aggiungi il chunk alla sequenza di 0 ed 1
            binarySequence.append(chunk);
        }

        return binarySequence.toString();
    }
    
    //Legge la mappa dei caratteri di Huffman
    public static Map<Character, String> readHuffmanMap(DataInputStream inputStream) throws IOException {
        Map<Character, String> huffmanMap = new HashMap<>();

        //Legge la dimensione della mappa di Huffman dal file
        int mapSize = inputStream.readInt();

        //Leggere le coppie chiave-valore dalla mappa di Huffman dal file
        for (int i = 0; i < mapSize; i++) {
            //Legge il carattere dalla mappa di Huffman
            char character = inputStream.readChar();
            //Legge la lunghezza del codice Huffman per il carattere
            int codeLength = inputStream.readInt();
            //Legge il codice Huffman per il carattere come array di byte
            byte[] codeBytes = new byte[codeLength];
            //Legge in modo completo un array di byte con quantità codeBytes, dallo stream di input corrente
            inputStream.readFully(codeBytes);//Se non ci sono abbastanza byte disponibili nel flusso di input, il metodo si bloccherà 
                                               //fino a quando non saranno disponibili abbastanza byte o si verificherà un'eccezione di input/output.
                                               //
                                               //Per gestire l'errore/eccezione basta lavorare sul try () del metodo readBin() - Classe MainWindow.java
                                               //
            //Converte il codice Huffman in una stringa
            String huffmanCode = new String(codeBytes);
            //Aggiunge la coppia chiave-valore alla mappa di Huffman
            huffmanMap.put(character, huffmanCode);
        }

        return huffmanMap;
    }

}
