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
        if(head.next==null){
            return head;
        }
        ListNode pont=head.next;
        ListNode pre=head;
        ListNode tail=head;
        int size=1;
        while(tail!=null&&tail.next!=null){
            tail=tail.next;
            size++;
        }
        if(size<k){
            k=k%size;
        }
        if(size==k){
            return head;
        }
        tail.next=head;
        for(int i=1; i<size-k;i++){
            pont=pont.next;
            pre=pre.next;
        }
        pre.next=null;
        return pont;
    }
}