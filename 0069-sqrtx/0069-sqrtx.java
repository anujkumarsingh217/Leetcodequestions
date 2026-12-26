class Solution {
public:
    int mySqrt(int x) {
        int ans,start=1,end=x,mid;
        if(x==0)
        return 0;
        while(start<=end){
            mid=start+(end-start)/2;

            if((long long)mid*mid==x){
                ans=mid;
                break;
            }
            else if((long long)mid*mid<x){
                ans=mid;
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return ans;

    }
};

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna