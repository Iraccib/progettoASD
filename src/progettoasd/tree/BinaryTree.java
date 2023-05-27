package progettoasd.tree;

public class BinaryTree {

    private BinaryTreeNode root;

    /* Crea un albero binario vuoto */
    public BinaryTree() {
        this.root = null;
    }

    /* Restituisce true se l'albero binario è vuoto */
    public boolean isEmpty() {
        return this.root == null;
    }

    /* Restituisce la radice dell'albero */
    public BinaryTreeNode root() {
        return this.root;
    }

    /* Restituisce il nodo il cui dato associato è info, o null se tale nodo non esiste */
    public BinaryTreeNode search(Object info) {
        return searchRic(this.root, info);
    }

    private BinaryTreeNode searchRic(BinaryTreeNode n, Object info) {
        if (n != null) {
            if (n.getInfo().equals(info)) {
                return n;
            }

            BinaryTreeNode left = searchRic(n.getChildren0(), info);
            if (left != null) {
                return left;
            }

            BinaryTreeNode right = searchRic(n.getChildren1(), info);
            if (right != null) {
                return right;
            }
            return null;
        }
        return null;
    }

    /* Aggiunge la radice all'albero. Questo metodo dovrebbe essere invocato su un albero vuoto; se viene invocato su un albero non vuoto l'albero esistente viene cancellato */
    public BinaryTreeNode addRoot(Object info) {
        root = new BinaryTreeNode(info);
        return root;
    }

    /* Aggiunge un nodo con dato associato info come figlio corrispondente al valore 0 (sinistro) del nodo n */
    public BinaryTreeNode addChildren0(BinaryTreeNode n, Object info) {
        BinaryTreeNode c = new BinaryTreeNode(info);
        n.setChildren0(c);
        c.setParent(n);
        return c;
    }

    /* Aggiunge un nodo con dato associato info come figlio corrispondente al valore 1 (destro) del nodo n */
    public BinaryTreeNode addChildren1(BinaryTreeNode n, Object info) {
        BinaryTreeNode c = new BinaryTreeNode(info);
        n.setChildren1(c);
        c.setParent(n);
        return c;
    }

    /* Aggiunge l'albero l come sottoalbero corrispondente al valore 0 (sinistro) del nodo n */
    public void addChildren0Subtree(BinaryTreeNode n, BinaryTree l) {
        BinaryTreeNode lr = l.root();
        n.setChildren0(lr);
        lr.setParent(n);
    }

    /* Aggiunge l'albero r come sottoalbero corrispondente al valore 1 (destro) del nodo n */
    public void addChildren1Subtree(BinaryTreeNode n, BinaryTree r) {
        BinaryTreeNode rr = r.root();
        n.setChildren1(rr);
        rr.setParent(n);

    }

    /* Restituisce una descrizione testuale dell'albero */
    public String toString() {
        return print2(root, "");
    }

    private String print2(BinaryTreeNode n, String c) {
        String s = "";
        if (n != null) {
            s += c + n + "\n";
            s += print2(n.getChildren0(), c + " ");
            s += print2(n.getChildren1(), c + " ");
        }
        return s;
    }

    private String print3(BinaryTreeNode n) {
        String s = "(";
        if (n != null) {
            s += print3(n.getChildren0());
            s += n;
            s += print3(n.getChildren1());
        }
        s += ")";
        return s;
    }

}
