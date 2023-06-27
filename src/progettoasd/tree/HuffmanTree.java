package progettoasd.tree;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import progettoasd.Main;

public class HuffmanTree {
    
    private static Map<Character, String> mapHuffmanCodes;

    public static HuffmanTreeNode createHuffmanTree(Map<Character, Integer> characterFrequency) {
        //Creazione della coda di priorità dei nodi di Huffman
        //Comparator.comparingInt(HuffmanNode::getFrequency) crea un comparatore basato sulla frequenza (getFrequency()) degli oggetti HuffmanNode.
        PriorityQueue<HuffmanTreeNode> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(HuffmanTreeNode::getFrequency)); 

        //Creazione dei nodi di Huffman iniziali per ogni lettera con associata la frequenza
        for (Map.Entry<Character, Integer> entry : characterFrequency.entrySet()) {
            HuffmanTreeNode node = new HuffmanTreeNode(entry.getKey(), entry.getValue());
            priorityQueue.add(node);
        }

        //Creazione albero di Huffman (da cui poi capirò la codifica di ogni lettera leggendolo)
        while (priorityQueue.size() > 1) {
            HuffmanTreeNode leftChild = priorityQueue.poll(); //Estrae dalla coda di priorità il nodo con frequenza/priorità minore
            HuffmanTreeNode rightChild = priorityQueue.poll(); //Estrae dalla coda di priorità il nodo con frequenza/priorità minore

            //Creazione del nodo padre, di left e right child, come da teoria
            HuffmanTreeNode parent = new HuffmanTreeNode(leftChild.getFrequency() + rightChild.getFrequency());

            //Associazione dei figli al padre
            parent.setLeftChild(leftChild);
            parent.setRightChild(rightChild);

            //Aggiunge il padre alla coda di priorità (ormai i figli non ci sono più nella coda di priorità)
            priorityQueue.add(parent);
        }

        //Radice dell'albero di Huffman
        HuffmanTreeNode root = priorityQueue.poll();
        
        return root;
    }

    //Funzione ricorsiva che legge tutti i HuffmanNode
    private static void generateVariableLengthCodes(HuffmanTreeNode node, String code) {
        //Controlla se il nodo non esiste
        if (node == null) {
            return;
        }

        //Controlla se il nodo è una foglia
        if (node.isALeaf()) {
            //Salva la codifica delle lettere            
            mapHuffmanCodes.put(node.getCharacter(), code);
        }else{//Entra se è un nodo interno
            generateVariableLengthCodes(node.getLeftChild(), code + "0");
            generateVariableLengthCodes(node.getRightChild(), code + "1");
        }
    }
    
    public static Map<Character, String> getHuffmanCodeMap(HuffmanTreeNode root){
        //Resetta l'huffman code salvato in precedenza
        mapHuffmanCodes = new HashMap<>();
        
        //Controlla se l'albero è composto da un solo nodo
        if(root.isALeaf()){
            mapHuffmanCodes.put(root.getCharacter(), "0");
        }else{
            //Genera l'Huffman code
            generateVariableLengthCodes(root, "");
        }
        
        return mapHuffmanCodes;
    }
}
