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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head.next==null&&n==1){
            head=null;
            return head;
        }
        
        int size=0;
        ListNode move=head;
        ListNode move1=head;
        while(head!=null){
            head=head.next;
            size++;

        }
        if(size==n){
            return move.next;
        }
        for(int i=1; i<size-n; i++){
            move=move.next;
        }
        move.next=move.next.next;
        return move1;
    }
}