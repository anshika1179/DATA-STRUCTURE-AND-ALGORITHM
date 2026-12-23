class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set =new HashSet<>();
        int i=0,j=0,max=0;
        while(j<s.length()){
            if(!set.contains(s.charAt(j))){
                 set.add(s.charAt(j));
                max=Math.max(max,j-i+1);
                j++;
            }else {
                set.remove(s.charAt(i));
                i++;
            }
        }
        return max;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna