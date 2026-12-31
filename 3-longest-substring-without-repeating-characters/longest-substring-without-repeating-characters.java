class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        if (s.isEmpty()) return 0;
        int maxlength=Integer.MIN_VALUE;
        int left=0;
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            while((map.get(s.charAt(i)) >1)){
                map.put(s.charAt(left),map.get(s.charAt(left))-1);
                if (map.get(s.charAt(left))==0){
                    map.remove(s.charAt(left));
                }
                left++;
            }
            if (maxlength<i-left+1){
                maxlength=i-left+1;
            }
        }
        return maxlength;
    }
}