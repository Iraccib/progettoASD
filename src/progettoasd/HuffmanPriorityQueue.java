/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progettoasd;

import java.util.Map;
import java.util.PriorityQueue;

/**
 *
 * @author Alessio
 */
public class HuffmanPriorityQueue {
    
    public PriorityQueue makePriorityQueue(Map<Character, Integer> letterFrequency){
        
        /* PSEUDOCODICE (-> codice pensato un minimo)
        PriorityQueue priorityQueue = new PriorityQueue (); Credo la coda di priorità
        
        Aggiungo ogni entry di letterFrequency associo un nodo (di huffman? come lo chiamiamo)
        letterFrequency.forEach(entry -> priorityQueue.add(new HuffmanNode(entry.getKey(), entry.getValue())); Nella coda di priorità mi salvo i nodi HuffmanNode
        
        //Costruisco l'albero di Huffman (da cui poi capirò la codifica per ogni lettera)
        while (priorityQueue.size() > 1) {
            HuffmanNode rightChild = priorityQueue.poll(); Estrae dalla coda di priorità il nodo con frequenza/priorità minore
            HuffmanNode leftChild = priorityQueue.poll(); Estrae dalla coda di priorità il nodo con frequenza/priorità minore
        
            parent = new HuffmanNode('Chiave_Da_Definire_per_nodo_interno', leftChild.frequency + rightChild.frequency);
            
            Associo i figli al padre
            parent.leftChild = leftChild;
            parent.rightChild = rightChild;
            
            Aggiungo il padre alla coda di priorità (ormai i figli non ci sono più nella coda di priorità)
            priorityQueue.add(parent);
        }
        
        */
        
        return null;
    }
}
