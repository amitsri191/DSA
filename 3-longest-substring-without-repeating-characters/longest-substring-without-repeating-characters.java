class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()==0) return 0;
        int[] arr=new int[256];
        int left=0;
        int maxLength=Integer.MIN_VALUE;
        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i)]++;
            while (arr[s.charAt(i)]>1){
                arr[s.charAt(left)]--;
                left++;
            }
            if (maxLength<i-left+1){
                maxLength=i-left+1;
            }
        }
        return maxLength;
    }
}