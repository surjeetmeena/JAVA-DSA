/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode solw=head;
        ListNode fast=head;
        while(fast!=null&&fast.next!=null){
            solw=solw.next;
            fast=fast.next.next;
            if(solw==fast){
                solw=head;
                while(solw!=fast){
                    solw=solw.next;
                    fast=fast.next;
                }
                return fast;
                

            }
            
        }
        return null;
    }
}