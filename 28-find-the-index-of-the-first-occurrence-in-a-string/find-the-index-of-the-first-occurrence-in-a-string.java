class Solution {
    public int strStr(String haystack, String needle) {
        int n=needle.length();
        int i=0;
        while (i<=(haystack.length()-n)){
            String match=haystack.substring(i,i+n);
            if (needle.equals(match)){
                return i;
            }
            i++;
        }
        return -1;
    }
}