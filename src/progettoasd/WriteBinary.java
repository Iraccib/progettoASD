package progettoasd;

import java.io.DataOutputStream;
import java.io.IOException;

public class WriteBinary {

    //Scrive la sequenza di 0 ed 1 nel file del testo codificato
    public static void writeBinarySequence(DataOutputStream outputStream, String binarySequence) throws IOException {

        int length = binarySequence.length();

        //Scrive la sequenza di bit nel file a chunk di 8 bit
        for (int i = 0; i < length; i += 8) {

            //Estrae il chunk di 8 bit dalla sequenza
            String chunk = binarySequence.substring(i, Math.min(i + 8, length));

            //Converte il chunk in un valore byte utilizzando la base binaria (2)
            byte value = (byte) Integer.parseInt(chunk, 2);

            //Scrive il valore byte nel file
            outputStream.writeByte(value);
        }
    }

}
