class Solution {
    public int compareVersion(String version1, String version2) {
        String[] arr1=version1.split("\\.");
        String[] arr2=version2.split("\\.");
        int i=0;
        while(i<version1.length() || i<version2.length()){
            int p=0;
            int p1=0;
            if(i<arr1.length){
                p=Integer.parseInt(arr1[i]);
            }
            if(i<arr2.length){
                p1=Integer.parseInt(arr2[i]);
            }
            if(p<p1){
                return -1;
            }
            else if(p1<p){
                return 1;
            }
            i++;
        }
        return 0;

    }
}