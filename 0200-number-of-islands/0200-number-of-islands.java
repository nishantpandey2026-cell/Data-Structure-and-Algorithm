
import java.util.Arrays;

class Solution {

    public int numIslands(char[][] grid) {

        int row = grid.length;
        int col = grid[0].length;

        boolean[][] visited = new boolean[row][col];

        int count = 0;

        for (int i = 0; i < row; i++) {

            for (int j = 0; j < col; j++) {

                // Check whether the current cell is land
                // and has not been visited.
                if (grid[i][j] == '1' && !visited[i][j]) {

                    // Found a new island.
                    count++;

                    // Visit all connected land cells.
                    dfs(i, j, grid, visited);
                }
            }
        }

        return count;
    }

    public void dfs(int row, int col,
                    char[][] grid, boolean[][] visited) {

        int n = grid.length;
        int m = grid[0].length;

        // Mark current cell as visited.
        visited[row][col] = true;

        // Four possible directions: up, right, down, left.
        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, 1, 0, -1};

        for (int i = 0; i < 4; i++) {

            int newRow = row + delRow[i];
            int newCol = col + delCol[i];

            // Check boundaries.
            if (newRow >= 0 && newRow < n &&
                newCol >= 0 && newCol < m) {

                // Explore only unvisited land.
                if (grid[newRow][newCol] == '1' &&
                    !visited[newRow][newCol]) {

                    dfs(newRow, newCol, grid, visited);
                }
            }
        }
    }
}
