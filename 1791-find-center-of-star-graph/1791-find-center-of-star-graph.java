class Solution {
    public int findCenter(int[][] edges) {
        int[] first=new int[edges[0].length];
        int[] second=new int[edges[1].length];
        first=edges[0];
        second=edges[1];
        if(first[0]==second[0] || first[0]==second[1]){
            return first[0];
        }
        return first[1];
    }
}