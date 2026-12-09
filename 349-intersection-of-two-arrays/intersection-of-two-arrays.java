class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer>map1=new HashMap<>();
        for(int i=0;i<nums1.length;i++){
            map1.put(nums1[i],map1.getOrDefault(nums1[i],0)+1);
        }
        HashMap<Integer,Integer>map2=new HashMap<>();
        for(int i=0;i<nums2.length;i++){
            map2.put(nums2[i],map2.getOrDefault(nums2[i],0)+1);
        }
        ArrayList<Integer>arr=new ArrayList<>();
        for(Map.Entry<Integer,Integer>entry:map1.entrySet()){
            if(map2.containsKey(entry.getKey())){
                arr.add(entry.getKey());
            }
        }
        int[] ans=new int[arr.size()];
        for(int i=0;i<arr.size();i++){
            ans[i]=arr.get(i);
        }
        return ans;
    }
}