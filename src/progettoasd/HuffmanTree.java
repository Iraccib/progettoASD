package progettoasd;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import progettoasd.tree.HuffmanNode;

public class HuffmanTree {
    
    private static Map<Character, String> mapHuffmanCodes;

    public static HuffmanNode makeHuffmanTree(Map<Character, Integer> letterFrequency) {
        //Credo la coda di priorità dei nodi di Huffman
        //Comparator.comparingInt(HuffmanNode::getFrequency) crea un comparatore basato sulla frequenza (getFrequency()) degli oggetti HuffmanNode.
        PriorityQueue<HuffmanNode> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(HuffmanNode::getFrequency)); 

        //Creo i nodi di Huffman iniziali per ogni lettera con associata la frequenza
        for (Map.Entry<Character, Integer> entry : letterFrequency.entrySet()) {
            HuffmanNode node = new HuffmanNode(entry.getKey(), entry.getValue());
            priorityQueue.add(node);
        }

        //Costruisco l'albero di Huffman (da cui poi capirò la codifica di ogni lettera leggendolo)
        while (priorityQueue.size() > 1) {
            HuffmanNode leftChild = priorityQueue.poll(); //Estrae dalla coda di priorità il nodo con frequenza/priorità minore
            HuffmanNode rightChild = priorityQueue.poll(); //Estrae dalla coda di priorità il nodo con frequenza/priorità minore

            //Credo il nodo padre di left e right child, come da teoria
            //'-' indicano i nodi interni
            HuffmanNode parent = new HuffmanNode('-', leftChild.getFrequency() + rightChild.getFrequency());

            //Associo i figli al padre
            parent.setLeftChild(leftChild);
            parent.setRightChild(rightChild);

            //Aggiungo il padre alla coda di priorità (ormai i figli non ci sono più nella coda di priorità)
            priorityQueue.add(parent);
        }

        // Radice dell'albero di Huffman
        HuffmanNode root = priorityQueue.poll();
        
        return root;
    }

    //Funzione ricorsiva che legge tutti i HuffmanNode
    private static void generateVariableLengthCodes(HuffmanNode node, String code) {
        if (node == null) {
            return;
        }

        //Controllo se non è un nodo interno, entro solo se è una foglia (solo le foglie contengono le lettere)
        if (node.getLetter() != '-') {
            //Bisogna salvarci la codifica delle lettere            
            mapHuffmanCodes.put(node.getLetter(), code);
            System.out.println(node.getLetter() + ": " + code);
        }

        generateVariableLengthCodes(node.getLeftChild(), code + "0");
        generateVariableLengthCodes(node.getRightChild(), code + "1");
    }
    
    public static Map<Character, String> getMapHuffmanCodes(HuffmanNode root){
        //Resetto l'huffman code salvato in precedenza
        mapHuffmanCodes = new HashMap<>();
        
        //Genero l'Huffman code
        generateVariableLengthCodes(root, "");
                
        return mapHuffmanCodes;
    }
}
