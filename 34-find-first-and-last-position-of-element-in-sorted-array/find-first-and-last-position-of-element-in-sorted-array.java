class Solution {
    public int first(int[] nums,int target){
        int low=0;
        int res=-1;
        int high=nums.length-1;
        while(low<=high){
        int mid=low+(high-low)/2;
        if(nums[mid]==target){
            res=mid;
            high=mid-1;
        }
        else if(nums[mid]>target){
            high=mid-1;
        }
        else{
            low=mid+1;  
        }
        }
        return res;
    }
    public int second(int[] nums,int target){
        int low=0;
        int res=-1;
        int high=nums.length-1;
        while(low<=high){
        int mid=low+(high-low)/2;
        if(nums[mid]==target){
            res=mid;
            low=mid+1;
        }
        else if(nums[mid]>target){
            high=mid-1;
        }
        else{
            low=mid+1;  
        }
        }
        return res;
    }
    public int[] searchRange(int[] nums, int target) {
       int i=first(nums,target);
       int j=second(nums,target);
       return new int[]{i,j};
    }
}