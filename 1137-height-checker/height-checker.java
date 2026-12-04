class Solution {
    public int heightChecker(int[] heights) {
        int[] bew=heights.clone();
        Arrays.sort(heights);
        int ans=0;
        for(int i=0;i<heights.length;i++){
            if(heights[i]!=bew[i]){
                ans++;
            }
        }
        return ans;

    }
}