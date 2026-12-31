class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        long max=0;
        long sum=0;
        int left=0;
        Set<Integer> set=new HashSet<>();


        // First loop: Sum ALL starting k elements and count their frequencies
        for (int i = 0; i < nums.length; i++) {
            while(set.contains(nums[i]) || set.size()==k){
                set.remove(nums[left]);
                sum-=nums[left];
                left++;
            }
            sum += nums[i];
            set.add(nums[i]);
            if (set.size()==k){
                max=Math.max(max,sum);
            }
        }

        return max;
    }
}