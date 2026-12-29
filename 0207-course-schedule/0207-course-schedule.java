
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        int v = numCourses;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // Create adjacency list
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<Integer>());
        }

        // Build directed graph
        for (int j = 0; j < prerequisites.length; j++) {
            adj.get(prerequisites[j][1]).add(prerequisites[j][0]);
        }

        // Calculate indegree
        int[] indegree = new int[v];

        for (int i = 0; i < v; i++) {
            for (int node : adj.get(i)) {
                indegree[node]++;
            }
        }

        // Add all nodes with indegree 0
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < v; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        int count = 0;

        // BFS
        while (!q.isEmpty()) {

            int node = q.poll();
            count++;

            for (int i : adj.get(node)) {

                indegree[i]--;

                if (indegree[i] == 0) {
                    q.add(i);
                }
            }
        }

        return count == v;
    }
}
