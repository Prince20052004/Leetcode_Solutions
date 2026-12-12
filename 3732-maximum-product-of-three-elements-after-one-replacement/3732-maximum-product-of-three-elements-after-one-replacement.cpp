class Solution {
public:
    long long maxProduct(vector<int>& nums) {
        int maxel1=INT_MIN;
        int maxel2=INT_MIN;
        for(int i=0; i<nums.size(); i++){
            if(abs(nums[i])>maxel1){
                maxel2=maxel1;
                maxel1=abs(nums[i]);
            }
            else if(abs(nums[i])>maxel2){
                maxel2=abs(nums[i]);
            }
        }
        return 1LL*maxel1*maxel2*1e5;
    }
};