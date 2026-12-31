class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while (t > 0) {
            if (x == 100) break;
            if (x < 70) {
                if (t - fastRate >= 0) {
                    t -= fastRate;
                    x++;
                }
                else return x;
            } else {
                if (t - slowRate >= 0) {
                    t -= slowRate;
                    x++;
                }
                else return x;
            }
        }
        return x;
    }
}