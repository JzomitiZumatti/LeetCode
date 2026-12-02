class Solution {
    public int countDominantElements(int[] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i == 0 && nums.length == 1) ans++;
            else if (i == 0 && nums.length > 1) {
                if (nums[i] >= nums[i + 1]) ans++;
            } else if (i == nums.length - 1) {
                if (nums[i] >= nums[i - 1]) ans++;
            } else {
                int prev = nums[i - 1];
                int curr = nums[i];
                int next = nums[i + 1];
                if (curr * 2 >= prev + next) ans++;
            }
        }
        return ans;
    }
}