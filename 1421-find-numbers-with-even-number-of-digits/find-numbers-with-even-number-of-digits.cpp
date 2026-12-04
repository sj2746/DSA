class Solution {
public:
    int findNumbers(vector<int>& nums) {
        int count=0;
        vector<string> s;
        for(int i:nums){
            s.push_back(to_string(i));
        }

        for(auto a:s){
            int len=a.size();
            if(len%2==0) count++;
        }
        return count;
    }
};