package avengers;

import java.util.ArrayList;

public class DFS {
    public boolean[] marked;
    public ArrayList<Integer> pathNum;
    public int path;
    private int end;
    private int[][] meow;
    public DFS(Graph<Integer, Integer> G, int s){
        path = G.values.get(s);
        //marked = new boolean [G.V];
        pathNum = new ArrayList<Integer>(G.V);
        pathNum.add(path);
        dfsPath(G, s);
    }
    public DFS(int[][] arr, int end){
        this.end = end;
        this.meow = arr;
        this.pathNum = new ArrayList<>();
        this.marked = new boolean[arr[0].length];
        dfs(0, 0);
    }
    public String pathNumString(){
        String s = "";
        for(int i = 0; i < pathNum.size(); i ++){
            s += pathNum.get(i) + "\n";
        }
        return s;
    }
    public void dfsPath(Graph<Integer, Integer> G, int key){
        Vertex<Integer, Integer> v = G.verts.get(key);
        int size = v.getDegree();
        
        for(int i = 0; i < size; i ++){
            Vertex<Integer, Integer> w = G.adjmatrix.get(v).get(i);
            int q = w.getKey();
            path += w.getValue();
            pathNum.add(path);
            dfsPath(G, q);
        }
        path -= v.getValue();
    }
    public void dfs(int s, int prev){
        if (s == end-1){
            return;
        }
        marked[s] = true;
        int i = getMinCostIndex(s, prev);
        path += meow[s][i];
        dfs(i, s); 
    }
    

    public int getMinCostIndex(int source, int prev){
        int min = Integer.MAX_VALUE;
        int minIndex = 0;

        for(int i = prev; i < meow[source].length; i ++){
            if(!marked[i] && meow[source][i] != 0){
                if(meow[source][i] < min){
                    minIndex = i;
                    min = meow[source][i];
                }
            }
        }
        return minIndex;
    }
}