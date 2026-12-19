class Solution {
    public boolean canMakeSquare(char[][] grid) {
        for (int i = 0; i < grid.length - 1; i++) {
            int b = 0;
            int w = 0;
            for (int j = 0; j < grid[i].length - 1; j++) {
                char c1 = grid[i][j];
                char c2 = grid[i][j + 1];
                char c3 = grid[i + 1][j];
                char c4 = grid[i + 1][j + 1];
                if (c1 == 'B') b++;
                else w++;
                if (c2 == 'B') b++;
                else w++;
                if (c3 == 'B') b++;
                else w++;
                if (c4 == 'B') b++;
                else w++;
                if (b >= 3 || w >= 3) return true;
                else {
                    b = 0;
                    w = 0;
                }
            }
        }
        return false;
    }
}