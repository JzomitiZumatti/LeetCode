class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans = 0;
        for (int i = 0; i < nums.length; i++) {
            double min = nums[i];
            double max = nums[i];
            ans += max / min;
            int j = i + 1;
            while (j < nums.length) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                ans += max / min;
                j++;
            }
        }
        return ans;
    }
}