class Solution {
    public String[] assignUmbrella(int[] rain) {
        String[] ans = new String[rain.length];
        int a = 0;
        int b = 0;
        for (int i = 0; i < rain.length; i++) {
            if (rain[i] == 0) ans[i] = "None";
            if (rain[i] == 1 && i + 1 < rain.length && rain[i + 1] == 1) {
                if (a > b) {
                    b++;
                    ans[i] = "Bob";
                } else {
                    a++;
                    ans[i] = "Alice";
                }
            } else if (rain[i] == 1) {
                b++;
                ans[i] = "Bob";
            }
        }
        return ans;
    }
}