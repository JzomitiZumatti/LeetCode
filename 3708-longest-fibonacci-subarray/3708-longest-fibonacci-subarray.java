class Solution {
    public int longestSubarray(int[] nums) {
        int max = 0;
        int counter = 2;
        for (int i = 2; i < nums.length; i++) {
            int a = nums[i - 2];
            int b = nums[i - 1];
            int c = nums[i];
            if (c == a + b) counter++;
            else {
                max = Math.max(max, counter);
                counter = 2;
            }
        }
        return Math.max(max, counter);
    }
}