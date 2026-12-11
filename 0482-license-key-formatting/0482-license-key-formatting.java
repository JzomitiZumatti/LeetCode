class Solution {
    public String licenseKeyFormatting(String s, int k) {
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c != '-') {
                if (Character.isAlphabetic(c)) {
                    c = Character.toUpperCase(c);
                }
                str.append(c);
            }
        }
        StringBuilder ans = new StringBuilder();
        if (str.length() % k != 0) {
            ans.append(str, 0, str.length() % k);
            ans.append('-');
            int start = str.length() % k;
            int end = start + k;
            while (end <= str.length()) {
                ans.append(str, start, end);
                start = end;
                end = start + k;
                ans.append('-');
            }
        } else {
            int start = 0;
            int end = start + k;
            while (end <= str.length()) {
                ans.append(str, start, end);
                start = end;
                end = start + k;
                ans.append('-');
            }
        }
        if (ans.length() > 1) ans.deleteCharAt(ans.length() - 1);
        return ans.toString();
    }
}