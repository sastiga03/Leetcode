class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String> list = new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i].equals(arr[j])){
                    count++;
                }
            }
            if(count==1){
                list.add(arr[i]);
            }
        }
        if (list.size() < k) {
            return "";
        }
        return list.get(k-1);
    }
}