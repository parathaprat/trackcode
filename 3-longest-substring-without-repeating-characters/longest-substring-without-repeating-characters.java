class Solution {
    public int lengthOfLongestSubstring(String s) {

        int right = 0;
        int left = 0;

        int maxLen = 0;

        Set<Character> set = new HashSet<>();

        while(right < s.length()){
            
            if(!set.contains(s.charAt(right))){
                set.add(s.charAt(right));
                right++;
            }
            else{
                set.remove(s.charAt(left));
                left++;
            }

            maxLen = Math.max(right - left, maxLen);
        }

        return maxLen;
        
    }
}