class Solution {
    public int pivotIndex(int[] nums) {
        int[] prefix1=new int[nums.length];
        prefix1[0]=nums[0];
        int[] prefix2=new int[nums.length];
        prefix2[nums.length-1]=nums[nums.length-1];
        for(int i=1;i<nums.length;i++){
            prefix1[i]=prefix1[i-1]+nums[i];
        }
        for(int i=nums.length-2;i>=0;i--){
            prefix2[i]=prefix2[i+1]+nums[i];
        }
        for(int i=0;i<nums.length;i++){
            int left = (i==0) ? 0 : prefix1[i-1];
            int right = (i==nums.length-1) ? 0 : prefix2[i+1];
            if(left==right){
                return i;
            }
        }
        return -1;
    }
}