package progettoasd.tree;

/**
 *
 * @author Alessio
 */
public class HuffmanNode {

    private char letter;
    private int frequency;
    private HuffmanNode leftChild;
    private HuffmanNode rightChild;

    public HuffmanNode(char letter, int frequency) {
        this.letter = letter;
        this.frequency = frequency;
    }

    public void setLeftChild(HuffmanNode node) {
        leftChild = node;
    }

    public void setRightChild(HuffmanNode node) {
        rightChild = node;
    }
    
    public HuffmanNode getLeftChild() {
        return leftChild;
    }

    public HuffmanNode getRightChild() {
        return rightChild;
    }
    
    public int getFrequency(){
        return frequency;
    }
    
    public char getLetter(){
        return letter;
    }
    
    

}
