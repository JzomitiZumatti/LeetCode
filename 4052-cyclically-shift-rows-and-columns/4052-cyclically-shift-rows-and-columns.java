class Solution {
    public int[][] cyclicShift(int n, int[][] grid, int[] rowShift, int[] colShift) {
        int[][] ans = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int shift = rowShift[i] % n;
                int index = (j - shift + n) % n;
                ans[i][index] = grid[i][j];
            }
        }
        for (int i = 0; i < n; i++) {
            grid[i] = Arrays.copyOf(ans[i], n);
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int shift = colShift[i] % n;
                int index = (j - shift + n) % n;
                ans[index][i] = grid[j][i];
            }
        }
        return ans;
    }
}