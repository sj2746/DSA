class Solution {
public:
    bool isPalindrome(int x) {
        string a;
        a=to_string(x);
        string b=a;
        reverse(b.begin(),b.end());
        return a==b;
    }
};