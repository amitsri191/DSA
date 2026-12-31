class Solution {
    public boolean isPalindrome(String s) {
         
        StringBuilder str=new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetterOrDigit(s.charAt(i))){
                str.append(Character.toLowerCase(s.charAt(i)));
            }
        }
        int left=0,right=str.length()-1;
        while (left<=right){
            if (str.charAt(left)==str.charAt(right)){
                left++;
                right--;
            }else {
                return false;
            }
        }
         return true;
    }
}