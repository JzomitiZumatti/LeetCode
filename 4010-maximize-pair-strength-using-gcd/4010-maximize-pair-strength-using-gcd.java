class Solution {
    public long maxPairStrength(int[] nums) {
        long ans = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            long a = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                long b = nums[j];
                long g = gcd(a, b);
                long m = (a * b) / (g * g);
                ans = Math.max(ans, m);
            }
        }
        return ans;
    }

    private static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}