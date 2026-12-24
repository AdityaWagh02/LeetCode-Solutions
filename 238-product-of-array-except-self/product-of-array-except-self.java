class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int count_zero=0,pro=1;
        int[] res=new int[n];


        for(int i=0;i<n;i++){
            if(nums[i]==0){count_zero++;}
            else{  pro=pro*nums[i];}
        }

        for(int i=0;i<n;i++){
            int num=nums[i];

            if(num!=0){
                if(count_zero>0){res[i]=0;}
                else{res[i]=pro/nums[i];}
            }
            else{
                if(count_zero>1){res[i]=0;}
                else{res[i]=pro;}
            }
        }

        return res;
    }
}