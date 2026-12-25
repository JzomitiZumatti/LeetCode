class Solution {
    public boolean doesValidArrayExist(int[] derived) {
        int counter = 0;
        for (int d : derived) {
            if (d == 1) counter++;
        }
        return counter % 2 == 0;
    }
}