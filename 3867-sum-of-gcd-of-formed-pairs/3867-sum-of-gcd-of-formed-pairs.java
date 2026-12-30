class Solution {
    public long gcdSum(int[] nums) {
        long ans = 0L;
        long[] prefGCD = new long[nums.length];
        int i = 0;
        long max = 0L;
        while (i < nums.length) {
            int n = nums[i];
            max = Math.max(max, n);
            prefGCD[i] = gcd(n, max);
            i++;
        }
        Arrays.sort(prefGCD);
        int left = 0;
        int right = prefGCD.length - 1;
        while (left < right) {
            long a = prefGCD[left];
            long b = prefGCD[right];
            ans += gcd(a, b);
            left++;
            right--;
        }
        return ans;
    }

    private static long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}