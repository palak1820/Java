import java.util.*;
public class graph3{
    public static List<List<Integer>> buildGraph(int n, int[][] edges){
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<n;i++){
                graph.add(new ArrayList<>());
        }
        
        for(int[] edge : edges){
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        
        return graph;
        
    }
    
    public static ArrayList<Integer> dfs(int[][] edges, int n){
        List<List<Integer>> graph = buildGraph(n,edges);
        ArrayList<Integer> ans = new ArrayList<>();
        boolean[] visited = new boolean[n];
        for(int i = 0; i<n; i++){
             if(!visited[i]){
                solve(graph, ans,visited, i);
            }
        }
        return ans;
    }
    
    public static void solve( List<List<Integer>> graph, ArrayList<Integer> ans,boolean[] visited, int src){
        ans.add(src);
        visited[src] = true;
        for(int i :  graph.get(src)){
            if(!visited[i]){
                solve(graph, ans,visited, i);
            }
        }
        
    }   
    
  public static void main(String[] args) {
      int[][] edges = {{0,1},{0,2},{1,2},{1,3},{1,4},{2,5},{3,4},{3,5},{6,7},{7,8}};
        int n = 9;
        ArrayList<Integer> ans  = dfs(edges,n);
        System.out.println(ans);
        
  }
}