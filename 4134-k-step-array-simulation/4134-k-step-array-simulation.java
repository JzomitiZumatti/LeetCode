class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int[] updated = new int[nums.length];
        int l = 0;
        while (l < k) {
            for (int i = 0; i < nums.length; i++) {
                int a = nums[i];
                int b = 0;
                if (i == 0 && a <= nums[i + 1]) a--;
                else if (i == nums.length - 1 && a > nums[i - 1]) a++;
                else if (i > 0 && i < nums.length - 1) {
                    if (a > nums[i - 1]) b++;
                    if (a <= nums[i + 1]) b--;
                }
                updated[i] = a + b;
            }
            System.arraycopy(updated, 0, nums, 0, nums.length);
            l++;
        }
        return updated;
    }
}