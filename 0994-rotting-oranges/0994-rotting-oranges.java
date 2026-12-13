
import java.util.*;

class Solution {
    public int orangesRotting(int[][] grid) {

        int row = grid.length;
        int col = grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        int fresh = 0;

        // Direction arrays
        int[] nrow = {-1, 1, 0, 0};
        int[] ncol = {0, 0, -1, 1};

        // Step 1: Scan complete grid
        for(int a = 0; a < row; a++){
            for(int b = 0; b < col; b++){

                if(grid[a][b] == 2){
                    q.add(new int[]{a, b});
                }

                if(grid[a][b] == 1){
                    fresh++;
                }
            }
        }

        int time = 0;

        // Step 2: Perform BFS
        while(!q.isEmpty() && fresh > 0){

            int size = q.size();

            for(int c = 0; c < size; c++){

                int[] curr = q.poll();

                int tempRow = curr[0];
                int tempCol = curr[1];

                // Check four directions
                for(int d = 0; d < 4; d++){

                    int newRow = tempRow + nrow[d];
                    int newCol = tempCol + ncol[d];

                    if(newRow >= 0 && newRow < row &&
                       newCol >= 0 && newCol < col &&
                       grid[newRow][newCol] == 1){

                        grid[newRow][newCol] = 2;

                        fresh--;

                        q.add(new int[]{newRow, newCol});
                    }
                }
            }

            time++;
        }

        // Step 3: Check remaining fresh oranges
        if(fresh > 0){
            return -1;
        }

        return time;
    }
}
