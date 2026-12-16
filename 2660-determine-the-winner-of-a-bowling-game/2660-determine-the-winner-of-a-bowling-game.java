class Solution {
    public int isWinner(int[] player1, int[] player2) {
        int score1 = 0;
        int score2 = 0;
        boolean flag1 = false;
        boolean flag2 = false;
        int counter = 0;
        for (int i = 0; i < player1.length; i++) {
            int p = player1[i];
            if (flag1) {
                score1 += (p * 2);
                counter++;
            } else score1 += p;
            if (counter == 2) {
                flag1 = false;
                counter = 0;
            }
            if (p == 10) {
                flag1 = true;
                counter = 0;
            }
        }
        counter = 0;
        for (int i = 0; i < player2.length; i++) {
            int p = player2[i];
            if (flag2) {
                score2 += (p * 2);
                counter++;
            } else score2 += p;
            if (counter == 2) {
                flag2 = false;
                counter = 0;
            }
            if (p == 10) {
                flag2 = true;
                counter = 0;
            }
        }
        return score1 > score2 ? 1 : score1 < score2 ? 2 : 0;
    }
}