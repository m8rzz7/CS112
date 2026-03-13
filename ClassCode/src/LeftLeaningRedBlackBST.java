public class LeftLeaningRedBlackBST <K extends Comparable<K>, V> {

    private static final boolean RED   = true;
    private static final boolean BLACK = false;

    private class Node {
        K key;
        V value;
        Node left, right;
        boolean color;     // color of the parent link

        Node (K key, V value, boolean color) {
            this.key = key;
            this.value = value;
            this.color = color;
        }
    }

    private boolean isRed (Node x) {
       if (x == null) {
           return false;
       }
       return x.color == RED;
    }

    private Node root;

    public V get(K key) {
        Node x = root;
        
        while ( x != null ) {
        
            int cmp = key.compareTo(x.key);
        
            if ( cmp  < 0 ) {
                x = x.left;
            } else if ( cmp  > 0 ) {
                x = x.right;
            } else {
                return x.value;
            }
        }
        return null;
    }

    /*
     * We are switching from having the smaller of the two keys at the root 
     * to having the larger of the two keys at the root.
     */
    private Node rotateLeft(Node h) {
        assert isRed(h.right);  // assert verifies the correctness of an invariant in the code.
                                // if h.right is not red the JVM will throw an AssertionError
                                // Don't rely on assert to catch errors as it may be turned off.
        Node x = h.right;
        h.right = x.left;
        x.left = h;
        x.color = h.color; // preserve link color
        h.color = RED;
        return x; // returns new root to update parent
    }

    private Node rotateRight(Node h) {
        assert isRed(h.left);
        Node x = h.left;
        h.left = x.right;
        x.right = h;
        x.color = h.color; // preserve link color
        h.color = RED;
        return x;  // returns new root to update parent
    }

    /*
     * This situation arises when a node is inserted into a 3-node.
     * Flipping the colors the middle key is passed to its parent (splitting of the temporary 4-node).
     */ 
    private void flipColors(Node h) {
        assert !isRed(h);
        assert isRed(h.left);
        assert isRed(h.right);
        h.color = RED;
        h.left.color = BLACK;
        h.right.color = BLACK;
    }

    // Non recursive call
    public void put(Node h, K key, V val) {
        root = putKeyValuePair(h,key,val);
    }

    /*
     * Insert: this is the code we went over in class
     * 1. Do a BST insert
     * 2. Color RED the parent link of the newly inserted node.
     * 
     * Then, you could have three cases:
     * 1. Right child red; left child black: rotate left.
     * 2. Left child red; left–left grandchild red: rotate right.
     * 3. Both children red: flip colors.
     */
    private Node putKeyValuePair(Node h, K key, V val) {
        
        if (h == null) {
	    // found the place to insert
            // insert at bottom (leaf level) and color it red
            return new Node(key, val, RED);
        }
        
        int cmp = key.compareTo(h.key);
        
        if (cmp  < 0) {
            h.left  = putKeyValuePair(h.left,  key, val);
        } else if (cmp  > 0) {
            h.right = putKeyValuePair(h.right, key, val);
        } else {
            h.value = val;
        }
        
        if (isRed(h.right) && !isRed(h.left)) {
            // case 1: smallest key as parent must rotate left
            h = rotateLeft(h);
        }   
        if (isRed(h.left) && isRed(h.left.left)) {
            // case 2: balance 4-node so that middle key is root
            h = rotateRight(h);
        }
        if (isRed(h.left) && isRed(h.right)) {
            // case 3: split 4-node
            flipColors(h);
        }     
        return h;
    }

    // Traverses the tree inorder: ascending order
    // Same as BST
    public void inorder(Node x, LinkedQueue<K> q) 
    { 
        if (x == null) return; 
        inorder(x.left, q); 
        q.enqueue(x.key);  // counted towards the running time
        inorder(x.right, q); 
    } 

    public static void main (String args[]) {

        // Example from class
        // Key is an integer
        // Value is the same integer (just to make the class example)
        LeftLeaningRedBlackBST<Integer, Integer> llrbClass = new LeftLeaningRedBlackBST<Integer,Integer>();

        llrbClass.put(llrbClass.root,5,5);
        llrbClass.put(llrbClass.root,4,4);
        llrbClass.put(llrbClass.root,8,8);
        llrbClass.put(llrbClass.root,3,3);
        llrbClass.put(llrbClass.root,7,7);

        // trace this next insert with the debugger
        llrbClass.put(llrbClass.root,6,6);


        // ANOTHER EXAMPLE
        // Key is the NetID
        // Value is the Student
        LeftLeaningRedBlackBST<NetID, Student> llrb = new LeftLeaningRedBlackBST<NetID,Student>();
       
        // create netid and student objects
        NetID id = new NetID("jm123");
        Student s = new Student("John Mars",2022);
        // then insert 
        llrb.put(llrb.root, id, s);

        // OR create and insert in one line
        llrb.put(llrb.root, new NetID("ds39"), new Student("David Sun",2024));
        llrb.put(llrb.root, new NetID("af43"), new Student("Ann Fleur",2023));
        llrb.put(llrb.root, new NetID("cs87"), new Student("Caroline Smith",2022));
        llrb.put(llrb.root, new NetID("mh421"),new Student("Martha Hamilton",2024));
        llrb.put(llrb.root, new NetID("js564"),new Student("John Stewart",2022));
        llrb.put(llrb.root, new NetID("mm34"), new Student("Marc Medina",2025));

        // Retrieve all keys
        LinkedQueue<NetID> allKeysQueue = new LinkedQueue<NetID>();
        llrb.inorder(llrb.root, allKeysQueue);
        System.out.println(allKeysQueue.getSize());

        // Print all keys
        while ( !allKeysQueue.isEmpty() ) {
            System.out.println(allKeysQueue.dequeue().getID());
        }
    }
}
