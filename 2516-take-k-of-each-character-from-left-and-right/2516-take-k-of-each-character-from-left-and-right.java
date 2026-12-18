class Solution {
    public int takeCharacters(String s, int k) {
        int[] freq=new int[3];
        int n=s.length();
        for(char c: s.toCharArray()){
            freq[c-'a']++;
        }
        if(freq[0]<k || freq[1]<k || freq[2]<k){
            return -1;
        }
        int left=0;
        int maxw=0;
        for(int right=0; right<n; right++){
            freq[s.charAt(right)-'a']--;
            while(freq[s.charAt(right)-'a']<k){
                freq[s.charAt(left)-'a']++;
                left++;
            }
            maxw=Math.max(maxw, right-left+1);
        }
        return n-maxw;
    }
}