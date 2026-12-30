class Solution {
    public long gcdSum(int[] nums) {
        long ans = 0L;
        int[] prefGCD = new int[nums.length];
        int i = 0;
        int max = 0;
        while (i < nums.length) {
            int n = nums[i];
            max = Math.max(max, n);
            prefGCD[i] = n == max ? n : gcd(n, max);
            i++;
        }
        Arrays.sort(prefGCD);
        int left = 0;
        int right = prefGCD.length - 1;
        while (left < right) {
            int a = prefGCD[left];
            int b = prefGCD[right];
            ans += gcd(a, b);
            left++;
            right--;
        }
        return ans;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}