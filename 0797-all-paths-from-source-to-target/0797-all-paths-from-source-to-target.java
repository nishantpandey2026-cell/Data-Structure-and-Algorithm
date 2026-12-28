class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {

        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> temp = new ArrayList<>();

        dfs(0, graph, temp, ans);

        return ans;
    }

    public static void dfs(int node, int[][] graph,
                           ArrayList<Integer> temp,
                           List<List<Integer>> ans) {

        // Add current node
        temp.add(node);

        // Destination reached
        if(node == graph.length - 1) {
            ans.add(new ArrayList<>(temp));
        }
        else {

            // Explore all neighbours
            for(int i : graph[node]) {
                dfs(i, graph, temp, ans);
            }
        }

        // Backtracking
        temp.remove(temp.size() - 1);
    }
}