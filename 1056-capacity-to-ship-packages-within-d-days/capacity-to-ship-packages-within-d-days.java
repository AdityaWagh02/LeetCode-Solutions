class Solution {
    public int shipWithinDays(int[] weights, int days) {
      int low =0,high=0;


      for( int i=0;i<weights.length;i++)  {
        low=Math.max(low,weights[i]);
        high+=weights[i];
      }


      while(low<high){
        int mid=(low+high)/2;

        int day=1;
        int sum=0;

        for(int w:weights){
            if(sum+w>mid){
                day++;
                sum=0;
            }
            sum+=w;

        }
         if (day <= days) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
      }
}