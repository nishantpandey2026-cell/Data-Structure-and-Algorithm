class Solution {
    public int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vis = new boolean[n][m];

        Queue<int[]> adj = new LinkedList<>();

        // Step 1: Add all boundary land cells
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (i == 0 || i == n - 1 || j == 0 || j == m - 1) {

                    if (grid[i][j] == 1 && !vis[i][j]) {
                        adj.add(new int[]{i, j});
                        vis[i][j] = true;
                    }
                }
            }
        }

        // Four directions
        int[] nrow = {-1, 1, 0, 0};
        int[] ncol = {0, 0, -1, 1};

        // Step 2: BFS
        while (!adj.isEmpty()) {

            int[] temp = adj.remove();

            int row = temp[0];
            int col = temp[1];

            for (int i = 0; i < 4; i++) {

                int newRow = row + nrow[i];
                int newCol = col + ncol[i];

                if (newRow >= 0 && newRow < n &&
                    newCol >= 0 && newCol < m &&
                    !vis[newRow][newCol] &&
                    grid[newRow][newCol] == 1) {

                    adj.add(new int[]{newRow, newCol});
                    vis[newRow][newCol] = true;
                }
            }
        }

        // Step 3: Count unvisited land cells
        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1 && !vis[i][j]) {
                    count++;
                }
            }
        }

        return count;
    }
}