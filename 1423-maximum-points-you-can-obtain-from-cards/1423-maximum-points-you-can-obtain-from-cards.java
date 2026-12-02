class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int ans = Integer.MIN_VALUE;
        int n = cardPoints.length;
        int leftSum = 0;
        int rightSum = 0;
        for (int i = 0; i < k; i++) {
            leftSum += cardPoints[i];
        }
        ans = leftSum;
        int rightindex = n - 1;
        for (int i = k - 1; i >= 0; i--) {
            leftSum -= cardPoints[i];
            rightSum += cardPoints[rightindex];
            rightindex--;
            ans = Math.max(ans, leftSum + rightSum);
        }
        return ans;
    }
}