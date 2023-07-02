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
    private BitArray cipherText;

    private Map<Character, Integer> mapCharacterFrequency;
    private Map<Character, String> huffmanCodeMap;
    
    private long time;

    public String getPlainText() {
        return plainText;
    }
    
    public BitArray getCipherText() {
        return cipherText;
    }

    public Map<Character, String> getHuffmanCodeMap() {
        return huffmanCodeMap;
    }

    //Ritorna la dimensione (in bit) della String plainText
    //Ogni carattere è composto da 8 bit
    public int getPlainTextBitLength() {
        return plainText.getBytes().length * 8;
    }
    
    //Ritorna il tempo impiegato per la codifica (in millisecondi)
    public double getTime() {
        return (double) time / 1000000;
    }
    
    //Rapporto tra PlainText e CipherText
    public double getPlainTextCipherTextRatio(){
        return (double) getCipherText().length() / getPlainTextBitLength();
    }

    //Avvia la funzione di codifica del testo ricevuto come input
    public void encode(String inputStr) {

        plainText = inputStr;
        
        long startTime = System.nanoTime();

        //Credo la tabella che associa carattere-frequenza
        mapCharacterFrequency = countCharacterFrequency(plainText);

        //Creo l'albero di Huffman
        HuffmanTreeNode root = HuffmanTree.createHuffmanTree(mapCharacterFrequency);

        //Ottengo la mappa della codifica di Huffman
        huffmanCodeMap = HuffmanTree.getHuffmanCodeMap(root);

        //Codifico il testo
        cipherText = encodeToChiperText(plainText, huffmanCodeMap);
        
        long endTime = System.nanoTime();
        
        //Tempo impiegato per la codifica in (nanosecondi) 
       time = endTime - startTime;
    }

    //Si occupa di cifrare il testo ricevuto come input
    private BitArray encodeToChiperText(String inputText, Map<Character, String> mapHuffmanCodes) {
        cipherText = new BitArray(getEstimatedCipherTextLength());
        
        //Leggo tutti i caratteri della stringa
        for (int i = 0; i < inputText.length(); i++) {
            char character = inputText.charAt(i);
            String codeCharacter = mapHuffmanCodes.getOrDefault(character, "");
            
            cipherText.append(codeCharacter);
        }
        
        return cipherText;
    }

    //Conta le lettere da una stringa come input
    private Map<Character, Integer> countCharacterFrequency(String text) {
        Map<Character, Integer> characterFrequency = new HashMap<Character, Integer>();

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
    public void printFrequencyTable() {

        //Ordino la tabella delle frequenze in modo decrescente
        Map<Character, Integer> sortedMap = sortByFrequency(mapCharacterFrequency);

        System.out.println("| Character | Frequency |");
        System.out.println("|-----------|-----------|");

        //Scorro tutti gli elementi (Entry) dell'oggetto Map
        for (Map.Entry<Character, Integer> entry : sortedMap.entrySet()) {
            
            String character = String.valueOf(entry.getKey());
            character = character.replace("\n", "\\n");
            
            System.out.println("|   " + character + "    |     " + entry.getValue() + "     |");
        }
    }
    
    //Stampa la tabella delle lettere con la corrispettiva codifica
    public void printHuffmanCodeMap() {

        //Scorro tutti gli elementi (Entry) dell'oggetto Map
        for (Map.Entry<Character, String> entry : huffmanCodeMap.entrySet()) {
            String character = String.valueOf(entry.getKey());
            character = character.replace("\n", "\\n");
            
            System.out.println(character + ": " + entry.getValue());
        }
    }
    
    private int getEstimatedCipherTextLength(){
        
        int cipherTextLength = 0;
        
        for (Map.Entry<Character, String> entry : huffmanCodeMap.entrySet()) {
            cipherTextLength += entry.getValue().length() * mapCharacterFrequency.getOrDefault(entry.getKey(), 0);
            
        }
        return cipherTextLength;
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
    
    public String getStatisticsAsCsv(){
        StringBuilder outputBuilder = new StringBuilder();
        
        outputBuilder.append("Carattere;Codifica;Frequenza\n");
        
        for (Map.Entry<Character, String> entry : huffmanCodeMap.entrySet()) {
            String character = String.valueOf(entry.getKey());
            character = character.replace("\n", "\\n");
            character = character.replace(";", "sc");
            
            outputBuilder.append(character + ";" + entry.getValue() + ";" + mapCharacterFrequency.get(entry.getKey()) + "\n");
        }
        
        String tempPlainText;
        
        tempPlainText = plainText.replace("\n", "\\n");
        tempPlainText = tempPlainText.replace(";", "sc");
        
        outputBuilder.append("\nPlaintext:;");
        outputBuilder.append(tempPlainText + "\n");
        
        outputBuilder.append("CipherText:;");
        outputBuilder.append(cipherText + "\n");
        
        outputBuilder.append("TempoCodifica:;");
        outputBuilder.append(getTime() + "\n");
        
        outputBuilder.append("PlainText/CipherText:;");
        outputBuilder.append(getPlainTextCipherTextRatio() + "\n");
        
        
        return outputBuilder.toString();
    }

}
