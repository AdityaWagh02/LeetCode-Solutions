class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int total=0;
        for( int i=1;i<n;i++){
            int s=prices[i]-prices[i-1];
            if(s>=0){total+=s;}
        }
        return total;
    }
}