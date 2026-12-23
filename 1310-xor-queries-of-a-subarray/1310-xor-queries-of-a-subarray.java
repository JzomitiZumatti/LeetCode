class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
        int[] ans = new int[queries.length];
        int[] prefSum = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            prefSum[i + 1] = arr[i] ^ prefSum[i];
        }
        System.out.println(Arrays.toString(prefSum));
        for (int i = 0; i < queries.length; i++) {
            int[] query = queries[i];
            int s = 1;
            int a = prefSum[query[0] + 1] ^ prefSum[query[0]];
            int b = prefSum[query[1] + 1] ^ prefSum[query[0] + 1];
            ans[i] = a ^ b;
        }
        return ans;
    }
}