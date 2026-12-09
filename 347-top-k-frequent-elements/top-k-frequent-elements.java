class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        ArrayList<Integer> ans = new ArrayList<>();
        int n = k;
        int j = 0;
        while (k-- > 0) {
            int max = 0;
            int key = 0;
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (entry.getValue() > max) {
                    max = entry.getValue();
                    key = entry.getKey();
                }
            }
            ans.add(key);
            map.remove(key);
        }
        System.out.print(ans);
        int[] arr = new int[ans.size()];
        for (int i = 0; i < n; i++) {
            arr[i] = ans.get(i);
        }
        return arr;
    }
}