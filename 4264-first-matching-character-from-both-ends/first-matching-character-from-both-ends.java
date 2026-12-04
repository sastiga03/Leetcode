class Solution {
    public int firstMatchingIndex(String s) {
        int count=0;
        int n=s.length();
        int i=0;
        int j=n-1;
        while(i<=j){
            if(s.charAt(i)==s.charAt(j)){
                return i;
            }
            i++;
            j--;
        }
        return -1;
    }
}