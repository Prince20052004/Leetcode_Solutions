class Solution {
public:
    vector<int> separateDigits(vector<int>& nums) {
        vector<int> digits;
        for(int i=nums.size()-1; i>=0; i--){
            int n=nums[i];
            while(n!=0){
                int digit =n%10;
                digits.push_back(digit);
                n/=10;
            }
        }
        vector<int> result(digits.size());
        for(int i=0; i<result.size(); i++){
            result[i]=digits[digits.size()-1-i];
        }
        return result;
    }
};