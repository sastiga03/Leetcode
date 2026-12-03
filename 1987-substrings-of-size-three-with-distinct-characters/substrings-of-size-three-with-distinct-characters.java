class Solution {
    public int countGoodSubstrings(String s) {
        int a=0;
        for(int i=0;i<s.length()-2;i++){
            HashSet<Character>set=new HashSet<>();
            int count=0;
            for(int j=i;j<i+3;j++){
                if(set.contains(s.charAt(j))){
                    break;
                }
                else{
                    set.add(s.charAt(j));
                    count++;
                }
            }
            if(count==3){
                a++;
            }
        }
        return a;
    }
}