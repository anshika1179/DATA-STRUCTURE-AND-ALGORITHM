class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int product=1;
        int count=0;//counting zero
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                count++;
            }else{
                product*=nums[i];
            }
        }

        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            if(count>1) {
                arr[i]=0;
            }
            else if(count==1){
                if(nums[i]==0){
                    arr[i]=product;
                }else{
                    arr[i]=0;
                }
            }
            else{
                arr[i]=product/nums[i];
            }
        }return arr;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna