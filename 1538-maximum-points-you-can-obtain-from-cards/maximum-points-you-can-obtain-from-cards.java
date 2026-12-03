class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n=cardPoints.length;
        int total=0;
        for(int i=0;i<cardPoints.length;i++){
            total+=cardPoints[i];
        }
        int windowsum=0;
        int windowsize=n-k;
        for(int i=0;i<windowsize;i++){
            windowsum+=cardPoints[i];
        }
        int min=windowsum;
        for(int i=windowsize;i<n;i++){
            windowsum+=cardPoints[i];
            windowsum-=cardPoints[i-windowsize];
            min=Math.min(min,windowsum);
        }
        return total-min;

    }
}