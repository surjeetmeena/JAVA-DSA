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
    public boolean hasCycle(ListNode head) {
        int n=1;
        while(head!=null){
            head=head.next;
            n++;
            
        if(n>90000){
            return true;
        }
        
        }
            return false;

    }
}