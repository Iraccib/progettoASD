package progettoasd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import progettoasd.tree.HuffmanTree;
import progettoasd.tree.HuffmanTreeNode;

public class HuffmanEncoding {

    private String plainText;
    private String cipherText;

    private Map<Character, Integer> mapCharacterFrequency;
    private Map<Character, String> huffmanCodeMap;

    public String getPlainText() {
        return plainText;
    }

    public String getCipherText() {
        return cipherText;
    }

    public Map<Character, String> getHuffmanCodeMap() {
        return huffmanCodeMap;
    }

    //Ritorna la dimensione (in bit) della string plainText
    //Ogni carattere è composto da 8 bit
    public int getPlainTextBitLength() {
        return plainText.getBytes().length * 8;
    }

    //Ritorna la dimensione (in bit) della string plainText
    //Ogni carattere rappresenta 1 bit
    public int getCipherTextBitLength() {
        return cipherText.getBytes().length;
    }

    //Avvia la funzione di codifica del testo ricevuto come input
    public void encode(String inputStr) {

        plainText = inputStr;

        //Credo la tabella che associa carattere-frequenza
        mapCharacterFrequency = countCharacterFrequency(plainText);

        //Stampo la tabella delle frequenze
        printFrequencyTable(mapCharacterFrequency);

        //Creo l'albero di Huffman
        HuffmanTreeNode root = HuffmanTree.createHuffmanTree(mapCharacterFrequency);

        //Ottengo la mappa della codifica di Huffman e la stampo
        huffmanCodeMap = HuffmanTree.getMapHuffmanCodes(root);

        //Codifico il testo
        cipherText = encodeToChiperText(plainText, huffmanCodeMap);
    }

    /*
    Cosa devo ricevere:
    Ricevo il testo
    Ricevo la codifica di Huffman
    Ricevo OUPUT_PATH (dove salvare il file codificato)
    
    Cosa restituire:
    Restituisco testo codificato in formato stringa/File
    
    Cosa devo fare: 
    Ad ogni lettera del testo in input devo associargli la codifica di Huffman
     */
    //Si occupa di cifrare il testo ricevuto come input
    private String encodeToChiperText(String inputText, Map<Character, String> mapHuffmanCodes) {
        cipherText = "";
        inputText = inputText.toLowerCase();
        //Leggo tutti i caratteri della stringa
        for (int i = 0; i < inputText.length(); i++) {
            char character = inputText.charAt(i);
            //
            //COME GESTIAMO GLI SPAZI, VIRGOLE, ACCAPI????
            //Per ora ho messo uno spazio vuoto
            //
            //Guardando online e anche l'esercitazione fatta dal prof, ogni carattere deve essere convertito
            //
            //Okay, ora codifichiamo tutti i caratteri
            //Ho eliminato la seguente riga da questa classe "if (Character.isLetter(character)) {}"
            //In cui accettavo solo le lettere
            String codeCharacter = mapHuffmanCodes.getOrDefault(character, "");
            cipherText = cipherText + codeCharacter;

        }
        return cipherText;
    }

    //Conta le lettere da una stringa come input
    private Map<Character, Integer> countCharacterFrequency(String text) {
        Map<Character, Integer> characterFrequency = new HashMap<>();

        //Converto tutti i caratteri in minuscolo per ignorarne le differenze tra Maiuscolo/minuscolo
        text = text.toLowerCase();
        //Leggo uno ad uno i caratteri della riga letta
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            //Ricavo la frequenza del carattere e se non è mai stato trovato imposto la frequenza a 0
            int frequency = characterFrequency.getOrDefault(character, 0);
            //Incremento la frequenza del carattere riscontrato
            characterFrequency.put(character, frequency + 1);
        }
        return characterFrequency;
    }

    //Stampa la tabella delle lettere con la corrispettiva frequenza
    private void printFrequencyTable(Map<Character, Integer> characterFrequency) {

        //Ordino la tabella delle frequenze in modo decrescente
        Map<Character, Integer> sortedMap = sortByFrequency(characterFrequency);

        System.out.println("| Character | Frequency |");
        System.out.println("|-----------|-----------|");

        //Scorro tutti gli elementi (Entry) dell'oggetto Map
        for (Map.Entry<Character, Integer> entry : sortedMap.entrySet()) {
            System.out.println("|   " + entry.getKey() + "    |     " + entry.getValue() + "     |");
        }
    }

    //Ordina i valori della mappa delle frequenze delle lettere in ordine decrescente.
    private Map<Character, Integer> sortByFrequency(Map<Character, Integer> characterFrequency) {
        //Creo una lista di estries di Map, dalla mappa delle frequenze delle lettere
        List<Map.Entry<Character, Integer>> entries = new ArrayList<>(characterFrequency.entrySet());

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
