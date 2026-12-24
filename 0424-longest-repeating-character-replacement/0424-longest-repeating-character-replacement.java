class Solution {
       public int characterReplacement(String s, int k) {
        int len=s.length();
        int[] count =new int[26];
        int start = 0, maxCount = 0, maxLength = 0;
        for(int end = 0; end < len; end++) {
            maxCount=Math.max(maxCount,++count[s.charAt(end) - 'A']);
            while(end-start+1-maxCount>k) {
                count[s.charAt(start)-'A']--;
                start++;
            }
            maxLength=Math.max(maxLength,end- start + 1);
        }
        return maxLength;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna