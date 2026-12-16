class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;

        int maxSum = 0;
        int result = 0;


        for (int i = n - k; i < n; i++) {
            maxSum += cardPoints[i];
        }

        result = maxSum;

        int leftSum = 0;
        for (int i = 0; i < k; i++) {

            leftSum += cardPoints[i];
            maxSum -= cardPoints[n - k + i];

            result = Math.max(result, leftSum + maxSum);
        }

        return result;
    }
}