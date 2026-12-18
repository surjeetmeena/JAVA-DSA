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
    public ListNode deleteMiddle(ListNode head) {
        if(head.next==null){
            head=null;
            return head;
        }
        ListNode temp=new ListNode(-1);
        temp.next=head;

        ListNode first=head;
        ListNode second=head;
        while(second!=null&&second.next!=null){
            first=first.next;
            temp=temp.next;
            second=second.next.next;

        }
    temp.next=first.next;
        return head;
    }
}