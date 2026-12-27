class Solution {
    public boolean canJump(int[] nums) {
        int maxSum=0;

        for( int i=0;i<nums.length;i++){
            if(i>maxSum){
                return false;
            }
            maxSum=Math.max(maxSum,i+nums[i]);// we add i because in array indesx start from 0
        }

        return true;
    }
}