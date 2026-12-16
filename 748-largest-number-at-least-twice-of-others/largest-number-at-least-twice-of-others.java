class Solution {
    public int dominantIndex(int[] nums) {
        int max=nums[0];
        int m=0;
        
        for( int i=0;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
        }
        for( int i=0;i<nums.length;i++){
              if(max==nums[i]){
                m= i;
            }
        }
        for( int i=0;i<nums.length;i++){
            int n=nums[i]*2;
            if(n>max && i!=m) return -1;
        }
        return m;
    }
}