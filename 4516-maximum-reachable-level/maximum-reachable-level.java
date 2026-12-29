class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int ans=0;
        int temp=x;
        while(temp<70 && temp<100){
            if(ans+fastRate <= t){
                ans+=fastRate;
                temp++;
            }
            else{
                return temp;
            }
            if(ans==t){
                return temp;
            }
        }
        while(temp>=70 && temp<100){
            if(ans+slowRate <= t){
                ans+=slowRate;
                temp++;
            }
            else{
                return temp;
            }
            if(ans==t){
                return temp;
            }
        }
        return temp;
    }
}