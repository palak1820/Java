import java.util.*;
public class graph1{
    public static List<List<Integer>> buildGraph(int n, int[][] edges){
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i<n; i++){
            graph.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        return graph;
    }
  public static void main(String[] args) {
      int[][] edges = {{0,1},{0,2},{1,2},{1,3},{1,4},{2,5},{3,4},{3,5}};
        int n = 6;
        List<List<Integer>> graph = buildGraph(n,edges);
        for(int i = 0; i<n; i++){
            System.out.println(i+" -> " + graph.get(i));
        }
  }
}