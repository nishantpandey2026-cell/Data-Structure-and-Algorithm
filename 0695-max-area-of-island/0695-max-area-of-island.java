class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int row=grid.length;
        int col=grid[0].length;
        boolean[][] visited=new boolean[row][col];
        int maxArea=0;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
               if(grid[i][j]==1){
                  int temp=dfs(i,j,visited,grid);
                  maxArea=Math.max(maxArea,temp);
               }
            }
        }
        return maxArea;
    }
    public static int dfs(int row,int col,boolean[][]visited,int[][]grid){
          int n=grid.length;
          int m=grid[0].length;
          visited[row][col]=true;
          int[] delRow = {-1, 0, 1, 0};
          int[] delCol = {0, 1, 0, -1};
          int area = 1;

          for (int i = 0; i < 4; i++) {

                    int newRow = row + delRow[i];
                    int newCol = col + delCol[i];

                    if (newRow >= 0 && newRow < n &&
                         newCol >= 0 && newCol < m) {

                        if (grid[newRow][newCol] == 1 &&
                              !visited[newRow][newCol]) {

                        area += dfs(newRow, newCol, visited, grid);
                     }
                    }
                }

                    return area;
            }
}