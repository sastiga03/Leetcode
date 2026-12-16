/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int getDecimalValue(ListNode head) {
        String s="";
        ListNode node=head;
        while(node!=null ){
            s+=node.val;
            node=node.next;
        }
        int sum=0;
        int n=s.length()-1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
            sum+=Math.pow(2,n-i);
        }
        }
        return sum;
    }
}