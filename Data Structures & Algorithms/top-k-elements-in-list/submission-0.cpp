class Solution {
public:
    vector<int> topKFrequent(vector<int>& nums, int k) {
     //sort elements based on their frequncy 
     priority_queue<pair<int,int>,vector<pair<int,int>>,greater<pair<int,int>>> hp;
     vector<pair<int,int>> vp;
     map<int,int> fr;
     for(auto x: nums){
        fr[x]++;
     }
     for(auto it: fr){
        vp.push_back({it.second,it.first});
     }
     for(auto ent: vp){
       hp.push({ent});
       if(hp.size()>k) hp.pop();
     }
     vector<int> ans = {};
     while(!hp.empty()){
        ans.push_back(hp.top().second);
        hp.pop();
     }
     return ans;

    }
};
