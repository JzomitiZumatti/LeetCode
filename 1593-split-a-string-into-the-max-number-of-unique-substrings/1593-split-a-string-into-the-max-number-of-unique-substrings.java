class Solution {
    public int maxUniqueSplit(String s) {
        int[] max = {0};
        Set<String> ans = new HashSet<>();
        StringBuilder str = new StringBuilder();
        backtrack(max, ans, 0, s);
        return max[0];
    }

    private static void backtrack(int[] max, Set<String> ans, int start, String s) {
        if (start == s.length()) {
            max[0] = Math.max(max[0], ans.size());
            return;
        }
        for (int i = start; i < s.length(); i++) {
            String temp = s.substring(start, i + 1);
            if (!ans.contains(temp)) {
                ans.add(temp);
                backtrack(max, ans, i + 1, s);
                ans.remove(temp);
            }
        }
    }
}