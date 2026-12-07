class Solution {

    public int minDays(int[] bloomDay, int m, int k) {
        if ((long) m * k > bloomDay.length) {
            return -1;
        }

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for (int i = 0; i < bloomDay.length; i++) {
            low = Math.min(low, bloomDay[i]);
            high = Math.max(high, bloomDay[i]);
        }
        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (possible(bloomDay, mid, m, k)) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return low;
    }
    private boolean possible(int[] arr, int day, int m, int k) {

        int count = 0;
        int bouquets = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] <= day) {
                count++;

                if (count == k) {
                    bouquets++;
                    count = 0;
                }
            }
            else {
                count = 0;
            }
        }

        return bouquets >= m;
    }
}