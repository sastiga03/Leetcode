class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        int i = 0;
        int j = 0;
        int maxlen = 0;
        int sum=0;
        while (j < t.length()) {
            sum+=Math.abs(s.charAt(j)-t.charAt(j));
            while(sum>maxCost){
                sum-=Math.abs(s.charAt(i)-t.charAt(i));
                i++;
            }
            maxlen=Math.max(maxlen,j-i+1);
            j++;
        }
        return maxlen;
    }
}