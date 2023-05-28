package progettoasd;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class LetterFrequencyMap{

    public static Map<Character, Integer> countLetterFrequency(String fileName) throws IOException {
        Map<Character, Integer> letterFrequency = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            //Leggo tutte le righe del file
            while ((line = br.readLine()) != null) {
                //Converto tutti i caratteri in minuscolo per ignorarne le differenze tra Maiuscolo/minuscolo
                line = line.toLowerCase();
                //Leggo uno ad uno i caratteri della riga letta
                for (int i = 0; i < line.length(); i++) {
                    char character = line.charAt(i);
                    //Controllo se il carattere è una lettera
                    if (Character.isLetter(character)) {
                        //Ricavo la frequenza del carattere e se non è mai stato trovato imposto la frequenza a 0
                        int frequency = letterFrequency.getOrDefault(character, 0);
                        //Incremento la frequenza del carattere riscontrato
                        letterFrequency.put(character, frequency + 1);
                    }
                }
            }
        }
        return letterFrequency;
    }

    public static void printFrequencyTable(Map<Character, Integer> letterFrequency) {
        System.out.println("| Letter | Frequency |");
        System.out.println("|--------|-----------|");

        //Scorro tutti gli elementi (Entry) dell'oggetto Map
        for (Map.Entry<Character, Integer> entry : letterFrequency.entrySet()) {
            System.out.println("|   " + entry.getKey() + "    |     " + entry.getValue() + "     |");
        }
    }
}
