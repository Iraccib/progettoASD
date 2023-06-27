package progettoasd.tree;

public class HuffmanTreeNode {

    private char character;
    private int frequency;
    private HuffmanTreeNode leftChild = null;
    private HuffmanTreeNode rightChild = null;

    public HuffmanTreeNode(char character, int frequency) {
        this.character = character;
        this.frequency = frequency;
    }
    
    public HuffmanTreeNode(int frequency) {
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
    
    public char getCharacter(){
        return character;
    }
    
    public boolean isALeaf(){
        return (rightChild == null) && (leftChild == null);
    }
    
}
