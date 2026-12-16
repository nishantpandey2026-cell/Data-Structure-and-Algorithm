class Solution {
    public void fill(char[][] grid) {

        int row = grid.length;
        int col = grid[0].length;

        boolean[][] vis = new boolean[row][col];

        // 1. Check first and last column of every row
        for (int j = 0; j < col; j++) {

            if (grid[0][j] == 'O') {
                dfs(0, j, vis, grid);
            }

            if (row > 1 && grid[row - 1][j] == 'O') {
                dfs(row - 1, j, vis, grid);
            }
        }

        // 2. Check first and last row of every column
        for (int i = 1; i < row - 1; i++) {

            if (grid[i][0] == 'O') {
                dfs(i, 0, vis, grid);
            }

            if (col > 1 && grid[i][col - 1] == 'O') {
                dfs(i, col - 1, vis, grid);
            }
        }

        // 3. Convert unvisited O into X
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {

                if (grid[i][j] == 'O' && !vis[i][j]) {
                    grid[i][j] = 'X';
                }
            }
        }
    }

    // DFS traversal
    public static void dfs(int row, int col,
                           boolean[][] vis, char[][] grid) {

        vis[row][col] = true;

        int[] nrow = {-1, 1, 0, 0};
        int[] ncol = {0, 0, -1, 1};

        for (int i = 0; i < 4; i++) {

            int newRow = row + nrow[i];
            int newCol = col + ncol[i];

            // Check boundaries, cell value and visited status
            if (newRow >= 0 && newRow < grid.length &&
                newCol >= 0 && newCol < grid[0].length &&
                grid[newRow][newCol] == 'O' &&
                !vis[newRow][newCol]) {

                dfs(newRow, newCol, vis, grid);
            }
        }
    }
}