class Solution {
    public List<Integer> zigzagTraversal(int[][] grid) {
        List<Integer> ans = new ArrayList<>();
        boolean flag = true;
        for (int i = 0; i < grid.length; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < grid[i].length; j++) {
                    int n = grid[i][j];
                    if (flag) {
                        ans.add(n);
                        flag = false;
                    } else {
                        flag = true;
                    }
                }
            } else {
                for (int j = grid[i].length - 1; j >= 0; j--) {
                    int n = grid[i][j];
                    if (flag) {
                        ans.add(n);
                        flag = false;
                    } else {
                        flag = true;
                    }
                }
            }
        }
        return ans;
    }
}