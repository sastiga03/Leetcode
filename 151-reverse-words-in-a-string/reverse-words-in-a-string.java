class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String[] arr=s.split("\\s+");
        String str="";
        int left=0;
        int right=arr.length-1;
        while(left<right){
            String temp=arr[right];
            arr[right]=arr[left];
            arr[left]=temp;
            left++;
            right--;
        }
        for(int i=0;i<arr.length;i++){
            str+=arr[i];
            if(i!=arr.length-1){
                str+=" ";
            }
        }
        return str;
    }
}