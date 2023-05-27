package progettoasd.tree;

public class BinaryTreeNode {

    private Object info;
    private BinaryTreeNode parent;
    private BinaryTreeNode children0;
    private BinaryTreeNode children1;

    /* Crea un nodo il cui dato associato è info e i cui riferimenti parent, children0 e children1 sono nulli */
    public BinaryTreeNode(Object info) {
        this.info = info;
        this.parent = null;
        this.children0 = null;
        this.children1 = null;
    }

    /* Restituisce il dato associato con il nodo */
    public Object getInfo() {
        return info;
    }

    /* Restituisce il padre del nodo */
    public BinaryTreeNode getParent() {
        return parent;
    }

    /* Restituisce il figlio corrispondente al valore 0 (sinistro) del nodo */
    public BinaryTreeNode getChildren0() {
        return children0;
    }

    /* Restituisce il figlio corrispondente al valore 1 (destro) del nodo */
    public BinaryTreeNode getChildren1() {
        return children1;
    }

    /* Imposta il dato associato con il nodo */
    public void setInfo(Object info) {
        this.info = info;

    }

    /* Imposta il padre del nodo */
    public void setParent(BinaryTreeNode n) {
        this.parent = n;

    }

    /* Imposta il figlio corrispondente al valore 0 (sinistro) del nodo */
    public void setChildren0(BinaryTreeNode n) {
        this.children0 = n;
    }

    /* Imposta il figlio corrispondente al valore 1 (destro) del nodo */
    public void setChildren1(BinaryTreeNode n) {
        this.children1 = n;
    }

    public boolean isALeaf() {
        return (this.children1 == null) && (this.children0 == null);
    }

    /* Restituisce una descrizione testuale del nodo */
    public String toString() {
        return "" + this.info;
    }
}
