class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        int first=one(nums,target);
        int last=two(nums,target);

        return new  int[] {first,last};
    }

    private int two(int[] nums, int target){
        int left=0;
        int right=nums.length-1;
        int ans=-1;
        while(left<=right){
            int mid=(right+left)/2;

            if(nums[mid]==target){
                ans=mid;
                left=mid+1;
            }
            else if(nums[mid]<target){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return ans;
    }
    private int one(int[] nums, int target){
        int left=0;
        int right=nums.length-1;
        int ans=-1;

         while(left<=right){
            int mid=(right+left)/2;

            if(nums[mid]==target){
                ans=mid;
                right=mid-1;
            }
            else if(nums[mid]<target){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return ans;
    }
}