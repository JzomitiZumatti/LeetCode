class Solution {
    public boolean isToeplitzMatrix(int[][] matrix) {
        Set<Integer> un = new HashSet<>();
        int rows = matrix.length;
        int cols = matrix[0].length;
        for (int diff = rows - 1; diff >= -(cols - 1); diff--) {
            int startRow = Math.max(0, diff);
            int endRow = Math.min(rows - 1, cols - 1 + diff);
            for (int r = startRow; r <= endRow; r++) {
                int c = r - diff;
                un.add(matrix[r][c]);
                if (un.size() > 1) return false;
            }
            un.clear();
        }
        return true;
    }
}