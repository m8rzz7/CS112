import edu.princeton.cs.algs4.StdIn;

public class BinarySearch {
    /*
     * 
    */
    public static int interative (Integer target, Integer[] a){

        //System.out.print(int + "search("+key+", a, "low")
        int hi = a.length;
        int lo = 0;
        String indent = "";

        while (hi > lo){
            int mid = lo + (hi-lo)/2;
            System.out.println(indent+"(" + lo + "," + mid + "," + hi + ")");

             int cmp = a[mid].compareTo(target);    // count this comparison (one array access)

             if (cmp ==0){
                System.out.println(indent+"found at: " + mid);
                return mid;
             }
             else if (cmp > 0){
                hi = mid;   // target is smaller than a[mid]
                indent += "\t";
             }
             else{
                lo = mid + 1;   // target is greater than a[mid]
                indent += "\t";
             }
        }
        return -1; //target not found
    }
    public static int recursive (Integer target, Integer [] a, int lo, int hi, String indent){
        if (hi <= lo){
            return -1;
        }
        int mid = lo + (hi-lo)/2;
        System.out.println(indent+"(" + lo + "," + mid + "," + hi + ")");

        int cmp = a[mid].compareTo(target);    // count this comparison (one array access)

        if (cmp == 0){
            System.out.println(indent+"found at: "+mid);
            return mid;
        }
        else if (cmp > 0){
            // target is less than a[mid]
            return recursive(target, a, lo, mid, indent+"\t");
        }
        else {
            // target is greater than a[mid]
            return recursive(target, a, mid +1, hi, indent+"\t");
        }
    }

    /*
     * Searches for @target 
    */
    public static void main (String[]args){

        Integer [] array = {3,5,9,12,15,17};
        System.out.print("Enter target key: ");
        int key = StdIn.readInt();
        recursive(key, array, 0, array.length, "");
        //interative(key, array);
    }
}
