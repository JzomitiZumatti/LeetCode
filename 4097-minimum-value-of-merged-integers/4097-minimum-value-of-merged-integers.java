class Solution {
    public int minMergedInteger(int[] nums) {
        int min = Integer.MAX_VALUE;
        for (int i = 1; i < nums.length; i += 2) {
            int a = nums[i - 1];
            int b = nums[i];
            int n = (int) (a * Math.pow(10, numOfDigit(b)) + b);
            min = Math.min(min, n);
        }
        return min;
    }

    private static int numOfDigit(int num) {
        int ans = 0;
        while (num > 0) {
            num /= 10;
            ans++;
        }
        return ans;
    }
}