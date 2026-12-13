class Solution {
    public String replaceDigits(String s) {
        String ans="";
        for(int i=0;i<s.length();i++){
            if(!Character.isDigit(s.charAt(i))){
                ans+=s.charAt(i);
            }
            else{
                ans+=(char)(s.charAt(i-1)+(s.charAt(i)-'0'));
            }
        }
        return ans;
    }
}