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
    public ListNode removeElements(ListNode head, int val) {
        ListNode temp=new ListNode(0);
        temp.next=head;
        if(head==null){
            return head;
        }
        ListNode first=temp;
        ListNode second=head;
        while(second!=null){
            if(second.val==val){
                first.next=second.next;
                second=second.next;
            }else{
                first=second;
                second=second.next;
            }
        }
        return temp.next;
    }
}