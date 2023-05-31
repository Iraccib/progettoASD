package progettoasd.tree;

public class HuffmanTreeNode {

    private char letter;
    private int frequency;
    private HuffmanTreeNode leftChild;
    private HuffmanTreeNode rightChild;

    public HuffmanTreeNode(char letter, int frequency) {
        this.letter = letter;
        this.frequency = frequency;
    }

    public void setLeftChild(HuffmanTreeNode node) {
        leftChild = node;
    }

    public void setRightChild(HuffmanTreeNode node) {
        rightChild = node;
    }
    
    public HuffmanTreeNode getLeftChild() {
        return leftChild;
    }

    public HuffmanTreeNode getRightChild() {
        return rightChild;
    }
    
    public int getFrequency(){
        return frequency;
    }
    
    public char getLetter(){
        return letter;
    }
    
}
