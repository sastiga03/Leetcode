class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int i=0;
        int j=0;
        int t=0;
        int f=0;
        int max=0;
        while(j<answerKey.length()){
            if(answerKey.charAt(j)=='T'){
               t++;
            }
            else{
                f++;
            }
            if(t>k && f>k){
                if(answerKey.charAt(i)=='T'){
               t--;
            }
            else{
                f--;
            }
            i++;
            }
            max=Math.max(max,j-i+1);
            j++;
        }
       return max;
    }
}