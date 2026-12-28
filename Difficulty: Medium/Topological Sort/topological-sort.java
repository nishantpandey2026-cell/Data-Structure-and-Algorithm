
class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();

        ArrayList<Integer> list = new ArrayList<>();
        boolean[] vis = new boolean[v];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < v; i++) {
            if (!vis[i]) {
                dfs(adj, i, vis, st);
            }
        }

        while (!st.isEmpty()) {
            list.add(st.pop());
        }

        return list;
    }

    public static void dfs(ArrayList<ArrayList<Integer>> adj,
                           int i, boolean[] vis, Stack<Integer> st) {

        vis[i] = true;

        for (int node : adj.get(i)) {
            if (!vis[node]) {
                dfs(adj, node, vis, st);
            }
        }

        // Push current node after visiting all neighbours
        st.push(i);
    }
}
