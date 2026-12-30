class Solution {
    public int getMinimumDifference(TreeNode root) {
        Queue<TreeNode>q=new LinkedList<>();
        ArrayList<Integer>arr=new ArrayList<>();
        q.add(root);
        while(!q.isEmpty()){
            TreeNode cur=q.poll();
            arr.add(cur.val);
            if(cur.left!=null){
                q.add(cur.left);
            }
            if(cur.right!=null){
                q.add(cur.right);
            }
        }
        Collections.sort(arr);
        int mindiff=Integer.MAX_VALUE;
        for(int i=1;i<arr.size();i++){
            mindiff=Math.min(mindiff,arr.get(i)-arr.get(i-1));
        }
        return mindiff;
    }
}