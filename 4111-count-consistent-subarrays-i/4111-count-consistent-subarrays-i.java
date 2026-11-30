class Solution {
    public int countConsistent(int[] nums) {
        int ans = 0;
        int left = 0;
        while (left < nums.length) {
            int min = nums[left];
            int or = nums[left];
            if (min == or) ans++;
            int right = left + 1;
            while (right < nums.length) {
                int n = nums[right];
                min = Math.min(min, n);
                or = or & n;
                if (min == or) ans++;
                right++;
            }
            left++;
        }
        return ans;
    }
}