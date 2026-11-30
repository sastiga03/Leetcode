class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        ArrayList<Integer> start = new ArrayList<>();
        ArrayList<Integer> end = new ArrayList<>();
        for (int i = 0; i < intervals.length; i++) {
            if (start.isEmpty() && end.isEmpty()) {
                start.add(intervals[i][0]);
                end.add(intervals[i][1]);
            } else if (intervals[i][0] <= end.get(end.size() - 1)) {
                if (intervals[i][1] > end.get(end.size() - 1)) {
                    end.remove(end.size() - 1);
                    end.add(intervals[i][1]);
                }
            } 
            else {
                    start.add(intervals[i][0]);
                    end.add(intervals[i][1]);
                }
        }
        ArrayList<int[]> ans = new ArrayList<>();
        for (int j = 0; j < start.size(); j++) {
            int[] sample = new int[2];
            sample[0] = start.get(j);
            sample[1] = end.get(j);
            ans.add(sample);
        }
        return ans.toArray(new int[ans.size()][]);
    }
}