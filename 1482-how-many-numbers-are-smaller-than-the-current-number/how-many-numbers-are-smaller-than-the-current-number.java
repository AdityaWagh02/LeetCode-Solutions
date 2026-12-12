import java.util.Arrays;

class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {

        int n = nums.length;
        int[] sorted = nums.clone();
        int[] ans = new int[n];

        Arrays.sort(sorted);

        for (int i = 0; i < n; i++) {
            ans[i] = firstOccurrence(sorted, nums[i]);
        }

        return ans;
    }

    public int firstOccurrence(int[] sorted, int target) {
        for (int i = 0; i < sorted.length; i++) {
            if (sorted[i] == target) {
                return i;
            }
        }
        return -1;
    }
}