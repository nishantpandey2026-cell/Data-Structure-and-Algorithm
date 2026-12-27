class Solution {

    public int distinctIslands(ArrayList<String> grid) {

        int n = grid.size();
        int m = grid.get(0).length();

        boolean[][] vis = new boolean[n][m];

        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid.get(i).charAt(j) == 'L' && !vis[i][j]) {

                    ArrayList<String> list = new ArrayList<>();

                    dfs(grid, i, j, vis, list, i, j);

                    set.add(list.toString());
                }
            }
        }

        return set.size();
    }

    public static void dfs(ArrayList<String> grid,
                           int row, int col,
                           boolean[][] vis,
                           ArrayList<String> list,
                           int baseRow, int baseCol) {

        int n = grid.size();
        int m = grid.get(0).length();

        vis[row][col] = true;

        int[] nrow = {-1, 1, 0, 0};
        int[] ncol = {0, 0, -1, 1};

        list.add((row - baseRow) + "," + (col - baseCol));

        for (int i = 0; i < 4; i++) {

            int newRow = row + nrow[i];
            int newCol = col + ncol[i];

            if (newRow >= 0 && newRow < n &&
                newCol >= 0 && newCol < m &&
                grid.get(newRow).charAt(newCol) == 'L' &&
                !vis[newRow][newCol]) {

                dfs(grid, newRow, newCol, vis, list,
                    baseRow, baseCol);
            }
        }
    }
}