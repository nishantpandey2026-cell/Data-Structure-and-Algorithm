class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<Integer>ans=new ArrayList<>();
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
           adj.add(new ArrayList<Integer>());
        }
        for (int[] edge :  prerequisites) {
            int u = edge[0];
            int v = edge[1];
             adj.get(v).add(u);
        }
        int[]indegree=new int[numCourses];
        for(int i=0;i<numCourses;i++){
            for(int node:adj.get(i)){
                indegree[node]++;
            }
        }
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int temp=q.poll();
            ans.add(temp);
            for(int node:adj.get(temp) ){
                indegree[node]--;
                if(indegree[node]==0){
                    q.add(node);
                }
            }
        }
       int[] result = new int[ans.size()];
        if(ans.size()!=numCourses){
            return new int[0];
        }
        for(int i = 0; i < ans.size(); i++){
             result[i] = ans.get(i);
        } 
        return result ;
    }
}