package progettoasd;

import java.io.DataInputStream;
import java.io.IOException;

public class ReadBinary {

    public static String readBinarySequence(DataInputStream inputStream, int sequenceLength) throws IOException {
        StringBuilder binarySequence = new StringBuilder();

        //Legge la sequenza di bit dal file a chunk di 8 bit
        for (int i = 0; i < sequenceLength; i += 8) {
            //Legge il valore byte dal file
            byte value = inputStream.readByte();
            
            //Converte il valore byte in una sequenza di 8 bit binari
            String chunk = String.format("%8s", Integer.toBinaryString(value & 0xFF)).replace(' ', '0');
            
            // Aggiungi il chunk alla sequenza di 0 ed 1
            binarySequence.append(chunk);
        }

        return binarySequence.toString();
    }
}
