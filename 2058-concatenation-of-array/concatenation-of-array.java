class Solution {
    public int[] getConcatenation(int[] nums) {
        int m=nums.length;
        int n=m*2;
        int[] arr=new int[n];
        int j=0;
        
        for( int i=0;i<m;i++){
            arr[j]=nums[i];
            j++;
        }
          for( int i=0;i<m;i++){
            arr[j]=nums[i];
            j++;
        }
        
        return arr;
    }
}