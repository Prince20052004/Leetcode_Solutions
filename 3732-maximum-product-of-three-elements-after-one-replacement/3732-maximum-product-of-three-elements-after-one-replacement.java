class Solution {
    public long maxProduct(int[] nums) {
        int maxel1=Integer.MIN_VALUE;
        int maxel2=Integer.MIN_VALUE;
        for(int i=0; i<nums.length; i++){
            if(Math.abs(nums[i])>maxel1){
                maxel2=maxel1;
                maxel1=Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i])>maxel2){
                maxel2=Math.abs(nums[i]);
            }
        }
        return 1L*maxel1*maxel2*100000;
    }
}