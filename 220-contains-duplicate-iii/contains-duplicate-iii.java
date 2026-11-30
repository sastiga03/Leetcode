import java.util.*;

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {

        TreeSet<Long> set = new TreeSet<>();

        int i = 0;

        for (int j = 0; j < nums.length; j++) {

            while (j - i > indexDiff) {
                set.remove((long) nums[i]);
                i++;
            }

            long min = (long) nums[j] - valueDiff;

            Long num = set.ceiling(min);

            if (num != null && num <= (long) nums[j] + valueDiff) {
                return true;
            }

            set.add((long) nums[j]);
        }

        return false;
    }
}