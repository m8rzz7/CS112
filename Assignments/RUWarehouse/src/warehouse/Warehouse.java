package warehouse;

/*
 *
 * This class implements a warehouse on a Hash Table like structure, 
 * where each entry of the table stores a priority queue. 
 * Due to your limited space, you are unable to simply rehash to get more space. 
 * However, you can use your priority queue structure to delete less popular items 
 * and keep the space constant.
 * 
 * @author Ishaan Ivaturi
 */ 
public class Warehouse {
    private Sector[] sectors;
    
    // Initializes every sector to an empty sector
    public Warehouse() {
        sectors = new Sector[10];

        for (int i = 0; i < 10; i++) {
            sectors[i] = new Sector();
        }
    }
    
    /**
     * Provided method, code the parts to add their behavior
     * @param id The id of the item to add
     * @param name The name of the item to add
     * @param stock The stock of the item to add
     * @param day The day of the item to add
     * @param demand Initial demand of the item to add
     */
    public void addProduct(int id, String name, int stock, int day, int demand) {
        evictIfNeeded(id);
        addToEnd(id, name, stock, day, demand);
        fixHeap(id);
    }

    /**
     * Add a new product to the end of the correct sector
     * Requires proper use of the .add() method in the Sector class
     * @param id The id of the item to add
     * @param name The name of the item to add
     * @param stock The stock of the item to add
     * @param day The day of the item to add
     * @param demand Initial demand of the item to add
     */
    private void addToEnd(int id, String name, int stock, int day, int demand) {
        // IMPLEMENT THIS METHOD
        Product prod = new Product(id, name, stock, day, demand);
        int secNum = (id%10);
        sectors[secNum].add(prod);
    }


    /**
     * Fix the heap structure of the sector, assuming the item was already added
     * Requires proper use of the .swim() and .getSize() methods in the Sector class
     * @param id The id of the item which was added
     */
    private void fixHeap(int id) {
        // IMPLEMENT THIS METHOD
        int secNum = (id%10);
        for (int i = sectors[secNum].getSize(); i >= 1; i --){
            sectors[secNum].swim(i);
        }
    }

    /**
     * Delete the least popular item in the correct sector, only if its size is 5 while maintaining heap
     * Requires proper use of the .swap(), .deleteLast(), and .sink() methods in the Sector class
     * @param id The id of the item which is about to be added
     */
    private void evictIfNeeded(int id) {
        // IMPLEMENT THIS METHOD
        int secNum = (id%10);
        if (sectors[secNum].getSize() == 5){
            // swap first and last 
            sectors[secNum].swap(1, sectors[secNum].getSize());
            // deletes last (old first, least popular item)
            sectors[secNum].deleteLast();
            // moves most popular back to the end
            sectors[secNum].sink(1);
        }
    }

    /**
     * Update the stock of some item by some amount
     * Requires proper use of the .getSize() and .get() methods in the Sector class
     * Requires proper use of the .updateStock() method in the Product class
     * @param id The id of the item to restock
     * @param amount The amount by which to update the stock
     */
    public void restockProduct(int id, int amount) {
        // IMPLEMENT THIS METHOD
        int secNum = (id%10);
        for (int i = 1; i <= sectors[secNum].getSize(); i ++){
            if (sectors[secNum].get(i).getId() == id){
                sectors[secNum].get(i).updateStock(amount);
                break;
            }
        }
    }
    
    /**
     * Delete some arbitrary product while maintaining the heap structure in O(logn)
     * Requires proper use of the .getSize(), .get(), .swap(), .deleteLast(), .sink() and/or .swim() methods
     * Requires proper use of the .getId() method from the Product class
     * @param id The id of the product to delete
     */
    public void deleteProduct(int id) {
        // IMPLEMENT THIS METHOD
        int secNum = (id%10);
        for(int i = 1; i <= sectors[secNum].getSize(); i ++){
            if (sectors[secNum].get(i).getId() == id){
                // swap current index with last
                if (i != sectors[secNum].getSize()){
                    sectors[secNum].swap(i, sectors[secNum].getSize());
                    sectors[secNum].deleteLast();
                    sectors[secNum].sink(i);
                }
                else{
                    sectors[secNum].deleteLast();
                }
                
            }

        }
    }
    
    /**
     * Simulate a purchase order for some product
     * Requires proper use of the getSize(), sink(), get() methods in the Sector class
     * Requires proper use of the getId(), getStock(), setLastPurchaseDay(), updateStock(), updateDemand() methods
     * @param id The id of the purchased product
     * @param day The current day
     * @param amount The amount purchased
     */
    public void purchaseProduct(int id, int day, int amount) {
        // IMPLEMENT THIS METHOD
        int secNum = (id%10);
        int negative = (amount)*(-1);

        for (int i =1; i <= sectors[secNum].getSize(); i ++){
            if (sectors[secNum].get(i).getId() == id){
                if(amount > sectors[secNum].get(i).getStock()){
                    return;
                }else{
                    sectors[secNum].get(i).setLastPurchaseDay(day);
                    sectors[secNum].get(i).updateStock(negative);
                    sectors[secNum].get(i).updateDemand(amount);
                    sectors[secNum].sink(i);
                }
            }
        }
    }
    
    /**
     * Construct a better scheme to add a product, where empty spaces are always filled
     * @param id The id of the item to add
     * @param name The name of the item to add
     * @param stock The stock of the item to add
     * @param day The day of the item to add
     * @param demand Initial demand of the item to add
     */
    public void betterAddProduct(int id, String name, int stock, int day, int demand) {
        // IMPLEMENT THIS METHOD
        int secNum = (id%10);

        // sector is full
        if (sectors[secNum].getSize() == 5){ 
            int newSec = nextEmpSector(id);                                                                              
            // next empty doesn't loop back
            if(newSec != secNum){ 
                Product prod = new Product(id, name, stock, day, demand);
                sectors[newSec].add(prod);
                //betterAddToEnd(id, name, stock, day, demand, newSec);
                fixHeap(newSec); 
            }
            // else, evict from orig bc looped back 
            else {                                          
                evictIfNeeded(id);
                addToEnd(id, name, stock, day, demand);
                fixHeap(id); 
            }
        } 
        // sector is not full B) LET'SSS GOOOOOO 
        else{       
            addToEnd(id, name, stock, day, demand);
            fixHeap(id);
        } 
    }

    // helper method
    private int nextEmpSector(int id){
        int sec = (id%10);
        int newSec = (id +1)%10;
        while (newSec != sec){
            if (sectors[newSec].getSize() == 5){
                newSec = (newSec +1)%10;
            }
            else{
                return newSec;
            }
        }
        return sec;
        /*if (sectors[sec].getSize() == 5){
            return nextEmpSector(sec +1);
        }
        return sec; */       
    }

    /*  helper method
    private void betterAddToEnd(int id, String name, int stock, int day, int demand, int sec) {
        Product prod = new Product(id, name, stock, day, demand);
        sectors[sec].add(prod);
    }*/

    /*
     * Returns the string representation of the warehouse
     */
    public String toString() {
        String warehouseString = "[\n";

        for (int i = 0; i < 10; i++) {
            warehouseString += "\t" + sectors[i].toString() + "\n";
        }
        
        return warehouseString + "]";
    }

    /*
     * Do not remove this method, it is used by Autolab
     */ 
    public Sector[] getSectors () {
        return sectors;
    }
}
