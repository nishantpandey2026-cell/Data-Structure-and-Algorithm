class Solution {
    public int minReorder(int n, int[][] connections) {
        //first we need the direction away from zero
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        ArrayList<ArrayList<Integer>>adj1=new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            adj1.add(new ArrayList<>());
        }

        for (int[] edge : connections) {
             int u = edge[0];
             int v = edge[1];
              adj.get(u).add(v);
              adj.get(v).add(u);
              adj1.get(u).add(v);
        }
        
        int count=0;
        int[] vis=new int[n];
        int ans=dfs(0,adj,adj1,vis);
        return ans;

    }
  public static int dfs(int node,
        ArrayList<ArrayList<Integer>> adj,
        ArrayList<ArrayList<Integer>> adj1,
        int[] vis) {

    vis[node] = 1;
    int count = 0;

    for(int neighbour : adj.get(node)) {

        if(vis[neighbour] == 0) {

            if(adj1.get(node).contains(neighbour)){
                count++;
            }

            count += dfs(neighbour, adj, adj1, vis);
        }
    }

    return count;
}
}