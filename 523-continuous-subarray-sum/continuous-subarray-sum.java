class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
      if (nums.length<2) return false;
        int[] newArr=new int[nums.length+1];
        Map<Integer,Integer> map=new HashMap<>();
        newArr[0]=0;
        for (int i = 0; i < nums.length; i++) {
            newArr[i+1]=newArr[i]+nums[i];
        }
        int right=0;
        while (right<newArr.length) {
            int rem = newArr[right] % k;
            if (map.containsKey(rem)) {
                if ( right-map.get(rem)>=2) return true;
            }
            else{
                map.put(rem, right);
            }
            right++;
        }
        return false;
    }
}