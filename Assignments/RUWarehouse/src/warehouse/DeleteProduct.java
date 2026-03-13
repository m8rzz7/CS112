package warehouse;

/*
 * Use this class to test the deleteProduct method.
 */
public class DeleteProduct {
    public static void main(String[] args) {
        StdIn.setFile(args[0]);
        StdOut.setFile(args[1]);

        // Use this file to test deleteProduct
        int numLines = StdIn.readInt();
        Warehouse w = new Warehouse();
        for (int i = 0; i < numLines; i++) {
            String action = StdIn.readString();
            if (action.equals("add")) {
                int day = StdIn.readInt();
                int id = StdIn.readInt();
                String name = StdIn.readString();
                int stock = StdIn.readInt();
                int demand = StdIn.readInt();
                w.addProduct(id, name, stock, day, demand);
            } else if (action.equals("delete")) {
                int id = StdIn.readInt();
                w.deleteProduct(id);
            }
        }
        StdOut.print(w.toString());
    }
}
