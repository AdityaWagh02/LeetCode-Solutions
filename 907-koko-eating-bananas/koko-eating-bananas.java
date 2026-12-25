class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left=1;
        int right=0;

        for (int pile : piles) {
            right = Math.max(right, pile);
        }
        while(left<right){//1<n
        int mid=(left+right)/2;

        long hr=0;

        for(int p:piles){
            hr+=(p+mid-1)/mid;
        }
            if(hr<=h){
                right=mid;
            }
            else{
                left=mid+1;
            }

        }
        return left ;
    }
}