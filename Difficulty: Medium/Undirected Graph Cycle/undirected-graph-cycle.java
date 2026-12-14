class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int v=adj.size();
        int[]visited=new int[v];
        Arrays.fill(visited,0);
        for(int i=0;i<v;i++){
            if(visited[i]==0){
            if(dfs(i,-1,visited,adj)==true){
                return true;
            }
          }
        }
        return false;
        
    }
    public static boolean dfs(int node,int parent,int[]visited,ArrayList<ArrayList<Integer>>adj){
        visited[node]=1;
        for(int adjacent:adj.get(node)){
            if(visited[adjacent]==0){
                if(dfs(adjacent,node,visited,adj)==true){
                    return true;
                }
            
            }
            else if(adjacent!=parent){
                return true;
            }
        }
        return false;
    }
}