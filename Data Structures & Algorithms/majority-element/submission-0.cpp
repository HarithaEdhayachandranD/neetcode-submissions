class Solution {
public:
    int majorityElement(vector<int>& nums) {
        map<int,int>m;
        for(int i:nums){
            m[i]++;
        }
        for(const auto& pair:m){
            if(pair.second>nums.size()/2)return pair.first;
        }
        return -1;
    }
};