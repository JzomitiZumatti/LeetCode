class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int[]> list = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < firstList.length && j < secondList.length) {
            if (firstList[i][0] > secondList[j][1]) j++;
            else if (firstList[i][1] < secondList[j][0]) i++;
            else {
                int a = Math.max(firstList[i][0], secondList[j][0]);
                int b = Math.min(firstList[i][1], secondList[j][1]);
                list.add(new int[]{a, b});
                if (b == firstList[i][1]) i++;
                else j++;
            }
        }
        int[][] ans = new int[list.size()][2];
        for (int k = 0; k < list.size(); k++) {
            ans[k][0] = list.get(k)[0];
            ans[k][1] = list.get(k)[1];
        }
        return ans;
    }
}