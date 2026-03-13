import java.util.Queue;

public class RecitationBST<K extends Comparable<K>, V>{
    private Node root; // root node of the BST
    private int  size; // number of items (nodes) in the BST
    // Node class keeps the pair (key, value) together
    private class Node {
        K key;     // key that is used for searching    
        V value;   // value associated with the key
        private Node left;   // left subtree
        private Node right;  // right subtree
        public Node (K key, V value) {
            this.key   = key;
            this.value = value;
        }
    }

    public int rank(Node n, K target){ // recursive method
        int count = 0; 
        int cmp = target.compareTo(n.key);  // count towards running time

        
        if (cmp > 0){                       // ptr is less than target
            count ++;
            return rank(n.right, target);
        }
        else if (cmp <= 0){                 // ptr is greater than or equal to target 
            return rank(n.left, target);
        }
        
        return count; 
    }

    /*public Node insertion (Queue<Node> list, Node root){
        if (root.key == null){
            root.key = list.dequeue();
        }
        Node ptr = root;
        
    }*/
}
