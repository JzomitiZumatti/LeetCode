class Solution {
    public boolean consecutiveSetBits(int n) {
        boolean ans = false;
        String bits = Integer.toBinaryString(n);
        int counter = 0;
        for (int i = 0; i < bits.length(); i++) {
            char c = bits.charAt(i);
            if (c == '1') counter++;
            else {
                if (counter == 2 && !ans) ans = true;
                else if (counter == 2 && ans) return false;
                counter = 0;
            }
            if (counter > 2) return false;
        }
        if (counter == 2 && !ans) ans = true;
        else if (counter == 2 && ans) return false;
        return ans;
    }
}