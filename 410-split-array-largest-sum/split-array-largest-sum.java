class Solution {
    public int splitArray(int[] nums, int k) {

        int count = 0;
        int low = Integer.MIN_VALUE;

        int high =0 ;
        for(int i : nums){
            low = Math.max(low , i);
            high += i;
        }
        while(low <= high ){
            int mid = low +(high -  low)/2;
            count = split(nums, mid );
            if(count <= k){
                high = mid -1;
            }
            else{
                low = mid + 1;
            }
        }
        return low;
            
    }
    public int split(int [] nums, int total){
        int count1 = 1;
       int sum1 = 0;
        for(int k : nums){
            if(k+sum1 <=total){
                sum1 += k;
            }
            else{
                count1++;
                sum1 = k;
            }
        }
        return count1;
    }
}