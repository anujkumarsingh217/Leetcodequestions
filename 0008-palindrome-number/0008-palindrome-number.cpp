class Solution {
public:
    bool isPalindrome(int x) {
        int y=x;
        if (x<0){
            return false;
        }
        long long rev=0,ld;
        while(x!=0){
            ld=x%10;
            rev=rev*10+ld;
            x/=10;
        }
        if(y!=rev){
            return false;
        }
        return true;
    }
};

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna