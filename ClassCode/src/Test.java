import java.util.*;

public class Test {
    public static void main (String [] args){
        String filename = args[0];
        StdIn.setFile(filename);
        int count = StdIn.readInt();
        for(int i =0; i < count; i ++){
            StdOut.println(StdIn.readString());
        }
    }
}
