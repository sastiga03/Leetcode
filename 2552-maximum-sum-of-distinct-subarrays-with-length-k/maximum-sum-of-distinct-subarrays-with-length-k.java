class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashSet<Integer>set=new HashSet<>();
        int i=0;
        int j=0;
        long sum=0;
        long max=0;
        while(j<nums.length){
            while(set.contains(nums[j])){
                set.remove(nums[i]);
                sum-=nums[i];
                i++;
            }
            sum+=nums[j];
            set.add(nums[j]);
            if(j-i+1==k){
                max=Math.max(max,sum);
                set.remove(nums[i]);
                sum-=nums[i];
                i++;
            }
            j++;
        }
        return max;
    }
}