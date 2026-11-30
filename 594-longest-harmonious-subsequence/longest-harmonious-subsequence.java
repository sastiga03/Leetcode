class Solution {
    public int findLHS(int[] nums) {
        Arrays.sort(nums);
       int i=0;
       int j=0;
       int max=0;
       while(j<nums.length){
        while(nums[j]-nums[i]>1){
            i++;
        }
        if(nums[j]-nums[i]==1){
            max=Math.max(max,j-i+1);
        }
        j++;
       } 
       return max;
    }
}