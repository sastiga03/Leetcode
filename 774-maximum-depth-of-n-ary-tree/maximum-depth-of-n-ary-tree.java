class Solution {
    public int maxDepth(Node root) {
        if(root==null){
            return 0;
        }
        int max=0;
        for(Node no:root.children){
            max=Math.max(max,maxDepth(no));
        }
        return max+1;
    }
}