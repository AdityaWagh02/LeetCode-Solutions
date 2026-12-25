class Solution {
    public int eliminateMaximum(int[] dist, int[] speed) {
        
        int n=dist.length;
        int[] time=new int[n];
        for(int i=0;i<dist.length;i++){
            time[i]=(dist[i]+speed[i]-1)/speed[i];
        }
        Arrays.sort(time);
        for( int i=1;i<time.length;i++){
            if(time[i]<=i){return i;}
        }

        return n;
    }
}