class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {

        int n = nums.length;
        int[] freq = new int[101];
        int[] ans = new int[n];

        // Count frequency
        for (int num : nums) {
            freq[num]++;
        }

        // Calculate prefix sum
        for (int i = 1; i <= 100; i++) {
            freq[i] += freq[i - 1];
        }

        // Build answer
        for (int i = 0; i < n; i++) {
            ans[i] = nums[i] == 0 ? 0 : freq[nums[i] - 1];
        }

        return ans;
    }
}