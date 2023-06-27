package progettoasd.binary;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;
import progettoasd.BitArray;
import progettoasd.Main;

public class WriteBinary {

    private static Map<String, Character> mapHuffmanCodes;

    public void writeBin(Map<Character, String> mapHuffmanCodes, BitArray cipherText, String pathOutputFile) throws FileNotFoundException, IOException {
        DataOutputStream outputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(pathOutputFile), Main.BUFFER_SIZE));

        //Scrive la sequenza di 0 ed 1 nel file
        WriteBinary.writeBinarySequence(outputStream, cipherText);

        // Scrivi la mappa di Huffman nel file
        WriteBinary.writeHuffmanMap(outputStream, mapHuffmanCodes);
        
        //Chiudo outputStream
        outputStream.close();
    }

    //Scrive la sequenza di 0 ed 1 nel file del testo codificato
    private static void writeBinarySequence(DataOutputStream outputStream, BitArray chipherText) throws IOException {

        //Lunghezza testo cifrato (numero bit)
        int length = chipherText.length();

        //Scrivo la lunghezza del testo cifrato, utile se il testo non è lungo a multipli di 8 bit
        //Mi permetterà di leggere il testo cifrato
        outputStream.writeInt(length);

        //Scrive la sequenza di bit nel file a chunk di 8 bit
        for (int i = 0; i < length; i += 8) {

            //Estrae il chunk di 8 bit dalla sequenza
            BitArray chunk = chipherText.getSubArray(i, Math.min(i + 8, length));

            byte value;
            
            if (chunk.length() != 8) {

                String chunkStr = chunk.toString();
                
                //Shift a sinistra di 7 bit
                chunkStr += "0000000";

                //Prendo i primi 8 bit
                chunkStr = chunkStr.substring(0, 8);
                
                //Converte il chunk in un valore byte utilizzando la base binaria (2)
                value = (byte) Integer.parseInt(chunkStr, 2);
                
            } else {
                value = chunk.getByte(0);
            }

            //Scrive il valore byte nel file
            outputStream.writeByte(value);
        }
    }

    //Scrive la mappa dei caratteri di Huffman
    private static void writeHuffmanMap(DataOutputStream outputStream, Map<Character, String> huffmanMap) throws IOException {

        //Scrive la dimensione della mappa di Huffman nel file (fino a 127 caratteri diversi)
        outputStream.writeByte(huffmanMap.size());

        //Scrivere le coppie chiave-valore dalla mappa di Huffman nel file
        for (Map.Entry<Character, String> entry : huffmanMap.entrySet()) {

            //Scrive il carattere nella mappa di Huffman (2 byte per caratter)
            outputStream.writeChar(entry.getKey());
            //Scrive la lunghezza del codice Huffman per il carattere (fino a 127 bit per la codifica) 
            outputStream.writeByte(entry.getValue().length());
            //Scrive il codice Huffman per il carattere come array di byte
            outputStream.write(entry.getValue().getBytes());
        }
    }

}
