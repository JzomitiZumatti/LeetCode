class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            int prev = i;
            int j = i + 1;
            int counter = 0;
            while (j < nums.length) {
                int diff = j - prev;
                if (isPrime(diff)) {
                    counter++;
                    prev = j;
                }
                j++;
            }
            max = Math.max(max, counter + 1);
        }
        return max;
    }

    private static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;

        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
}