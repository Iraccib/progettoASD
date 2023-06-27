package progettoasd.binary;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import progettoasd.BitArray;
import progettoasd.Main;

public class ReadBinary {

    private BitArray cipherText;
    private Map<String, Character> reversedHuffmanMap;
    private int cipherTextLength = 0;

    public void readBin(String pathFile) throws FileNotFoundException, IOException {
        DataInputStream inputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(pathFile), Main.BUFFER_SIZE));

        //Capisco quanto è lunga la sequenza
        cipherTextLength = inputStream.readInt();

        //Legge la sequenza di 0 ed 1 dal file
        readBinarySequence(inputStream);

        //Taglio il testo letto per la lunghezza del testo cifrato
        cipherText.cut(cipherTextLength - 1);

        //Legge la mappa di Huffman dal file
        readHuffmanMap(inputStream);

    }

    //Legge la sequenza di 0 ed 1 del testo criptato con Huffman
    private void readBinarySequence(DataInputStream inputStream) throws IOException {

        if (cipherTextLength % 8 == 0){
            cipherText = new BitArray(cipherTextLength);
        } else {
            cipherText = new BitArray(((cipherTextLength / 8) + 1) * 8);
        }  
       
        //Legge la sequenza di bit dal file a chunk di 8 bit
        for (int i = 0; i < cipherTextLength; i += 8) {
            //Legge il valore byte dal file
            byte value = inputStream.readByte();

            //Converte il valore byte in una stringa binaria utilizzando il metodo Integer.toBinaryString()
            String chunk = String.format("%8s", Integer.toBinaryString(value & 0xFF)).replace(' ', '0');//replace(' ', '0'): sostituisce eventuali spazi vuoti nella stringa binaria con zeri (0)

            // Aggiungi il chunk alla sequenza di 0 ed 1
            cipherText.append(chunk);
        }
    }

    //Legge la mappa dei caratteri di Huffman
    private void readHuffmanMap(DataInputStream inputStream) throws IOException {

        reversedHuffmanMap = new HashMap<String, Character>();
        
        //Legge la dimensione della mappa di Huffman dal file (unsigned byte)
        int mapSize = inputStream.readByte() & 0xFF;

        //Leggere le coppie chiave-valore dalla mappa di Huffman dal file
        for (int i = 0; i < mapSize; i++) {
            //Legge il carattere dalla mappa di Huffman
            char character = inputStream.readChar();
            //Legge la lunghezza del codice Huffman per il carattere
            int codeLength = inputStream.readByte();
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
            //Aggiunge la coppia valore-chiave alla mappa di Huffman
            reversedHuffmanMap.put(huffmanCode, character);
        }

    }

    public Map<String, Character> getReversedHuffmanMap() {
        return reversedHuffmanMap;
    }

    public BitArray getCipherText() {
        return cipherText;
    }

}
