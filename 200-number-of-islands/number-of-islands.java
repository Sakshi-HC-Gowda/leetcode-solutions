class Solution {
    public int numIslands(char[][] grid) {
        int count = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                if (grid[i][j] == '1') {
                    count++;
                    dfs(i, j, grid);
                }
            }
        }

        return count;
    }

    private void dfs(int r, int c, char[][] grid) {

        // Boundary + water check
        if (r < 0 || c < 0 ||
            r >= grid.length || c >= grid[0].length ||
            grid[r][c] == '0') {
            return;
        }

        // Mark as visited
        grid[r][c] = '0';

        // 4 directions
        dfs(r - 1, c, grid); // up
        dfs(r + 1, c, grid); // down
        dfs(r, c - 1, grid); // left
        dfs(r, c + 1, grid); // right
    }
}