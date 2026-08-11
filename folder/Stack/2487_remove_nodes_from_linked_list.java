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
    public ListNode removeNodes(ListNode head) {
        Stack<Integer> s=new Stack<>();
        ListNode curr=head;
        while(curr!=null){
            s.push(curr.val);
            curr=curr.next;
        }
        ListNode reshead=null;
        int max=Integer.MIN_VALUE;
        while(!s.isEmpty()){
            ListNode n=new ListNode(s.pop());
            if(max<=n.val){
                max=n.val;
                n.next=reshead;
                reshead=n;
            }

        }
        return reshead;
    }
}
