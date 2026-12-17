class Solution {
    public boolean isSorted(int[] arr) {
        // code here
        int n=arr.length;
        for(int i=1;i<n-1;i++){
            if(arr[i]>arr[i-1]){
                return true;
            }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna