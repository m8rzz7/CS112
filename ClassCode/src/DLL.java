public class DLL<T> {
    
    private class Node<T>{

        T data;
        Node<T> previous; // refers to the previous node
        Node <T> next;   // refers to the next node
    }

    int size;
    Node<T> front; // points to the front of the LL

    public boolean isEmpty () {
        return size == 0;
        // return front == null
    }

    public void addToFront(T item){

        Node<T> meow = new Node<T>();
        meow.data = item;
        meow.next = null;
        meow.previous = null;
        // Node<T> meow just floating node with no connections :(

        if (front != null){
            // list is NOT empty
            meow.next = front;
            front.previous = meow;
        }

        front = meow; // front points to meow now :D
        size += 1;
    }

    public void print (){
        Node<T> ptr = front;
        while (ptr != null){
            System.out.print(ptr.data + " -> ");
            ptr = ptr.next;
        }
        System.out.println("\\");
    }

    public boolean delete (T target) {
        Node<T> ptr = front;
        while (ptr != null && !ptr.data.equals(target)){
            ptr = ptr.next;
        }
        if (ptr == null){
            //target not found
            return false;
        }
        ptr.previous.next = ptr.next;
        ptr.next.previous = ptr.previous;
        size -= 1;
        return true;
    }

    public static void main (String [] args){

        DLL<String> songs = new DLL<String>();

        songs.addToFront("Bad Romance");
        songs.addToFront("Girls Front");
        songs.addToFront("ASAP");
        songs.addToFront("Serve the Servants");

        songs.print();
    }
}
