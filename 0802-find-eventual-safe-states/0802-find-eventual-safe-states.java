class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] vis = new int[n];
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (vis[i] == 0) {
                dfs(i, graph, vis);
            }

            if (vis[i] == 2) {
                ans.add(i);
            }
        }

        return ans;
    }

    public static boolean dfs(int node, int[][] graph, int[] vis) {
        vis[node] = 1;

        for (int i = 0; i < graph[node].length; i++) {
            int neighbour = graph[node][i];

            if (vis[neighbour] == 1) {
                return true;
            }

            if (vis[neighbour] == 0) {
                if (dfs(neighbour, graph, vis)) {
                    return true;
                }
            }
        }

        vis[node] = 2;
        return false;
    }
}