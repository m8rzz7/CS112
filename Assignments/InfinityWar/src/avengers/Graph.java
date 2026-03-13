package avengers;
import java.util.*;

public class Graph<K extends Comparable<K>, T extends Comparable<T>>{

    public HashMap<Vertex<K, T>, LinkedList<Vertex<K, T>>> adjmatrix;
    public HashMap<K, Vertex<K, T>> verts;
    public HashMap<K, ArrayList<String>> weightMap;
    public int[][] numArr;
    public int V;
    public int E;
    public ArrayList<K> keys;
    public ArrayList<T> values;
    
    public Graph() {
        this.adjmatrix = new HashMap<Vertex<K, T>, LinkedList<Vertex<K, T>>>();
        this.verts = new HashMap<K, Vertex<K, T>>();
        this.weightMap = new HashMap<K, ArrayList<String>>();
        this.V = E = 0;
        this.keys = new ArrayList<K>();
        this.values = new ArrayList<T>();
    }
    public Graph(int v){
        this.V = v;
        this.E = v;
        //this.neighbors = new boolean[v][v];
        this.adjmatrix = new HashMap<Vertex<K, T>, LinkedList<Vertex<K, T>>>(V);
        this.verts = new HashMap<K, Vertex<K,T>>(V);
        this.weightMap = new HashMap<K, ArrayList<String>>(V);
        this.numArr = new int[V][V];
        this.keys = new ArrayList<K>(V);
        this.values = new ArrayList<T>(V);
    }

	public Vertex<K, T> addVertex(K key, T val) {
		Vertex<K, T> v = new Vertex<K, T>();
		v = verts.get(key);
		if (v == null) {
			v = new Vertex<K, T>(key, val);
			verts.put(key, v);
			adjmatrix.put(v, new LinkedList<Vertex<K, T>>());
			this.V += 1;
            keys.add(key);
            values.add(val);
		}
        return v;
	}
	public Vertex<K,T> getVertex(K key) {
		return verts.get(key);
	}
    public Vertex<K,T> getVertexByVal(T val) {
        int index = values.indexOf(val);
        K key = keys.get(index);
        if(hasVertex(key) == true){
            return verts.get(key);
        }
        return null;
	}
	public boolean hasVertex(K key) {
		return verts.containsKey(key);
	}
	public boolean hasEdge(K from, K to) {
		if (hasVertex(from) == false || hasVertex(to) == false){
            return false;
        }
        
        LinkedList<Vertex<K,T>> comp = adjmatrix.get(verts.get(from));
        Vertex<K, T> ver = verts.get(to);
		return comp.contains(ver);
	}   
	public void addEdge(K from, K to) {
        Vertex<K, T> v = getVertex(from);
        Vertex<K, T> w = getVertex(to);
		if (hasEdge(from, to) == true){
            return;
        }
		E += 1;
		if (v == null){
            v = addVertex(from, null);
        }
		if (w == null){
            w = addVertex(to, null);
        }

		adjmatrix.get(v).add(w);
        verts.get(from).updateDegree();
        verts.get(from).addNeighbor();

		adjmatrix.get(w).add(v);
        verts.get(to).addNeighbor();
	}
    
    public void addEdgeDirect(K from, K to) {
        Vertex<K, T> v = getVertex(from);
        Vertex<K, T> w = getVertex(to);
		if (hasEdge(from, to) == true){
            return;
        }
		E += 1;
		if (v == null){
            v = addVertex(from, null);
        }
		if (w == null){
            w = addVertex(to, null);
        }

		adjmatrix.get(v).add(w);
        verts.get(from).updateDegree();
        verts.get(from).addNeighbor();
	}
    public void deleteEdge(K from, K to){
        Vertex<K, T> v = getVertex(from);
        Vertex<K, T> w = getVertex(to);
        if(hasEdge(from, to)!= true || w == null || v == null){
            return;
        }
        E -= 1;
    }
    public void deleteVertex(K key){
        if(hasVertex(key) != true){
            return;
        }
        for(int i = 0; i < keys.size(); i ++){
            deleteEdge(key, keys.get(i));
        }
        int index = keys.indexOf(key);
        values.set(index, null);
        keys.set(index, null);
        deleteNeighbors(verts.get(key));
        adjmatrix.replace(verts.get(key), null);
        verts.remove(verts.get(key));
        verts.remove(key);
    }
    private void deleteNeighbors(Vertex<K, T> v){
        LinkedList<Vertex<K, T>> liluzivert = adjmatrix.get(v);
        for(int i = 0; i < liluzivert.size(); i ++){
            Vertex<K, T> w = liluzivert.get(i);
            adjmatrix.get(w).remove(v);
        }
    }
    public void printNeighbors(Vertex<K, T> v, String filename){
        StdOut.setFile(filename);
        LinkedList<Vertex<K, T>> liluzivert = adjmatrix.get(v);
        for(int i = 0; i < liluzivert.size(); i ++){
            StdOut.println(liluzivert.get(i).getKey());
        }
    }
    public Iterable<Vertex<K, T>> getVertices() {
		return verts.values();
	}
    public void dfs(boolean[] marked, T[] edgeTo, K key){
        int index = keys.indexOf(key);
        
        marked[index] = true;
        int size = adjmatrix.get(verts.get(key)).size();
        for(int i = 0; i < size; i ++){
            if (!marked[i]){
                edgeTo[i] = verts.get(key).getValue();
                dfs(marked, edgeTo, keys.get(index+1));
            }
        }
    }
    public String toString() {
		String s = "";
        for(Vertex<K, T> v : verts.values()){
            s += v.getKey() + ": ";
            for(Vertex<K, T> w : adjmatrix.get(v)){
                s += w.getKey() + " ";
            }
            s += "\n";
        }
        return s;
	}
}