class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
         int row=image.length;
         int col=image[0].length;
         boolean[][]visited=new boolean[row][col];
         int num=image[sr][sc];
         image[sr][sc]=color;
         dfs(sr,sc,visited,image,num,color);
         return image;
    }
    public static void dfs(int row,int col,boolean[][]visited,int[][]image,int num,int color){
         int n=image.length;
         int m=image[0].length;
         visited[row][col]=true;
        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, 1, 0, -1};
        for(int i=0;i<4;i++){
            int newRow=row+delRow[i];
            int newCol=col+delCol[i];
            if(newRow>=0 && newRow<n && newCol>=0 && newCol<m){
                if(image[newRow][newCol]==num && !visited[newRow][newCol]){
                    image[newRow][newCol]=color;
                    dfs(newRow,newCol,visited,image,num,color);
                }
            }
        }
    } 
}