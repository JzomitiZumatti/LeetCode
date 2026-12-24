class Solution {
    public int minRange(int a, int b, int c) {
        int[] nums = {a, b, c};
        Arrays.sort(nums);
        if (nums[0] + nums[1] < nums[2]) nums[2] = nums[0] + nums[1];
        return Math.max(nums[0], Math.max(nums[1], nums[2])) - Math.min(nums[0], Math.min(nums[1], nums[2]));
    }
}