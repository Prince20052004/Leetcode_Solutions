class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) {
        bitset<100> mask;
        for(int x: bulbs){
            mask.flip(x-1);
        }
        vector<int> ans;
        for(int i=0; i<100; i++){
            if(mask[i]){
                ans.push_back(i+1);
            }
        }
        return ans;
    }
};