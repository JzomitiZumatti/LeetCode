class Solution {
    public long maxProduct(int[] nums) {
        int[] pNums = Arrays.stream(nums)
                .map(Math::abs)
                .toArray();
        Arrays.sort(pNums);
        int n = pNums.length;
        long min = (long) pNums[0] * pNums[1];
        long max = (long) pNums[n - 1] * pNums[n - 2];
        long x = (long) Math.pow(10, 5);
        return Math.max(min * x, max * x);
    }
}