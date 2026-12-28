class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int v=rooms.size();
        boolean[]vis=new boolean[v];
        bfs(0,vis,rooms);
        for(int i=0;i<v;i++){
            if(!vis[i]){
                return false;
            }
        }
        return true;
    }
    public static void bfs(int node,boolean[]vis,List<List<Integer>> rooms){
        vis[node]=true;
        for(int i : rooms.get(node)){
            if(!vis[i]){
                bfs(i,vis,rooms);
            }
        }
    }
}