package avengers;

public class Vertex<K extends Comparable<K>, V extends Comparable<V>> implements Comparable<Vertex<K, V>> {
    private K key;
    private V val;
    private int neighbors;
    private int degree;

    public Vertex(K key, V value){
        this.key = key;
        this.val = value;
        this.neighbors = 0;
        this.degree = 0;
    }
    public Vertex(){
        key = null;
        val = null;
    }
    public K getKey(){
        return key;
    }
    public V getValue(){
        return val;
    }
    public void setKey(K key){
        this.key = key;
    }
    public void setValue(V value){
        this.val = value;
    }
    public void addNeighbor(){
        neighbors += 1;
    }
    public void deleteNeighbor(){
        neighbors -= 1;
    }
    public void setNeighbors(int edges){
        this.neighbors = edges;
    }
    public int getNeighbors(){
        return neighbors;
    }
    public void updateDegree(){
        degree += 1;
    }
    public void setDegree(int d){
        this.degree = d;
    }
    public int getDegree(){
        return degree;
    }
    public void minusDegree(){
        degree -= 1;
    }
    public int compareTo(Vertex<K, V> o) {
        K k1 = key, k2 = o.getKey();
        if (k1.compareTo(k2) != 0) return k1.compareTo(k2);
        return val.compareTo(o.getValue());
    }
}
