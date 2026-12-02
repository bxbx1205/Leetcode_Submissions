class Solution {
    public int passThePillow(int n, int time) {
        boolean isRev = false;
        int curr = 1;
        int tempN = 1;

        for (int i = 0; i < time; i++) {
            // int counter=0;
            if (!isRev) {
                curr++;
                tempN++;
                if (tempN == n) {
                    isRev = true;
                    // tempN = ;
                }
            } else {
                curr--;
                tempN--;
                if (tempN == 1) {
                    // tempN = 0;
                    isRev = false;
                }
            }
        }

        return curr;
    }
}