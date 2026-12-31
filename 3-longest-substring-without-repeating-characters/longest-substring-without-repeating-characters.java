class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s.isEmpty()) return 0;
        Set<Character> set=new HashSet<>();
        // StringBuilder str=new StringBuilder();
        int maxlength=Integer.MIN_VALUE;
        int left=0;
        for (int i = 0; i < s.length(); i++) {
            while(set.contains(s.charAt(i))){
                set.remove(s.charAt(left));
                // str.deleteCharAt(0);
                left++;
            }
            set.add(s.charAt(i));
            // str.append(s.charAt(i));
            if (maxlength<i-left+1){
                maxlength=i-left+1;
            }
        }
        return maxlength;
    }
}