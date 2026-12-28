class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
       ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
       boolean[]vis=new boolean[n];
       for(int i = 0; i < n; i++) {
        adj.add(new ArrayList<>());
       }
       for(int i = 0; i < edges.length; i++) {
              int u = edges[i][0];
              int v = edges[i][1];
              adj.get(u).add(v);
              adj.get(v).add(u);
        }
        dfs(source,vis,adj);
        if(vis[destination]==true){
            return true;
        }
        else
        {
            return false;
        }
    }
    public static void dfs(int node,boolean[]vis,ArrayList<ArrayList<Integer>>adj){
        vis[node]=true;
        for(int i:adj.get(node)){
            if(!vis[i]){
                dfs(i,vis,adj);
            }
        }
    }
}