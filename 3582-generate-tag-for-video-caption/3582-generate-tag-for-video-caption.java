class Solution {
    public String generateTag(String caption) {
        caption = caption.trim();
        String[] arr = caption.split("\\s+");
        StringBuilder ans = new StringBuilder();
        ans.append('#');
        for (int i = 0; i < arr.length; i++) {
            String str = arr[i];
            if (i == 0) ans.append(str.toLowerCase());
            else ans.append(str.substring(0, 1).toUpperCase()).append(str.substring(1).toLowerCase());
        }
        return ans.substring(0, Math.min(ans.length(), 100));
    }
}