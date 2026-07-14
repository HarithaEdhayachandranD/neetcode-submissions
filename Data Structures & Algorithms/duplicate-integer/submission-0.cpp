class Solution {
public:
    bool hasDuplicate(vector<int>& nums) {
        map<int,int>m;
        for(int num:nums){
            m[num]++;
        }
        for(const auto& pair:m){
            if(pair.second>1)return true;
        }
        return false;
    }
};