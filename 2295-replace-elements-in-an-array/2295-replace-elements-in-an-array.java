class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> numPos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int n = nums[i];
            numPos.put(n, i);
        }
        for (int[] operation : operations) {
            int n = operation[0];
            int c = operation[1];
            if (numPos.containsKey(n)) {
                int val = numPos.get(n);
                numPos.remove(n);
                numPos.put(c, val);
            }
        }
        int[] ans = new int[nums.length];
        for (Map.Entry<Integer, Integer> entry : numPos.entrySet()) {
            int pos = entry.getValue();
            int n = entry.getKey();
            ans[pos] = n;
        }
        return ans;
    }
}