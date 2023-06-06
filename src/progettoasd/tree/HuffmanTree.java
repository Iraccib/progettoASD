package progettoasd.tree;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanTree {
    
    private static Map<Character, String> mapHuffmanCodes;

    public static HuffmanTreeNode createHuffmanTree(Map<Character, Integer> characterFrequency) {
        //Credo la coda di priorità dei nodi di Huffman
        //Comparator.comparingInt(HuffmanNode::getFrequency) crea un comparatore basato sulla frequenza (getFrequency()) degli oggetti HuffmanNode.
        PriorityQueue<HuffmanTreeNode> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(HuffmanTreeNode::getFrequency)); 

        //Creo i nodi di Huffman iniziali per ogni lettera con associata la frequenza
        for (Map.Entry<Character, Integer> entry : characterFrequency.entrySet()) {
            HuffmanTreeNode node = new HuffmanTreeNode(entry.getKey(), entry.getValue());
            priorityQueue.add(node);
        }

        //Costruisco l'albero di Huffman (da cui poi capirò la codifica di ogni lettera leggendolo)
        while (priorityQueue.size() > 1) {
            HuffmanTreeNode leftChild = priorityQueue.poll(); //Estrae dalla coda di priorità il nodo con frequenza/priorità minore
            HuffmanTreeNode rightChild = priorityQueue.poll(); //Estrae dalla coda di priorità il nodo con frequenza/priorità minore

            //Credo il nodo padre di left e right child, come da teoria
            //'-' indicano i nodi interni
            HuffmanTreeNode parent = new HuffmanTreeNode('-', leftChild.getFrequency() + rightChild.getFrequency());

            //Associo i figli al padre
            parent.setLeftChild(leftChild);
            parent.setRightChild(rightChild);

            //Aggiungo il padre alla coda di priorità (ormai i figli non ci sono più nella coda di priorità)
            priorityQueue.add(parent);
        }

        // Radice dell'albero di Huffman
        HuffmanTreeNode root = priorityQueue.poll();
        
        return root;
    }

    //Funzione ricorsiva che legge tutti i HuffmanNode
    private static void generateVariableLengthCodes(HuffmanTreeNode node, String code) {
        if (node == null) {
            return;
        }

        //Controllo se non è un nodo interno, entro solo se è una foglia (solo le foglie contengono le lettere)
        if (node.getCharacter() != '-') {
            
            //Equivale a controlare se un albero è fatto da SOLO UN NODO
            if(code == ""){
                code = "0"; //Imposto il codice parti a 0, perché sennò non assume alcun valore
            }
            
            //Bisogna salvarci la codifica delle lettere            
            mapHuffmanCodes.put(node.getCharacter(), code);
            System.out.println(node.getCharacter() + ": " + code);
        }

        generateVariableLengthCodes(node.getLeftChild(), code + "0");
        generateVariableLengthCodes(node.getRightChild(), code + "1");
    }
    
    public static Map<Character, String> getMapHuffmanCodes(HuffmanTreeNode root){
        //Resetto l'huffman code salvato in precedenza
        mapHuffmanCodes = new HashMap<>();
        
        //Genero l'Huffman code
        generateVariableLengthCodes(root, "");
                
        return mapHuffmanCodes;
    }
}
