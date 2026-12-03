class Solution {
public:
    bool containsDuplicate(vector<int>& nums) {
        int leng=nums.size();
        sort(nums.begin(),nums.end());
        nums.erase(unique(nums.begin(),nums.end()),nums.end());
        return leng!=nums.size();
    }
};