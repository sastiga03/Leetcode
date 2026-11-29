class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int i = 0;
        int j = 0;
        int sum = 0;
        int max = 0;
        while (j < nums.length) {
            while (set.contains(nums[j])) {
                sum -= nums[i];
                set.remove(nums[i]);
                i++;
            }
            sum += nums[j];
            set.add(nums[j]);
            max = Math.max(max, sum);
            j++;
        }
        return max;
    }
}