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
 ListNode ans(ListNode head,ListNode pre,ListNode curr){
    if(curr==null){
        return pre;
    }
    ListNode next=curr.next;
    curr.next=pre;
    pre=curr;
    curr=next;
   return ans(head,pre,curr);

 }
    public ListNode reverseList(ListNode head) {
        ListNode pre=null;
        ListNode curr=head;
       ListNode ans= ans(head,pre,curr);
       return ans;
        
    }
}