class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        BitSet mask=new BitSet(100);
        for(int x: bulbs){
            mask.flip(x-1);
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=0; i<100; i++){
            if(mask.get(i)){
                ans.add(i+1);
            }
        }
        return ans;
    }
}