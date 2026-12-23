class Solution {
    public void rotate(int[] nums, int k) {

        int n = nums.length;
        k = k % n;

        // Reverse entire array
        rev(nums, 0, n - 1);

        // Reverse first k elements
        rev(nums, 0, k - 1);

        // Reverse remaining elements
        rev(nums, k, n - 1);
    }

    private void rev(int[] arr, int i, int j) {
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }
    }
}