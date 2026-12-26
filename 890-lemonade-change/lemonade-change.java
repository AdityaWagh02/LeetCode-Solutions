class Solution {
    public boolean lemonadeChange(int[] bills) {
        int f=0,t=0,to=0;

        for( int i=0;i<bills.length;i++){
            if(bills[i]==5){
                f++;
                }

            else if(bills[i]==10)
                {
                if(f>0){f--;t++;}
                else{return false;}
                }

            else if(bills[i]==20){
                if(f>0 && t>0){f--;t--;to++;}
                else if (f >= 3) {
                    f -= 3;
                }
                else{return false;}
                }
            else{
                return false;
            }
        }
        return true;
    }
}