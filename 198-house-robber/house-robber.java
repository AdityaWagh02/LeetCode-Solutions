class Solution {
    public int rob(int[] nums) {
        int prev2 = 0; // Max money up to two houses ago
        int prev1 = 0; // Max money up to the previous house

        for (int num : nums) {
            int current = Math.max(prev1, prev2 + num);
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}
