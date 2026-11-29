class Solution {
    public int maxVowels(String s, int k) {
        HashSet<Character>set=new HashSet<>();
        set.add('a');
        set.add('e');
        set.add('i');
        set.add('o');
        set.add('u');
        int i=0;
        int j=0;
        int len=0;
        int count=0;
        while(j<s.length()){
            if(set.contains(s.charAt(j))){
                count++;
            }
            if(j-i+1==k){
                len=Math.max(len,count);
                if(set.contains(s.charAt(i))){
                    count--;
                }
                i++;
            }
            j++;
        }
        return len;
    }
}