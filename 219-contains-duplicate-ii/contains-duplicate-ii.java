class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int i=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        while(i<nums.length){
            if(map.containsKey(nums[i])){
                if(i-map.get(nums[i])<=k){
                    return true;
                }
            }
            map.put(nums[i],i);
            i++;
        }
        return false;
    }
}