class Solution {
    public int minimumAverageDifference(int[] nums) {
        int ans = 0;
        long sum = 0;
        long[] prefSum = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            long n = nums[i];
            sum += n;
            prefSum[i + 1] = prefSum[i] + n;
        }
        long min = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            long a = prefSum[i + 1] / (i + 1);
            long b = i < nums.length - 1 ? (sum - prefSum[i + 1]) / (nums.length - (i + 1)) : 0;
            long diff = Math.abs(a - b);
            if (diff == 0) return i;
            if (diff < min) {
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}