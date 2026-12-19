/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a=headA;
        ListNode b=headB;
        for(a=headA; a!=null; a=a.next){
            for(b=headB; b!=null; b=b.next){
                if(a==b){
                    return b;
                }
            }
        }
        return null;
    }
}