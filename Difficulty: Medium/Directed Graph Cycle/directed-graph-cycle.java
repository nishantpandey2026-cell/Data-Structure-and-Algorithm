class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int v=adj.size();
        boolean[]vis=new boolean[v];
        int[]path=new int[v];
        for(int i=0;i<v;i++){
            if(vis[i]==false ){
                if(bfs(i,adj,path,vis)==true){
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean bfs(int node,ArrayList<ArrayList<Integer>>adj,int[]path,boolean[]vis ){
        vis[node]=true;
        path[node]=1;
        for(int i:adj.get(node)){
            if(vis[i]==false){
                if(bfs(i,adj,path,vis)==true){
                    return true;
                }
            }
            else if(path[i]==1){
                return true;
            }
        }
        path[node]=0;
        return false;
    } 
}