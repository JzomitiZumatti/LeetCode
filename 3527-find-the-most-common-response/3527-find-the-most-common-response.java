class Solution {
    public String findCommonResponse(List<List<String>> responses) {
        Map<String, Integer> ans = new HashMap<>();
        List<Set<String>> un = new ArrayList<>();
        for (List<String> respons : responses) {
            un.add(new HashSet<>(respons));
        }
        for (Set<String> strings : un) {
            for (String string : strings) {
                ans.put(string, ans.getOrDefault(string, 0) + 1);
            }
        }
        int max = Integer.MIN_VALUE;
        String s = "";
        for (Map.Entry<String, Integer> entry : ans.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                s = entry.getKey();
            } else if (entry.getValue() == max) {
                s = s.compareTo(entry.getKey()) <= 0 ? s : entry.getKey();
            }
        }
        return s;
    }
}