class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int start = 0, end = 0;
        for (int i = 0; i < k; i++) {
            start += cardPoints[i];
        }

        int sum = start;
        for (int i = 0; i < k; i++) {
            start -= cardPoints[k - 1 - i];
            end += cardPoints[cardPoints.length - 1 - i];
            sum = Math.max(sum, start + end);
        }
        return sum;
    }
}