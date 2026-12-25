class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int leftSum = 0, rightSum = 0, max = Integer.MIN_VALUE;
        for (int i = 0; i < k; i++) {
            leftSum += cardPoints[i];
        }
        max = leftSum;
        int rightIndex = cardPoints.length - 1;
        for (int i = k - 1; i >= 0; i--) {
            leftSum -= cardPoints[i];
            rightSum += cardPoints[rightIndex--];
            max = Math.max(max, leftSum + rightSum);
        }
        return max;
    }
}