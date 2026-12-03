class Solution {
    public int majorityElement(int[] nums) {
        // for(int i=0;i<nums.length;i++){
        //     for(int j=i+1;j<nums.length;j++){
        //         if(nums[i]>nums[j]){
        //             int temp=nums[i];
        //             nums[i]=nums[j];
        //             nums[j]=temp;
        //         }
        //     }
        // }
        Arrays.sort(nums);
        int maxcount=1;
        int count=1;
        int max=nums[0];
        for(int i=0;i<nums.length-1;i++){
           if(nums[i]==nums[i+1]){
               count++;
               if(count>maxcount){
                  maxcount = count;
                    max = nums[i];
               }
               
            }
            else{
                count=1;
            }
        }
        return max;
    }
}