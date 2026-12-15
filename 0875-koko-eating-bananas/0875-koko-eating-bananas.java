class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < piles.length; i++) {
            if (piles[i] > max) {
                max = piles[i];
            }
            if (piles[i] < min) {
                min = piles[i];
            }
        }
        
        int left = 1;
        int right = max;

        int result = 0;

        while (left <= right) {
            int k = left + (right - left) / 2;

            long countHr = 0;
            for (int i = 0; i < piles.length; i++) {

                int q = piles[i] / k;
                q += piles[i] % k > 0 ? 1 : 0;
                countHr += q;
            }
            if (countHr > h) {
                left = k + 1;
            } else if (countHr <= h) {
                right = k - 1;
                result = k;
            }
        }
        return result;
    }

}
