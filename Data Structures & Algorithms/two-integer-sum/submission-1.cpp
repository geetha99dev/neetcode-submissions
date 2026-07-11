class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        map<int,int> mp = {};
        vector<int> ans = {};
        for(int i=0;i<nums.size();i++){
            if(mp.find(target - nums[i]) != mp.end() ){
                int j = mp[target-nums[i]];
               return {j,i};

            }
            else{
                mp[nums[i]] = i;
            }
            
        }
    
    }
};
