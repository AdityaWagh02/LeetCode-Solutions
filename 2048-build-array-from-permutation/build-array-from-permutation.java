class Solution {
    public int[] buildArray(int[] nums) {
        int n=nums.length;
        int[] m=new int[n];

        for( int i=0;i<n;i++){
            m[i]=nums[nums[i]];
        }

        return m;
    }
}