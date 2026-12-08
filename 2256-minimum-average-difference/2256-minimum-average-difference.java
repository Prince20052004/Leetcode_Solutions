class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sum=0;
        for(int i=0; i<n; i++){
            sum+=nums[i];
        }
        long ls=0;
        long rs=0;
        int result=Integer.MAX_VALUE;
        int idx=-1;
        for(int i=0; i<n; i++){
            ls+=nums[i];
            rs=sum-ls;
            int n1=i+1;
            int n2=n-n1;
            long lavg=ls/n1;
            long ravg=(i==n-1)?0:rs/n2;
            int diff=(int)Math.abs(lavg-ravg);
            if(result>diff){
                result=diff;
                idx=i;
            }
        }
        return idx;
    }
}