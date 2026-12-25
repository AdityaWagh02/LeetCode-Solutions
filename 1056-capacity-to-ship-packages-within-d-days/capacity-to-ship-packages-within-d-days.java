class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low=0;
        int high=0;

        for( int w:weights){
            low=Math.max(low,w);
            high+=w;
        }
        while(low<high){
        int mid=(low+high)/2;
        if(solve(weights,days,mid)){high=mid;}
        else{
            low=mid+1;
        }
        }
        return low;
    }

    private boolean solve(int[] weights, int days,int mid){
        int sum=1,load=0;

        for(int w:weights){
            if(load+w>mid){
                sum++;
                load=0;
            }
            load+=w;
            if(sum>days){return false;}
        }
        return true;
    }
}