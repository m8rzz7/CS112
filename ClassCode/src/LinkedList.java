public class LinkedList {
    
    Node front; // reference to the first Node of the LL
    
    LinkedList () {
        front = null; // no linked list
    }

    public void addFront (int item) {
        // 1. create node object with item as data
        // that points to the front node 
        Node n = new Node(item, front); // new node points to current front node position

        // 2. hook node at the beginning of the LL
        front = n; // front points to the new node that was just created 
    }

    // runnning time: O(n)
    public void print (){
        // starts on the first node (front)
        Node ptr = front; // ptr points to where front points too
        while (ptr != null) {
            // it is not the end of the LL
            System.out.print(ptr.data + " --> ");

            // ptr hops into the node of the LL
            ptr = ptr.next;
        }
        //we reached the end of the LL
        System.out.println("\\");
    }

    // running time: O(n) 
    // best case: O(1) the first item is target
    // worst case: O(n) the last item is target/target not in list
    public boolean search (int target) {

        for (Node ptr = front; ptr != null; ptr = ptr.next) {
            if (ptr.data == target) {
                return true;
            }
        }
        return false;
    }

    // running time: O(n)
    // best case: O(1) adding after the first item
    // worst case: O(n) adding after the last item
    public boolean addAfter (int item, int target){
        Node ptr = front;

        while (ptr != null && ptr.data != target){
            ptr = ptr.next; // count this towards running time
        }

        if (ptr == null){
            // target has not been found
            return false;
        }
        else {
            Node n = new Node(item, ptr.next);
            ptr.next = n;
            return true;
        }
    }

    public boolean delete (int target){
        Node ptr = front;
        Node prev = null;

        while (ptr != null && ptr.data != target){
            prev = ptr;
            ptr = ptr.next;
        }
        if (ptr == null){
            // item not found
            return false;
        }
        else if (ptr == front){
            // target is the front node
            front = front.next;
        }
        else {
            prev.next = ptr.next; 
        }
        return true;
    }

    public static void main (String [] args){
        // instantiate a LL
        LinkedList intLL = new LinkedList();
        
        intLL.addFront(4);
        intLL.addFront(2);
        intLL.addFront(1);
        intLL.addFront(0);
        intLL.print();
        intLL.addAfter(3,2);
        intLL.print();
        intLL.addAfter(5, 4);
        intLL.print();
        intLL.delete(3);
        intLL.print();
        intLL.delete(0);
        intLL.print();
    }
}