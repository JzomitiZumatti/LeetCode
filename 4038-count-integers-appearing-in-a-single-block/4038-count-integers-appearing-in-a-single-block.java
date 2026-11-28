class Solution {
    public int countSpecialIntegers(int[] nums) {
        int[] freq = new int[101];
        Map<Integer, int[]> numPos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            freq[num]++;
            if (!numPos.containsKey(num)) {
                numPos.putIfAbsent(num, new int[2]);
                Arrays.fill(numPos.get(num), i);
            } else {
                int currPos = numPos.get(num)[1];
                numPos.get(num)[1] = Math.max(currPos, i);
            }
        }
        int ans = 0;
        for (Map.Entry<Integer, int[]> entry : numPos.entrySet()) {
            int start = entry.getValue()[0];
            int end = entry.getValue()[1];
            int f = freq[entry.getKey()];
            if (end - start + 1 == f) ans++;
        }
        return ans;
    }
}