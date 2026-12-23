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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null){
            return head;
        }
        if(head.next==null&&k==1){
        
            return head;
        }

        ListNode tail=head;
        int size=1;
        while(tail.next!=null){
            tail=tail.next;
            size++;
        }
        if(k==size){
            return head;
        }
        if(k>size){
            k=k%size;
        }
        tail.next=head;
        for(int i=1; i<size-k; i++){
            head=head.next;
        }
        ListNode nhead=head.next;
        head.next=null;
        return nhead;
    }
}