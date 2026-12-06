class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {

        int[] count = new int[1001];

        // Part 1: count occurrences
        for (int x : arr1) {
            count[x]++;
        }

        int[] result = new int[arr1.length];
        int idx = 0;

        // Part 2: follow the order of arr2
        for (int val : arr2) {
            while (count[val] > 0) {
                result[idx++] = val;
                count[val]--;
            }
        }

        // Part 3: leftovers in ascending order
        for (int num = 0; num <= 1000; num++) {
            while (count[num] > 0) {
                result[idx++] = num;
                count[num]--;
            }
        }

        return result;
    }
}