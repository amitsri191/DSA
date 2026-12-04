class Solution {
    public int lengthOfLastWord(String s) {
        int n=s.length()-1,count=0;
        if (s.length()==1){
            return s.length();
        }
        while (n>=0){
            if (s.charAt(n)==' ' && count==0){
                n--;
                continue;
            }
             if (s.charAt(n)!=' ') {
                count++;
                n--;
            }else {
                 return count;
             }
        }
        return count;
    }
}