class Solution {
    public String minWindow(String s, String t) {
        int[] arr = new int[128];
        for (int k = 0; k < t.length(); k++) {
            arr[t.charAt(k)]++;
        }
        int left = 0;
        int right = 0;
        int missing = t.length();
        int start = 0;
        int min = Integer.MAX_VALUE;
        while (right < s.length()) {
            char c = s.charAt(right);
            if (arr[c] > 0) {
                missing--;
            }
            arr[c]--;
            right++;
            while (missing == 0) {
                if (right - left < min) {
                    min = right - left;
                    start = left;
                }
                char l = s.charAt(left);
                arr[l]++;
                if (arr[l] > 0) {
                    missing++;
                }
                left++;
            }
        }
        if (min == Integer.MAX_VALUE) {
            return "";
        }
        return s.substring(start, start + min);
    }
}