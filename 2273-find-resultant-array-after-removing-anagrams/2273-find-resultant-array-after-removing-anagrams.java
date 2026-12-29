class Solution {
    public boolean checkAnagram(String s1, String s2){
        if(s1.length()!=s2.length()){
            return false;
        }
        int arr[]=new int[26];
        for(char ch:s1.toCharArray()){
            arr[ch-'a']++;
        }
        for(char ch:s2.toCharArray()){
            arr[ch-'a']--;
        }
        for(int i=0; i<26; i++){
            if(arr[i]!=0)
                return false;
        }
        return true;
    }
    public List<String> removeAnagrams(String[] words) {
        int n=words.length;
        List<String> result=new ArrayList<>();
        result.add(words[0]);
        for(int i=1; i<n; i++){
            if(!checkAnagram(words[i],result.get(result.size()-1))){
                result.add(words[i]);
            }
        }
        return result;
    }
}