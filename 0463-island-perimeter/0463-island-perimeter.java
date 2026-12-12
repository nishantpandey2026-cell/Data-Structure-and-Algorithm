
class Solution {
    public int islandPerimeter(int[][] grid) {

        // Store number of rows and columns
        int row = grid.length;
        int col = grid[0].length;

        // Stores total perimeter
        int perimeter = 0;

        // Traverse every row
        for (int i = 0; i < row; i++) {

            // Traverse every column
            for (int j = 0; j < col; j++) {

                // Process only land cells
                if (grid[i][j] == 1) {

                    // Every land cell has initially 4 sides
                    perimeter += 4;

                    // Check right neighbour
                    if (j + 1 < col && grid[i][j + 1] == 1) {
                        perimeter -= 2;
                    }

                    // Check bottom neighbour
                    if (i + 1 < row && grid[i + 1][j] == 1) {
                        perimeter -= 2;
                    }
                }
            }
        }

        // Return total perimeter
        return perimeter;
    }
}
