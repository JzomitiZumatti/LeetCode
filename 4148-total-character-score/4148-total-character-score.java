class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq = new int[26];
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            freq[c - 'a']++;
        }
        int ans = 0;
        for (int i = 0; i < chars.length(); i++) {
            char c = chars.charAt(i);
            int n = freq[c - 'a'];
            int l = limits[i];
            ans += Math.min(n, l);
        }
        return ans;
    }
}