class Solution {
    private int n;
    private boolean[] col, diag1, diag2;

    public int totalNQueens(int n) {
        this.n = n;
        col = new boolean[n];
        diag1 = new boolean[2 * n - 1];
        diag2 = new boolean[2 * n - 1];
        return solve(0);
    }

    private int solve(int row) {
        if (row == n) return 1;

        int count = 0;
        for (int c = 0; c < n; c++) {
            if (col[c] || diag1[row - c + n - 1] || diag2[row + c])
                continue;

            col[c] = diag1[row - c + n - 1] = diag2[row + c] = true;
            count += solve(row + 1);
            col[c] = diag1[row - c + n - 1] = diag2[row + c] = false;
        }
        return count;
    }
}