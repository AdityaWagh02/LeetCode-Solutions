class Solution {
    public int eraseOverlapIntervals(int[][] nums) {
        if(nums.length==0) return 0;

        Arrays.sort(nums,(a,b)->Integer.compare(a[1],b[1])); //the 1 means 2nd col

        int rm=0;
        int last=nums[0][1];

        for( int i=1;i<nums.length;i++){
            int start=nums[i][0];
            int end=nums[i][1];

            if(start<last){
                rm++;
            }
            else{
                last=end;
            }
        }
        return rm;
    }
}