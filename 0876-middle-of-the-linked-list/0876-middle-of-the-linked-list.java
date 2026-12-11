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
    public ListNode middleNode(ListNode head) {
        ListNode first=head;
        ListNode second=head;
        if(head.next==null){
            return head;
        }

        int count=0;
        while(head!=null){
            count++;
            head=head.next;
        }
       // count=count/2;
        for(int i=1; i<=count/2; i++){
           first= first.next;
        }
       return first;

        
    }
}