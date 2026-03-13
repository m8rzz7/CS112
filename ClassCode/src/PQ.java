
/*
 * Priority Queue implementation of either a Max PQ or a Min PQ
 * 
 * This implementation uses a binary heap
 */
 public class PQ <Key extends Comparable<Key>> {
    
    public static final int MAX_PQ = 1; // largest value at the root
    public static final int MIN_PQ = 2; // smallest value at the root

    private Key[] pq;
    private int   n;    // number of items in the priority queue
    private int   mode; // is this a max pq or a min pq?

    /*
     * root is at index 1
     * @mode defines if the PQ is a Min PQ or a Min PQ
     */
    public PQ (int capacity, int mode) {
        pq = (Key[]) new Comparable[capacity+1];
        this.mode = mode; // max heap or a min heap
    }
    public boolean isEmpty () {
        return n == 0;
    }

    public void insert (Key key) {
        n += 1;
        pq[n] = key;
        swim(n);
    }

    // deletes the highest priority item (at the root)
    public Key delete() {
        Key itemToReturn = pq[1]; // root
        exch(1,n);
        n -= 1;
        sink(1);
        pq[n+1] = null; // clean up
        return itemToReturn;
    }

    private void swim(int k) {

        if ( mode == MAX_PQ ) {
            // max pq: parent is greater or equal than the children
            while ( k > 1 && pq[k/2].compareTo(pq[k]) < 0 ) { // counting towards runnig time
                // parent at index k/2 is smaller than child at index k, swap
                exch(k, k/2);
                k = k/2;
            }
        } else {
            // min pq: parent is smaller or equal than the children
            while ( k > 1 && pq[k/2].compareTo(pq[k]) > 0 ) {  // counting towards runnig time
                // parent at index k/2 is greater than child at index k, swap
                exch(k, k/2);
                k = k/2;
            }
        }
    }

    private void sink (int k) {

        if ( mode == MAX_PQ ) {
            while ( 2*k <= n ) {
                int child = 2*k;                                           // assume left child is larger
                if ( child < n && pq[child].compareTo(pq[child+1]) < 0 ) { // counting towards runnig time
                    child += 1;                                            // right child is larger than left child
                }
                if ( pq[k].compareTo(pq[child]) >= 0 ) { // counting towards runnig time
                    break;                               // stop if parent k is not greater than left child 
                }
                exch(k, child);
                k = child;
            }
        } else {
            // min pq
            while ( 2*k <= n ) {
                int child = 2*k;                                           // assume left child is smaller
                if ( child < n && pq[child].compareTo(pq[child+1]) > 0 ) { // counting towards runnig time
                    child += 1;                                            // right child is smaller than left child
                }
                if ( pq[k].compareTo(pq[child]) <= 0 ) {    // counting towards runnig time
                    break;                                  // stop if k is not smaller than left child
                }
                exch(k, child);
                k = child;
            }
        }
    }

    // exchange or swap items at index i and j
    private void exch (int i, int j) {
        Key temp = pq[i];
        pq[i] = pq[j];
        pq[j] = temp;
    }

    public static void main (String[] args) {

        // instantiates a MAX Heap
        PQ<Integer> queue = new PQ<Integer>(10, PQ.MAX_PQ);
        queue.insert(15);
        queue.insert(12);
        queue.insert(10);
        queue.insert(8);
        queue.insert(12);

        System.out.println(queue.delete());
    }
}
