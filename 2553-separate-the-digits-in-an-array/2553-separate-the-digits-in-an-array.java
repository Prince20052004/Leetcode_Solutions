class Solution {
    public int[] separateDigits(int[] nums) {
        List<Integer> digits=new ArrayList<>();
        for(int i=nums.length-1; i>=0; i--){
            int n=nums[i];
            while(n!=0){
                int digit =n%10;
                digits.add(digit);
                n/=10;
            }
        }
        int[] result =new int[digits.size()];
        for(int i=0; i<result.length; i++){
            result[i]=digits.get(digits.size()-1-i);
        }
        return result;
    }
}