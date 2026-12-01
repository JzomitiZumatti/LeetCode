class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> un = new HashSet<>();
        for (int num : nums) {
            un.add(num);
        }
        for (int num : nums) {
            int reverse = reverseNumber(num);
            if (!un.contains(reverse)) return num;
        }
        return -1;
    }

    private static int reverseNumber(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        while (n > 0) {
            stringBuilder.append(n % 10);
            n /= 10;
        }
        return Integer.parseInt(stringBuilder.toString());
    }
}