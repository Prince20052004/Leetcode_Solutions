class Solution {
public:
    int takeCharacters(string s, int k) {
        vector<int> freq(3, 0);
        int n=s.length();
        for(char c: s){
            freq[c-'a']++;
        }
        if(freq[0]<k || freq[1]<k || freq[2]<k){
            return -1;
        }
        int left=0;
        int maxw=0;
        for(int right=0; right<n; right++){
            freq[s[right]-'a']--;
            while(freq[s[right]-'a']<k){
                freq[s[left]-'a']++;
                left++;
            }
            maxw=max(maxw, right-left+1);
        }
        return n-maxw;
    }
};