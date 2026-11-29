class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = 0;

        for (int i = 0; i < piles.length; i++) {
            high = Math.max(high, piles[i]);
        }

        int ans = high;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            long totalhours = 0;

            for (int i = 0; i < piles.length; i++) {
                totalhours += (piles[i] + (long) mid - 1) / mid;
            }

            if (totalhours <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}