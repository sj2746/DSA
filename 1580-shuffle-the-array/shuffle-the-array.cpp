class Solution {
public:
    vector<int> shuffle(vector<int>& nums, int n) {
        vector<int> news;
        for(int i=0;i<n;i++){
            news.push_back(nums[i]);
            news.push_back(nums[i+n]);
        }
        return news;
    }
};