class Solution {
    public String longestPalindrome(String s) {
    int n=s.length();
    int start=0, maxlen=1;
     for(int i=0;i<n;i++ ){
        for(int j=i;j<n;j++){
                if(j-i+1>maxlen && isPalindrome(s,i,j)){
                     start = i;
                    maxlen = j - i + 1;
                }
        }
     }
    return s.substring(start,start+maxlen);
}
      private boolean isPalindrome(String s,int i,int j){
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
}
}
    