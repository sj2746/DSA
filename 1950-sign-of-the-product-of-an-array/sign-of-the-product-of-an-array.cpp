int signFunc(int x){
        if(x>0) return 1;
        else if(x<0) return -1;
        else return 0;
    }
class Solution {
public:
    
    int arraySign(vector<int>& nums) {
        int pro=1;
        for(auto i:nums){
            pro*=signFunc(i);
        }
        return pro;    
    }
};