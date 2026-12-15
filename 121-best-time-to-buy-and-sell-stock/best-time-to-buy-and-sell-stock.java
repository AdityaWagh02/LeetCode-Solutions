class Solution {
    public int maxProfit(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return 0;
        }

        // hold = max profit at the end of the day while holding 1 stock
        // sold = max profit at the end of the day not holding stock
        int hold = -nums[0];
        int sold = 0;

        for (int i = 1; i < nums.length; i++) {
            int prevHold = hold;
            int prevSold = sold;

            // Keep holding from yesterday, or buy today (single transaction -> -nums[i])
            hold = Math.max(prevHold, -nums[i]);

            // Stay not holding, or sell the stock held yesterday
            sold = Math.max(prevSold, prevHold + nums[i]);
        }

        return sold;
    }
}
