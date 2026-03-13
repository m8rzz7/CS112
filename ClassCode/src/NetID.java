/*
 * We use this class as the key into a symbol table.
 * 
 * This class implements the Comparable interface.
 *  
 * The Comparable interface forces the class
 * to have the compareTo method implemented.
 * 
 * See BST.java
 */
public class NetID implements Comparable<NetID> {
    
    private String netid;

    NetID (String netid) {
        this.netid = netid;
    }
    
    public String getID () {
        return netid;
    }

    public boolean equals (Object other) {
        if ( other == null || !(other instanceof NetID )) {
            return false;
        }
        NetID o = (NetID)other;
        return netid.equals(o.netid);
    }

    public int compareTo (NetID other) {
        return netid.compareTo(other.netid);
    }
}
