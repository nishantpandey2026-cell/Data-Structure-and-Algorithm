
import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> nearest(int[][] grid) {

        int row = grid.length;
        int col = grid[0].length;

        int[][] res = new int[row][col];

        Queue<int[]> q = new LinkedList<>();

        // Step 1: Initialize result matrix with -1
        for(int i = 0; i < row; i++) {
            Arrays.fill(res[i], -1);
        }

        // Step 2: Add all cells containing 1
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {

                if(grid[i][j] == 1) {
                    q.add(new int[]{i, j});
                    res[i][j] = 0;
                }
            }
        }

        // Four directions
        int[] nrow = {-1, 1, 0, 0};
        int[] ncol = {0, 0, -1, 1};

        // Step 3: BFS traversal
        while(!q.isEmpty()) {

            int[] curr = q.poll();

            int tempRow = curr[0];
            int tempCol = curr[1];

            for(int d = 0; d < 4; d++) {

                int newRow = tempRow + nrow[d];
                int newCol = tempCol + ncol[d];

                // Boundary and visited check
                if(newRow >= 0 && newRow < row &&
                   newCol >= 0 && newCol < col &&
                   res[newRow][newCol] == -1) {

                    res[newRow][newCol] =
                        res[tempRow][tempCol] + 1;

                    q.add(new int[]{newRow, newCol});
                }
            }
        }

        // Step 4: Convert int[][] into ArrayList<ArrayList<Integer>>
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for(int i = 0; i < row; i++) {

            ArrayList<Integer> temp = new ArrayList<>();

            for(int j = 0; j < col; j++) {
                temp.add(res[i][j]);
            }

            ans.add(temp);
        }

        return ans;
    }
}
