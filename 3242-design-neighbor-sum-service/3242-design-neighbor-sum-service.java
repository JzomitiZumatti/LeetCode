class NeighborSum {
    private int[][] grid;
    public NeighborSum(int[][] grid) {
        this.grid = grid;
    }
    
    public int adjacentSum(int value) {
        int[] cord = new int[2];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                int g = grid[i][j];
                if (g == value)  {
                    cord[0] = i;
                    cord[1] = j;
                }
            }
        }
        int sum = 0;
        int a = cord[0];
        int b = cord[1];
        if (a > 0) sum += grid[a - 1][b];
        if (a < grid.length - 1) sum += grid[a + 1][b];
        if (b > 0) sum += grid[a][b - 1];
        if (b < grid[0].length - 1) sum += grid[a][b + 1];
        return sum;
    }
    
    public int diagonalSum(int value) {
        int[] cord = new int[2];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                int g = grid[i][j];
                if (g == value)  {
                    cord[0] = i;
                    cord[1] = j;
                }
            }
        }
        int sum = 0;
        int a = cord[0];
        int b = cord[1];
        if (a > 0 && b > 0) sum += grid[a - 1][b - 1];
        if (a < grid.length - 1 && b < grid[0].length - 1) sum += grid[a + 1][b + 1];
        if (a < grid.length - 1 && b > 0) sum += grid[a + 1][b - 1];
        if (a > 0 && b < grid[0].length - 1) sum += grid[a - 1][b + 1];
        return sum;
    }
}

/**
 * Your NeighborSum object will be instantiated and called as such:
 * NeighborSum obj = new NeighborSum(grid);
 * int param_1 = obj.adjacentSum(value);
 * int param_2 = obj.diagonalSum(value);
 */