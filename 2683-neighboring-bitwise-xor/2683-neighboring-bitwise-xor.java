class Solution {
    public boolean doesValidArrayExist(int[] derived) {
        int ans = 0;
        int i = 0;
        while (i < derived.length) {
            ans ^= derived[i];
            i++;
        }
        return ans == 0;
    }
}