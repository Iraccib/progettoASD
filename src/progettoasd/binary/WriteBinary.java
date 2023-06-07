package progettoasd.binary;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;

public class WriteBinary {

    private static Map<String, Character> mapHuffmanCodes;

    public void writeBin(Map<Character, String> mapHuffmanCodes, String cipherText, String pathOutputFile) {
        try (DataOutputStream outputStream = new DataOutputStream(new FileOutputStream(pathOutputFile))) {

            //Scrive la sequenza di 0 ed 1 nel file
            WriteBinary.writeBinarySequence(outputStream, cipherText);

            // Scrivi la mappa di Huffman nel file
            WriteBinary.writeHuffmanMap(outputStream, mapHuffmanCodes);

            System.out.println("File binario creato con successo: " + pathOutputFile);
        } catch (IOException e) {
            System.err.println("Errore durante la scrittura del file: " + e.getMessage());
        }
    }

    //Scrive la sequenza di 0 ed 1 nel file del testo codificato
    private static void writeBinarySequence(DataOutputStream outputStream, String chipherText) throws IOException {

        //Lunghezza testo cifrato (numero bit)
        int length = chipherText.length();

        //Scrivo la lunghezza del testo cifrato, utile se il testo non è lungo a multipli di 8 bit
        //Mi permetterà di leggere (più che altro tagliare) il testo necessario
        outputStream.writeInt(length);

        //Scrive la sequenza di bit nel file a chunk di 8 bit
        for (int i = 0; i < length; i += 8) {

            //Estrae il chunk di 8 bit dalla sequenza
            String chunk = chipherText.substring(i, Math.min(i + 8, length));

            if (chunk.length() != 8) {

                //Shift a sinistra di 7 bit
                chunk += "0000000";

                //Prendo i primi 8 bit (verificare)
                chunk = chunk.substring(0, 8);
            }

            //Converte il chunk in un valore byte utilizzando la base binaria (2)
            byte value = (byte) Integer.parseInt(chunk, 2);

            //Scrive il valore byte nel file
            outputStream.writeByte(value);
        }
    }

    //Scrive la mappa dei caratteri di Huffman
    private static void writeHuffmanMap(DataOutputStream outputStream, Map<Character, String> huffmanMap) throws IOException {

        //Scrive la dimensione della mappa di Huffman nel file (da verificare)
        outputStream.writeInt(huffmanMap.size());

        //Scrivere le coppie chiave-valore dalla mappa di Huffman nel file
        for (Map.Entry<Character, String> entry : huffmanMap.entrySet()) {
            
            //Scrive il carattere nella mappa di Huffman
            outputStream.writeChar(entry.getKey());
            //Scrive la lunghezza del codice Huffman per il carattere
            outputStream.writeInt(entry.getValue().length());
            //Scrive il codice Huffman per il carattere come array di byte
            outputStream.write(entry.getValue().getBytes());
        }
    }

}
