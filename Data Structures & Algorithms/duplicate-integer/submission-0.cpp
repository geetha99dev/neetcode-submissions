class Solution {
public:
    bool hasDuplicate(vector<int>& nums) {
        set <int> sett = {};
        for(auto x: nums){
             sett.insert(x);
        }
        return sett.size()< nums.size();
        
    }
};