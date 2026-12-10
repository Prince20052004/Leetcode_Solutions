class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> mp=new HashMap<>();
        for(int i=0; i<nums.length; i++){
            mp.put(nums[i], i);
        }
        for(int i=0; i<operations.length; i++){
            int k=mp.get(operations[i][0]);
            mp.remove(operations[i][0]);
            nums[k]=operations[i][1];
            mp.put(operations[i][1], k);
        }
        return nums;
    }
}