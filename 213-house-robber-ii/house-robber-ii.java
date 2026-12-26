class Solution {
    public int rob(int[] nums) {
        int n=nums.length;

        if(n==0)return 0;
        if(n==1)return nums[0];

        int first=solve(nums,0,n-2);
        int last=solve(nums,1,n-1);

        return Math.max(first,last);
    }

    private int solve(int[]nums, int i,int j){
        int p1=0,p2=0;

        for(int k=i;k<=j;k++){
            int curr=Math.max(p1,p2+nums[k]);
            p2=p1;
            p1=curr;
        }

        return p1;
    }
}