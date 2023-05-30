package progettoasd;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class LetterFrequencyMap {

    
    /*
    Ciao Erco, non mi piace il fatto che qui utiliziamo 2 funzioni countLetterFrequency() una per i file e una per le stringhe.
    
    Io pensavo di fare 2 funzioni encode(String inputStr) e encode(String inputFile) nella classe Main così fatte:
    
    public static String encode(File inputFile) {
    
        String inputStr = converto inputFile in String;
    
        return encode(inputStr);
        
    
    }
    
    public static String encode(String inputStr) {
    
        countLetterFrequency(inputStr);
    
        eccetera...
    
    }
    
    
    È fattibile?
    Baci, baci
    DB
    */
    
    
    //Conta le lettere da un file di testo come input
    public static Map<Character, Integer> countLetterFrequency(File file) throws IOException {
        Map<Character, Integer> letterFrequency = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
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

    //Conta le lettere da una stringa come input
    public static Map<Character, Integer> countLetterFrequency(String text) {
        Map<Character, Integer> letterFrequency = new HashMap<>();

        //Converto tutti i caratteri in minuscolo per ignorarne le differenze tra Maiuscolo/minuscolo
        text = text.toLowerCase();
        //Leggo uno ad uno i caratteri della riga letta
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            //Controllo se il carattere è una lettera
            if (Character.isLetter(character)) {
                //Ricavo la frequenza del carattere e se non è mai stato trovato imposto la frequenza a 0
                int frequency = letterFrequency.getOrDefault(character, 0);
                //Incremento la frequenza del carattere riscontrato
                letterFrequency.put(character, frequency + 1);
            }
        }
        return letterFrequency;
    }

    //Stampa la tabella delle lettere con la corrispettiva frequenza
    public static void printFrequencyTable(Map<Character, Integer> letterFrequency) {

        //Ordino la tabella delle frequenze in modo decrescente
        Map<Character, Integer> sortedMap = sortByFrequency(letterFrequency);

        System.out.println("| Letter | Frequency |");
        System.out.println("|--------|-----------|");

        //Scorro tutti gli elementi (Entry) dell'oggetto Map
        for (Map.Entry<Character, Integer> entry : sortedMap.entrySet()) {
            System.out.println("|   " + entry.getKey() + "    |     " + entry.getValue() + "     |");
        }
    }

    //Ordina i valori della mappa delle frequenze delle lettere in ordine decrescente.
    private static Map<Character, Integer> sortByFrequency(Map<Character, Integer> letterFrequency) {
        //Creo una lista di estries di Map, dalla mappa delle frequenze delle lettere
        List<Map.Entry<Character, Integer>> entries = new ArrayList<>(letterFrequency.entrySet());

        //Ordinamento della lista in base ai valori in ordine decrescente utilizzando un comparatore personalizzato
        Collections.sort(entries, new Comparator<Map.Entry<Character, Integer>>() {
            @Override
            public int compare(Map.Entry<Character, Integer> entry1, Map.Entry<Character, Integer> entry2) {
                //compareTo restituisce 1 se entry2>entry1, 0 se entry2=entry1, -1 se entry2<entry1
                //Uso come argomento di confronto entry2, perché voglio ordinare le frequenze in
                //modo decrescente => entry con valori di frequenza più alti verranno posizionate prima nella lista
                return entry2.getValue().compareTo(entry1.getValue());
                //Se voglio ordinare in ordine crescente mi basta invertire entry2 con entry1                
            }
        });

        //Creazione di una nuova LinkedHashMap per mantenere l'ordine di inserimento delle voci
        Map<Character, Integer> sortedMap = new LinkedHashMap<>();

        // Inserimento delle voci nella mappa ordinata utilizzando un ciclo for-each
        entries.forEach(entry -> sortedMap.put(entry.getKey(), entry.getValue()));

        return sortedMap;
    }
}
