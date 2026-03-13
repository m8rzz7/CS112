public class LinkedListCycle {
    public static void main (String [] args){

    }

    public boolean checkCycle (Node head){
        Node slow = head; // n is front
        Node fast = head.next;
        while(fast != null && fast.next.next != null){
            if(fast != slow){
                slow = slow.next;
                fast = fast.next.next;
            }
            else{
                return true;
            }
        }
        return false;
    }
}
