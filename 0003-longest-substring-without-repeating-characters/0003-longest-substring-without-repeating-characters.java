class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int maxLength = 0;
        int left = 0;
        for(int j=0;j<s.length();j++){
            while(set.contains(s.charAt(j))){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(j));
            maxLength=Math.max(maxLength, j-left+1);
        }
        return maxLength;
    }
}