import java.util.Arrays;

class Solution {
    public long maximumCoins(int[][] coins, int k) {
        Arrays.sort(coins, (a, b) -> Integer.compare(a[0], b[0]));
        int n = coins.length;
        long best = 0;

        // 1) Left-aligned windows: [start, start + k - 1]
        long fullInside = 0;
        int right = 0;
        for (int left = 0; left < n; left++) {
            long start = coins[left][0];
            long end = start + k - 1;

            // Pull in every bag that fits completely before `end`.
            while (right < n && coins[right][1] <= end) {
                fullInside += bagCoins(coins[right]);
                right++;
            }

            // Add the clipped piece of the first bag that crosses `end`.
            long partialRight = 0;
            if (right < n && coins[right][0] <= end) {
                partialRight = (end - coins[right][0] + 1L) * coins[right][2];
            }

            best = Math.max(best, fullInside + partialRight);

            // Only remove coins[left] if it was actually inside fullInside.
            if (right > left) {
                fullInside -= bagCoins(coins[left]);
            } else {
                // Bag at `left` was wider than `k`, so advance `right` past it.
                right = left + 1;
            }
        }

        // 2) Right-aligned windows: [end - k + 1, end]
        long spanSum = 0;
        int left = 0;
        for (right = 0; right < n; right++) {
            long end = coins[right][1];
            long start = end - k + 1;

            spanSum += bagCoins(coins[right]);

            // Drop bags that end completely before `start`.
            while (left <= right && coins[left][1] < start) {
                spanSum -= bagCoins(coins[left]);
                left++;
            }

            // Remove the portion of coins[left] that sticks out left of `start`.
            long overhangLeft = 0;
            if (left <= right && coins[left][0] < start) {
                overhangLeft = (start - coins[left][0]) * coins[left][2];
            }

            best = Math.max(best, spanSum - overhangLeft);
        }

        return best;
    }

    private long bagCoins(int[] bag) {
        return (bag[1] - bag[0] + 1L) * bag[2];
    }
}