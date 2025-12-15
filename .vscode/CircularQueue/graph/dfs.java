import java.util.*;
public class dfs{
    public static ArrayList<Integer> bfs(int[][] edges, int n,int src){
         List<List<Integer>> graph = buildGraph(n,edges);
          ArrayList<Integer> ans = new ArrayList<>();
          boolean[] visited = new boolean[n];
          Queue<Integer> q = new LinkedList<>();
          q.add(src);
          visited[src] = true;
          while(!q.isEmpty()){
              int val = q.remove();
              ans.add(val);
              for(int i : graph.get(val)){
                  if(!visited[i]){
                     q.add(i);
                    visited[i] = true;
                      
                  }
            }
              
        }
        return ans;
    }
    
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
    
  public static void main(String[] args) {
      int[][] edges = {{0,1},{0,2},{1,2},{1,3},{1,4},{2,5},{3,4},{3,5}};
        int n = 6;
        ArrayList<Integer> ans  = bfs(edges,n,0);
        System.out.println(ans);
        
  }
}
