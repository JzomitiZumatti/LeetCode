class Solution {
    public int minQueenMoves(int[] source, int[] target) {
        int sr = source[0];
        int sc = source[1];
        int tr = target[0];
        int tc = target[1];
        if (sr == tr && sc == tc) return 0;
        else if (sr == tr || sc == tc || Math.abs(sr - tr) == Math.abs(sc - tc)) return 1;
        else return 2;
    }

    private static boolean isOnDiagonal(int[] a, int[] b) {
        int rows = 8;
        int cols = 8;
        int sr = a[0];
        int sc = a[1];
        int tr = b[0];
        int tc = b[1];
        for (int diff = rows - 1; diff >= -(cols - 1); diff--) {
            int startRow = Math.max(0, diff);
            int endRow = Math.min(rows - 1, cols - 1 + diff);
            int counter = 0;
            for (int r = startRow; r <= endRow; r++) {
                int c = r - diff;
                if (sr == r && sc == c) counter++;
                if (tr == r && tc == c) counter++;
                if (counter == 2) return true;
            }
        }
        for (int d = 0; d <= rows + cols - 2; d++) {
            int startRow = Math.max(0, d - (cols - 1));
            int endRow = Math.min(d, rows - 1);
            int counter = 0;
            for (int r = startRow; r <= endRow; r++) {
                int c = d - r;
                if (sr == r && sc == c) counter++;
                if (tr == r && tc == c) counter++;
                if (counter == 2) return true;
            }
        }
        return false;
    }
}